// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class im8 {
    public TL_stories.StoryItem a = null;
    public tob b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public tpb i;
    public tpb j;
    public final /* synthetic */ jm8 k;

    public im8(jm8 jm8Var) {
        this.k = jm8Var;
    }

    public final boolean a() {
        tob tobVar = this.b;
        if (tobVar != null) {
            return tobVar.c.H0;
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
        TLRPC.Chat O0 = cq7.w1(this.k.g2).O0(Long.valueOf(-storyItem.dialogId));
        return O0 == null || !O0.noforwards;
    }

    public final String b() {
        jm8 jm8Var = this.k;
        im8 im8Var = jm8Var.s1;
        if (im8Var.a == null) {
            return null;
        }
        long j = jm8Var.f1;
        int i = jm8Var.g2;
        if (j > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(jm8Var.f1));
            if (lvc.p(b2) != null) {
                return im8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", lvc.p(b2)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", lvc.p(b2), Integer.valueOf(im8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-jm8Var.f1));
        if (fh2.K(O0, false) == null) {
            return null;
        }
        return im8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", fh2.K(O0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", fh2.K(O0, false), Integer.valueOf(im8Var.a.id));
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
            return bxb.j(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return bxb.j(sb2, this.a.media.document.dc_id, "dc");
    }

    public final tpb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        tpb tpbVar = this.i;
        if (tpbVar != null || (storyItem = this.a) == null) {
            return tpbVar;
        }
        TLRPC.Document document = storyItem.music;
        tpb tpbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) cn.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                tpbVar2 = new tpb();
                tpbVar2.f = true;
                tpbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    tpbVar2.k = new SpannableStringBuilder(tpb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    tpbVar2.k = new SpannableStringBuilder(tpb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(tpb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    tpbVar2.k = append;
                    int length = append.length();
                    tpbVar2.k.append((CharSequence) " ・ ");
                    tpbVar2.k.setSpan(new spb(), length, tpbVar2.k.length(), 33);
                    tpbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = tpbVar2;
        return tpbVar2;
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
            jm8 jm8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                mk4.I(jm8Var.g2);
                File L = mk4.L(uob.B(jm8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = mk4.L(document);
                    if (L2.exists()) {
                        return L2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File L3 = mk4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return mk4.L(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = mk4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                mk4.I(jm8Var.g2);
                File M = mk4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                mk4.I(jm8Var.g2);
                return mk4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final tpb g() {
        ArrayList arrayList;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        tpb tpbVar = this.j;
        if (tpbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            tpb tpbVar2 = null;
            if (storyItem != null) {
                int i = this.k.g2;
                if (storyItem.fwd_from != null) {
                    tpbVar2 = new tpb();
                    tpbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = im3.n(peer);
                        tpbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            tpbVar2.k = new SpannableStringBuilder(qh7.v6()).append((CharSequence) " ").append((CharSequence) lvc.r(cq7.w1(i).b2(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat O03 = cq7.w1(i).O0(Long.valueOf(-n));
                            tpbVar2.k = new SpannableStringBuilder(fh2.V(O03) ? qh7.G() : qh7.u2()).append((CharSequence) " ").append((CharSequence) (O03 != null ? O03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        tpbVar2.k = new SpannableStringBuilder(qh7.v6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    tpbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        tpbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    tpbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (O02 = cq7.w1(i).O0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        tpbVar2 = new tpb();
                        tpbVar2.b = Long.valueOf(-O02.id);
                        tpbVar2.e = true;
                        tpbVar2.a = i;
                        tpbVar2.f = true;
                        tpbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        tpbVar2.k = new SpannableStringBuilder(fh2.V(O02) ? qh7.G() : qh7.u2()).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = tpbVar2;
                return tpbVar2;
            }
            tob tobVar = this.b;
            if (tobVar != null) {
                crb crbVar = tobVar.c;
                if (crbVar != null) {
                    if (crbVar.n) {
                        tpbVar2 = new tpb();
                        tpbVar2.k = crbVar.p;
                        String str = crbVar.s;
                        tpbVar2.l = str;
                        tpbVar2.f = TextUtils.isEmpty(str);
                    } else if (crbVar.u && (arrayList = crbVar.v) != null && arrayList.size() > 0) {
                        qh7 qh7Var = (qh7) crbVar.v.get(0);
                        long p = crb.p(qh7Var);
                        if (p < 0 && (O0 = cq7.w1(qh7Var.K1).O0(Long.valueOf(-p))) != null) {
                            tpbVar2 = new tpb();
                            tpbVar2.b = Long.valueOf(p);
                            tpbVar2.e = true;
                            tpbVar2.a = qh7Var.K1;
                            tpbVar2.f = true;
                            Boolean C = crb.C(qh7Var);
                            tpbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? qh7Var.k.fwd_from.channel_post : qh7Var.i1() : 0);
                            tpbVar2.k = new SpannableStringBuilder(fh2.V(O0) ? qh7.G() : qh7.u2()).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = tpbVar2;
                return tpbVar2;
            }
        }
        return tpbVar;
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
        tob tobVar = this.b;
        if (tobVar != null) {
            return tobVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return qh7.W4(document) || "video/mp4".equals(document.mime_type);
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
        jm8 jm8Var = this.k;
        ul8 ul8Var = jm8Var.o0;
        im8 im8Var = jm8Var.s1;
        tob tobVar = im8Var.b;
        if (tobVar != null) {
            CharSequence charSequence = tobVar.c.C0;
            this.h = charSequence;
            CharSequence m = s24.m(charSequence, ul8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User b2 = cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1));
            if (jm8Var.f1 < 0 || cq7.w1(jm8Var.g2).s5(b2)) {
                qh7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = im8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, onc.D0())) {
                String str = im8Var.a.caption;
                this.h = str;
                CharSequence m2 = s24.m(str, ul8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || im8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.O5(new SpannableStringBuilder(im8Var.a.caption), im8Var.a.entities, ul8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(s24.m(valueOf, ul8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (jm8Var.f1 < 0 || cq7.w1(jm8Var.g2).s5(cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1)))) ? 1 : 0;
                if (i != 0) {
                    qh7.d(valueOf, true);
                }
                qh7.b(valueOf, im8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = im8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = s24.m(str2, ul8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(qh7.O5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, ul8Var.e0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(s24.m(valueOf2, ul8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (jm8Var.f1 < 0 || cq7.w1(jm8Var.g2).s5(cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1)))) ? 1 : 0;
            if (i != 0) {
                qh7.d(valueOf2, true);
            }
            qh7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
