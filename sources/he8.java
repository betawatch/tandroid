// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class he8 {
    public TL_stories.StoryItem a = null;
    public qeb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public pfb i;
    public pfb j;
    public final /* synthetic */ ie8 k;

    public he8(ie8 ie8Var) {
        this.k = ie8Var;
    }

    public final boolean a() {
        qeb qebVar = this.b;
        if (qebVar != null) {
            return qebVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return true;
        }
        if (storyItem.noforwards) {
            return false;
        }
        if (!storyItem.pinned) {
            return true;
        }
        TLRPC.Chat M0 = xi7.s1(this.k.c2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        ie8 ie8Var = this.k;
        he8 he8Var = ie8Var.o1;
        if (he8Var.a == null) {
            return null;
        }
        long j = ie8Var.b1;
        int i = ie8Var.c2;
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(ie8Var.b1));
            if (bkc.p(X1) != null) {
                return he8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", bkc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bkc.p(X1), Integer.valueOf(he8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-ie8Var.b1));
        if (we2.K(M0, false) == null) {
            return null;
        }
        return he8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", we2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", we2.K(M0, false), Integer.valueOf(he8Var.a.id));
    }

    public final String c() {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            return storyItem.attachPath;
        }
        return null;
    }

    public final String d() {
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null) {
            if (this.b == null) {
                return "unknown";
            }
            return "uploading from " + this.b.e;
        }
        if (messageMedia.photo != null) {
            StringBuilder sb = new StringBuilder("photo#");
            sb.append(this.a.media.photo.id);
            sb.append("at");
            return op9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return op9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final pfb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        pfb pfbVar = this.i;
        if (pfbVar != null || (storyItem = this.a) == null) {
            return pfbVar;
        }
        TLRPC.Document document = storyItem.music;
        pfb pfbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                pfbVar2 = new pfb();
                pfbVar2.f = true;
                pfbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    pfbVar2.k = new SpannableStringBuilder(pfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    pfbVar2.k = new SpannableStringBuilder(pfb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(pfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    pfbVar2.k = append;
                    int length = append.length();
                    pfbVar2.k.append((CharSequence) " ・ ");
                    pfbVar2.k.setSpan(new ofb(), length, pfbVar2.k.length(), 33);
                    pfbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = pfbVar2;
        return pfbVar2;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            int i = 0;
            ie8 ie8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                hf4.H(ie8Var.c2);
                File K = hf4.K(reb.B(ie8Var.c2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = hf4.K(document);
                    if (K2.exists()) {
                        return K2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File K3 = hf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return hf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = hf4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                hf4.H(ie8Var.c2);
                File L = hf4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                hf4.H(ie8Var.c2);
                return hf4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final pfb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        pfb pfbVar = this.j;
        if (pfbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            pfb pfbVar2 = null;
            if (storyItem != null) {
                int i = this.k.c2;
                if (storyItem.fwd_from != null) {
                    pfbVar2 = new pfb();
                    pfbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = gi3.n(peer);
                        pfbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            pfbVar2.k = new SpannableStringBuilder(pa7.i6()).append((CharSequence) " ").append((CharSequence) bkc.r(xi7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = xi7.s1(i).M0(Long.valueOf(-n));
                            pfbVar2.k = new SpannableStringBuilder(we2.V(M03) ? pa7.F() : pa7.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        pfbVar2.k = new SpannableStringBuilder(pa7.i6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    pfbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        pfbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    pfbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = xi7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        pfbVar2 = new pfb();
                        pfbVar2.b = Long.valueOf(-M02.id);
                        pfbVar2.e = true;
                        pfbVar2.a = i;
                        pfbVar2.f = true;
                        pfbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        pfbVar2.k = new SpannableStringBuilder(we2.V(M02) ? pa7.F() : pa7.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = pfbVar2;
                return pfbVar2;
            }
            qeb qebVar = this.b;
            if (qebVar != null) {
                pgb pgbVar = qebVar.c;
                if (pgbVar != null) {
                    if (pgbVar.n) {
                        pfbVar2 = new pfb();
                        pfbVar2.k = pgbVar.p;
                        String str = pgbVar.s;
                        pfbVar2.l = str;
                        pfbVar2.f = TextUtils.isEmpty(str);
                    } else if (pgbVar.u && (arrayList = pgbVar.v) != null && arrayList.size() > 0) {
                        pa7 pa7Var = (pa7) pgbVar.v.get(0);
                        long p = pgb.p(pa7Var);
                        if (p < 0 && (M0 = xi7.s1(pa7Var.K1).M0(Long.valueOf(-p))) != null) {
                            pfbVar2 = new pfb();
                            pfbVar2.b = Long.valueOf(p);
                            pfbVar2.e = true;
                            pfbVar2.a = pa7Var.K1;
                            pfbVar2.f = true;
                            Boolean C = pgb.C(pa7Var);
                            pfbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? pa7Var.k.fwd_from.channel_post : pa7Var.f1() : 0);
                            pfbVar2.k = new SpannableStringBuilder(we2.V(M0) ? pa7.F() : pa7.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = pfbVar2;
                return pfbVar2;
            }
        }
        return pfbVar;
    }

    public final boolean h() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null || (document = messageMedia.getDocument()) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.nosound) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(long j) {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return false;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        return (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) && j == ((TLRPC.TL_messageMediaVideoStream) messageMedia).call.id;
    }

    public final boolean j() {
        String str;
        TLRPC.MessageMedia messageMedia;
        qeb qebVar = this.b;
        if (qebVar != null) {
            return qebVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return pa7.K4(document) || "video/mp4".equals(document.mime_type);
        }
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 == null || storyItem2.media != null || (str = storyItem2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(TL_stories.StoryItem storyItem) {
        TLRPC.MessageMedia messageMedia;
        this.a = storyItem;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = storyItem instanceof TL_stories.TL_storyItemSkipped;
        this.e = j();
        TL_stories.StoryItem storyItem2 = this.a;
        this.f = (storyItem2 == null || (messageMedia = storyItem2.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
    }

    public final void l() {
        int i;
        this.g = false;
        ie8 ie8Var = this.k;
        sd8 sd8Var = ie8Var.k0;
        he8 he8Var = ie8Var.o1;
        qeb qebVar = he8Var.b;
        if (qebVar != null) {
            CharSequence charSequence = qebVar.c.C0;
            this.h = charSequence;
            CharSequence m = dy3.m(charSequence, sd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1));
            if (ie8Var.b1 < 0 || xi7.s1(ie8Var.c2).n5(X1)) {
                pa7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, dcc.C0())) {
                String str = he8Var.a.caption;
                this.h = str;
                CharSequence m2 = dy3.m(str, sd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || he8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pa7.C5(new SpannableStringBuilder(he8Var.a.caption), he8Var.a.entities, sd8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(dy3.m(valueOf, sd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (ie8Var.b1 < 0 || xi7.s1(ie8Var.c2).n5(xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1)))) ? 1 : 0;
                if (i != 0) {
                    pa7.d(valueOf, true);
                }
                pa7.b(valueOf, he8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = he8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = dy3.m(str2, sd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(pa7.C5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, sd8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(dy3.m(valueOf2, sd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (ie8Var.b1 < 0 || xi7.s1(ie8Var.c2).n5(xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1)))) ? 1 : 0;
            if (i != 0) {
                pa7.d(valueOf2, true);
            }
            pa7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
