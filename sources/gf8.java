// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class gf8 {
    public TL_stories.StoryItem a = null;
    public dgb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public chb i;
    public chb j;
    public final /* synthetic */ hf8 k;

    public gf8(hf8 hf8Var) {
        this.k = hf8Var;
    }

    public final boolean a() {
        dgb dgbVar = this.b;
        if (dgbVar != null) {
            return dgbVar.c.H0;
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
        TLRPC.Chat M0 = oj7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        hf8 hf8Var = this.k;
        gf8 gf8Var = hf8Var.p1;
        if (gf8Var.a == null) {
            return null;
        }
        long j = hf8Var.c1;
        int i = hf8Var.d2;
        if (j > 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(hf8Var.c1));
            if (wlc.p(X1) != null) {
                return gf8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", wlc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", wlc.p(X1), Integer.valueOf(gf8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-hf8Var.c1));
        if (bf2.K(M0, false) == null) {
            return null;
        }
        return gf8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(gf8Var.a.id));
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
            return ss9.k(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return ss9.k(sb2, this.a.media.document.dc_id, "dc");
    }

    public final chb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        chb chbVar = this.i;
        if (chbVar != null || (storyItem = this.a) == null) {
            return chbVar;
        }
        TLRPC.Document document = storyItem.music;
        chb chbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                chbVar2 = new chb();
                chbVar2.f = true;
                chbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    chbVar2.k = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    chbVar2.k = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    chbVar2.k = append;
                    int length = append.length();
                    chbVar2.k.append((CharSequence) " ・ ");
                    chbVar2.k.setSpan(new bhb(), length, chbVar2.k.length(), 33);
                    chbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = chbVar2;
        return chbVar2;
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
            hf8 hf8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                xf4.H(hf8Var.d2);
                File K = xf4.K(egb.B(hf8Var.d2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = xf4.K(document);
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
                        File K3 = xf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return xf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = xf4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                xf4.H(hf8Var.d2);
                File L = xf4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                xf4.H(hf8Var.d2);
                return xf4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final chb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        chb chbVar = this.j;
        if (chbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            chb chbVar2 = null;
            if (storyItem != null) {
                int i = this.k.d2;
                if (storyItem.fwd_from != null) {
                    chbVar2 = new chb();
                    chbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = si3.n(peer);
                        chbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            chbVar2.k = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append((CharSequence) wlc.r(oj7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = oj7.s1(i).M0(Long.valueOf(-n));
                            chbVar2.k = new SpannableStringBuilder(bf2.V(M03) ? db7.F() : db7.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        chbVar2.k = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    chbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        chbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    chbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = oj7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        chbVar2 = new chb();
                        chbVar2.b = Long.valueOf(-M02.id);
                        chbVar2.e = true;
                        chbVar2.a = i;
                        chbVar2.f = true;
                        chbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        chbVar2.k = new SpannableStringBuilder(bf2.V(M02) ? db7.F() : db7.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = chbVar2;
                return chbVar2;
            }
            dgb dgbVar = this.b;
            if (dgbVar != null) {
                iib iibVar = dgbVar.c;
                if (iibVar != null) {
                    if (iibVar.n) {
                        chbVar2 = new chb();
                        chbVar2.k = iibVar.p;
                        String str = iibVar.s;
                        chbVar2.l = str;
                        chbVar2.f = TextUtils.isEmpty(str);
                    } else if (iibVar.u && (arrayList = iibVar.v) != null && arrayList.size() > 0) {
                        db7 db7Var = (db7) iibVar.v.get(0);
                        long p = iib.p(db7Var);
                        if (p < 0 && (M0 = oj7.s1(db7Var.K1).M0(Long.valueOf(-p))) != null) {
                            chbVar2 = new chb();
                            chbVar2.b = Long.valueOf(p);
                            chbVar2.e = true;
                            chbVar2.a = db7Var.K1;
                            chbVar2.f = true;
                            Boolean C = iib.C(db7Var);
                            chbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? db7Var.k.fwd_from.channel_post : db7Var.f1() : 0);
                            chbVar2.k = new SpannableStringBuilder(bf2.V(M0) ? db7.F() : db7.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = chbVar2;
                return chbVar2;
            }
        }
        return chbVar;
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
        dgb dgbVar = this.b;
        if (dgbVar != null) {
            return dgbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return db7.M4(document) || "video/mp4".equals(document.mime_type);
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
        hf8 hf8Var = this.k;
        re8 re8Var = hf8Var.l0;
        gf8 gf8Var = hf8Var.p1;
        dgb dgbVar = gf8Var.b;
        if (dgbVar != null) {
            CharSequence charSequence = dgbVar.c.C0;
            this.h = charSequence;
            CharSequence m = ry3.m(charSequence, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1));
            if (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(X1)) {
                db7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = gf8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, bec.C0())) {
                String str = gf8Var.a.caption;
                this.h = str;
                CharSequence m2 = ry3.m(str, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || gf8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(db7.E5(new SpannableStringBuilder(gf8Var.a.caption), gf8Var.a.entities, re8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ry3.m(valueOf, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1)))) ? 1 : 0;
                if (i != 0) {
                    db7.d(valueOf, true);
                }
                db7.b(valueOf, gf8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = gf8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = ry3.m(str2, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(db7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, re8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(ry3.m(valueOf2, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1)))) ? 1 : 0;
            if (i != 0) {
                db7.d(valueOf2, true);
            }
            db7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
