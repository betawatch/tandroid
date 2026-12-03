// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mb8 {
    public TL_stories.StoryItem a = null;
    public vbb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public vcb i;
    public vcb j;
    public final /* synthetic */ nb8 k;

    public mb8(nb8 nb8Var) {
        this.k = nb8Var;
    }

    public final boolean a() {
        vbb vbbVar = this.b;
        if (vbbVar != null) {
            return vbbVar.c.H0;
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
        TLRPC.Chat M0 = yg7.s1(this.k.w2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        nb8 nb8Var = this.k;
        mb8 mb8Var = nb8Var.I1;
        if (mb8Var.a == null) {
            return null;
        }
        long j = nb8Var.v1;
        int i = nb8Var.w2;
        if (j > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(nb8Var.v1));
            if (lhc.p(X1) != null) {
                return mb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", lhc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", lhc.p(X1), Integer.valueOf(mb8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-nb8Var.v1));
        if (ne2.K(M0, false) == null) {
            return null;
        }
        return mb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", ne2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ne2.K(M0, false), Integer.valueOf(mb8Var.a.id));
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
            return cn9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return cn9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final vcb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        vcb vcbVar = this.i;
        if (vcbVar != null || (storyItem = this.a) == null) {
            return vcbVar;
        }
        TLRPC.Document document = storyItem.music;
        vcb vcbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) ol.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                vcbVar2 = new vcb();
                vcbVar2.f = true;
                vcbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    vcbVar2.k = new SpannableStringBuilder(vcb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    vcbVar2.k = new SpannableStringBuilder(vcb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(vcb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    vcbVar2.k = append;
                    int length = append.length();
                    vcbVar2.k.append((CharSequence) " ・ ");
                    vcbVar2.k.setSpan(new ucb(), length, vcbVar2.k.length(), 33);
                    vcbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = vcbVar2;
        return vcbVar2;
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
            nb8 nb8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                pe4.H(nb8Var.w2);
                File J = pe4.J(wbb.B(nb8Var.w2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = pe4.J(document);
                    if (J2.exists()) {
                        return J2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File J3 = pe4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return pe4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = pe4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                pe4.H(nb8Var.w2);
                File L = pe4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                pe4.H(nb8Var.w2);
                return pe4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final vcb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        vcb vcbVar = this.j;
        if (vcbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            vcb vcbVar2 = null;
            if (storyItem != null) {
                int i = this.k.w2;
                if (storyItem.fwd_from != null) {
                    vcbVar2 = new vcb();
                    vcbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = uh3.n(peer);
                        vcbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            vcbVar2.k = new SpannableStringBuilder(s87.h6()).append((CharSequence) " ").append((CharSequence) lhc.r(yg7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = yg7.s1(i).M0(Long.valueOf(-n));
                            vcbVar2.k = new SpannableStringBuilder(ne2.V(M03) ? s87.F() : s87.m2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        vcbVar2.k = new SpannableStringBuilder(s87.h6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    vcbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        vcbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    vcbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = yg7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        vcbVar2 = new vcb();
                        vcbVar2.b = Long.valueOf(-M02.id);
                        vcbVar2.e = true;
                        vcbVar2.a = i;
                        vcbVar2.f = true;
                        vcbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        vcbVar2.k = new SpannableStringBuilder(ne2.V(M02) ? s87.F() : s87.m2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = vcbVar2;
                return vcbVar2;
            }
            vbb vbbVar = this.b;
            if (vbbVar != null) {
                vdb vdbVar = vbbVar.c;
                if (vdbVar != null) {
                    if (vdbVar.n) {
                        vcbVar2 = new vcb();
                        vcbVar2.k = vdbVar.p;
                        String str = vdbVar.s;
                        vcbVar2.l = str;
                        vcbVar2.f = TextUtils.isEmpty(str);
                    } else if (vdbVar.u && (arrayList = vdbVar.v) != null && arrayList.size() > 0) {
                        s87 s87Var = (s87) vdbVar.v.get(0);
                        long p = vdb.p(s87Var);
                        if (p < 0 && (M0 = yg7.s1(s87Var.K1).M0(Long.valueOf(-p))) != null) {
                            vcbVar2 = new vcb();
                            vcbVar2.b = Long.valueOf(p);
                            vcbVar2.e = true;
                            vcbVar2.a = s87Var.K1;
                            vcbVar2.f = true;
                            Boolean C = vdb.C(s87Var);
                            vcbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? s87Var.k.fwd_from.channel_post : s87Var.e1() : 0);
                            vcbVar2.k = new SpannableStringBuilder(ne2.V(M0) ? s87.F() : s87.m2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = vcbVar2;
                return vcbVar2;
            }
        }
        return vcbVar;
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
        vbb vbbVar = this.b;
        if (vbbVar != null) {
            return vbbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return s87.J4(document) || "video/mp4".equals(document.mime_type);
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
        nb8 nb8Var = this.k;
        wa8 wa8Var = nb8Var.E0;
        mb8 mb8Var = nb8Var.I1;
        vbb vbbVar = mb8Var.b;
        if (vbbVar != null) {
            CharSequence charSequence = vbbVar.c.C0;
            this.h = charSequence;
            CharSequence m = sx3.m(charSequence, wa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1));
            if (nb8Var.v1 < 0 || yg7.s1(nb8Var.w2).l5(X1)) {
                s87.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = mb8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, o9c.B0())) {
                String str = mb8Var.a.caption;
                this.h = str;
                CharSequence m2 = sx3.m(str, wa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || mb8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s87.B5(new SpannableStringBuilder(mb8Var.a.caption), mb8Var.a.entities, wa8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(sx3.m(valueOf, wa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (nb8Var.v1 < 0 || yg7.s1(nb8Var.w2).l5(yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1)))) ? 1 : 0;
                if (i != 0) {
                    s87.d(valueOf, true);
                }
                s87.b(valueOf, mb8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = mb8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = sx3.m(str2, wa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(s87.B5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, wa8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(sx3.m(valueOf2, wa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (nb8Var.v1 < 0 || yg7.s1(nb8Var.w2).l5(yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1)))) ? 1 : 0;
            if (i != 0) {
                s87.d(valueOf2, true);
            }
            s87.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
