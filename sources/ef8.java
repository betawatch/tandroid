// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ef8 {
    public TL_stories.StoryItem a = null;
    public bgb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public ahb i;
    public ahb j;
    public final /* synthetic */ ff8 k;

    public ef8(ff8 ff8Var) {
        this.k = ff8Var;
    }

    public final boolean a() {
        bgb bgbVar = this.b;
        if (bgbVar != null) {
            return bgbVar.c.H0;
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
        TLRPC.Chat M0 = mj7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        ff8 ff8Var = this.k;
        ef8 ef8Var = ff8Var.p1;
        if (ef8Var.a == null) {
            return null;
        }
        long j = ff8Var.c1;
        int i = ff8Var.d2;
        if (j > 0) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(ff8Var.c1));
            if (tlc.p(X1) != null) {
                return ef8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", tlc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", tlc.p(X1), Integer.valueOf(ef8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-ff8Var.c1));
        if (bf2.K(M0, false) == null) {
            return null;
        }
        return ef8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(ef8Var.a.id));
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
            return qs9.k(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return qs9.k(sb2, this.a.media.document.dc_id, "dc");
    }

    public final ahb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        ahb ahbVar = this.i;
        if (ahbVar != null || (storyItem = this.a) == null) {
            return ahbVar;
        }
        TLRPC.Document document = storyItem.music;
        ahb ahbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                ahbVar2 = new ahb();
                ahbVar2.f = true;
                ahbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    ahbVar2.k = new SpannableStringBuilder(ahb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    ahbVar2.k = new SpannableStringBuilder(ahb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(ahb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    ahbVar2.k = append;
                    int length = append.length();
                    ahbVar2.k.append((CharSequence) " ・ ");
                    ahbVar2.k.setSpan(new zgb(), length, ahbVar2.k.length(), 33);
                    ahbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = ahbVar2;
        return ahbVar2;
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
            ff8 ff8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                xf4.H(ff8Var.d2);
                File K = xf4.K(cgb.B(ff8Var.d2, this.a));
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
                xf4.H(ff8Var.d2);
                File L = xf4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                xf4.H(ff8Var.d2);
                return xf4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final ahb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        ahb ahbVar = this.j;
        if (ahbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            ahb ahbVar2 = null;
            if (storyItem != null) {
                int i = this.k.d2;
                if (storyItem.fwd_from != null) {
                    ahbVar2 = new ahb();
                    ahbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = si3.n(peer);
                        ahbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            ahbVar2.k = new SpannableStringBuilder(bb7.l6()).append((CharSequence) " ").append((CharSequence) tlc.r(mj7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = mj7.s1(i).M0(Long.valueOf(-n));
                            ahbVar2.k = new SpannableStringBuilder(bf2.V(M03) ? bb7.F() : bb7.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        ahbVar2.k = new SpannableStringBuilder(bb7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    ahbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        ahbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    ahbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = mj7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        ahbVar2 = new ahb();
                        ahbVar2.b = Long.valueOf(-M02.id);
                        ahbVar2.e = true;
                        ahbVar2.a = i;
                        ahbVar2.f = true;
                        ahbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        ahbVar2.k = new SpannableStringBuilder(bf2.V(M02) ? bb7.F() : bb7.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = ahbVar2;
                return ahbVar2;
            }
            bgb bgbVar = this.b;
            if (bgbVar != null) {
                gib gibVar = bgbVar.c;
                if (gibVar != null) {
                    if (gibVar.n) {
                        ahbVar2 = new ahb();
                        ahbVar2.k = gibVar.p;
                        String str = gibVar.s;
                        ahbVar2.l = str;
                        ahbVar2.f = TextUtils.isEmpty(str);
                    } else if (gibVar.u && (arrayList = gibVar.v) != null && arrayList.size() > 0) {
                        bb7 bb7Var = (bb7) gibVar.v.get(0);
                        long p = gib.p(bb7Var);
                        if (p < 0 && (M0 = mj7.s1(bb7Var.K1).M0(Long.valueOf(-p))) != null) {
                            ahbVar2 = new ahb();
                            ahbVar2.b = Long.valueOf(p);
                            ahbVar2.e = true;
                            ahbVar2.a = bb7Var.K1;
                            ahbVar2.f = true;
                            Boolean C = gib.C(bb7Var);
                            ahbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? bb7Var.k.fwd_from.channel_post : bb7Var.f1() : 0);
                            ahbVar2.k = new SpannableStringBuilder(bf2.V(M0) ? bb7.F() : bb7.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = ahbVar2;
                return ahbVar2;
            }
        }
        return ahbVar;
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
        bgb bgbVar = this.b;
        if (bgbVar != null) {
            return bgbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return bb7.M4(document) || "video/mp4".equals(document.mime_type);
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
        ff8 ff8Var = this.k;
        pe8 pe8Var = ff8Var.l0;
        ef8 ef8Var = ff8Var.p1;
        bgb bgbVar = ef8Var.b;
        if (bgbVar != null) {
            CharSequence charSequence = bgbVar.c.C0;
            this.h = charSequence;
            CharSequence m = ry3.m(charSequence, pe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1));
            if (ff8Var.c1 < 0 || mj7.s1(ff8Var.d2).n5(X1)) {
                bb7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = ef8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, zdc.C0())) {
                String str = ef8Var.a.caption;
                this.h = str;
                CharSequence m2 = ry3.m(str, pe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || ef8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bb7.E5(new SpannableStringBuilder(ef8Var.a.caption), ef8Var.a.entities, pe8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ry3.m(valueOf, pe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (ff8Var.c1 < 0 || mj7.s1(ff8Var.d2).n5(mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1)))) ? 1 : 0;
                if (i != 0) {
                    bb7.d(valueOf, true);
                }
                bb7.b(valueOf, ef8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = ef8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = ry3.m(str2, pe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(bb7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, pe8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(ry3.m(valueOf2, pe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (ff8Var.c1 < 0 || mj7.s1(ff8Var.d2).n5(mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1)))) ? 1 : 0;
            if (i != 0) {
                bb7.d(valueOf2, true);
            }
            bb7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
