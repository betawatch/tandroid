// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cd8 {
    public TL_stories.StoryItem a = null;
    public udb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public ueb i;
    public ueb j;
    public final /* synthetic */ dd8 k;

    public cd8(dd8 dd8Var) {
        this.k = dd8Var;
    }

    public final boolean a() {
        udb udbVar = this.b;
        if (udbVar != null) {
            return udbVar.c.H0;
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
        TLRPC.Chat M0 = qh7.s1(this.k.c2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        dd8 dd8Var = this.k;
        cd8 cd8Var = dd8Var.o1;
        if (cd8Var.a == null) {
            return null;
        }
        long j = dd8Var.b1;
        int i = dd8Var.c2;
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(dd8Var.b1));
            if (ijc.p(X1) != null) {
                return cd8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", ijc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ijc.p(X1), Integer.valueOf(cd8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-dd8Var.b1));
        if (se2.K(M0, false) == null) {
            return null;
        }
        return cd8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", se2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", se2.K(M0, false), Integer.valueOf(cd8Var.a.id));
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
            return to9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return to9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final ueb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        ueb uebVar = this.i;
        if (uebVar != null || (storyItem = this.a) == null) {
            return uebVar;
        }
        TLRPC.Document document = storyItem.music;
        ueb uebVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) ul.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                uebVar2 = new ueb();
                uebVar2.f = true;
                uebVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    uebVar2.k = new SpannableStringBuilder(ueb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    uebVar2.k = new SpannableStringBuilder(ueb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(ueb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    uebVar2.k = append;
                    int length = append.length();
                    uebVar2.k.append((CharSequence) " ・ ");
                    uebVar2.k.setSpan(new teb(), length, uebVar2.k.length(), 33);
                    uebVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = uebVar2;
        return uebVar2;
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
            dd8 dd8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                df4.H(dd8Var.c2);
                File K = df4.K(vdb.B(dd8Var.c2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = df4.K(document);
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
                        File K3 = df4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return df4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = df4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                df4.H(dd8Var.c2);
                File L = df4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                df4.H(dd8Var.c2);
                return df4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final ueb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        ueb uebVar = this.j;
        if (uebVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            ueb uebVar2 = null;
            if (storyItem != null) {
                int i = this.k.c2;
                if (storyItem.fwd_from != null) {
                    uebVar2 = new ueb();
                    uebVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = ai3.n(peer);
                        uebVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            uebVar2.k = new SpannableStringBuilder(k97.i6()).append((CharSequence) " ").append((CharSequence) ijc.r(qh7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = qh7.s1(i).M0(Long.valueOf(-n));
                            uebVar2.k = new SpannableStringBuilder(se2.V(M03) ? k97.F() : k97.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        uebVar2.k = new SpannableStringBuilder(k97.i6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    uebVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        uebVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    uebVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = qh7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        uebVar2 = new ueb();
                        uebVar2.b = Long.valueOf(-M02.id);
                        uebVar2.e = true;
                        uebVar2.a = i;
                        uebVar2.f = true;
                        uebVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        uebVar2.k = new SpannableStringBuilder(se2.V(M02) ? k97.F() : k97.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = uebVar2;
                return uebVar2;
            }
            udb udbVar = this.b;
            if (udbVar != null) {
                ufb ufbVar = udbVar.c;
                if (ufbVar != null) {
                    if (ufbVar.n) {
                        uebVar2 = new ueb();
                        uebVar2.k = ufbVar.p;
                        String str = ufbVar.s;
                        uebVar2.l = str;
                        uebVar2.f = TextUtils.isEmpty(str);
                    } else if (ufbVar.u && (arrayList = ufbVar.v) != null && arrayList.size() > 0) {
                        k97 k97Var = (k97) ufbVar.v.get(0);
                        long p = ufb.p(k97Var);
                        if (p < 0 && (M0 = qh7.s1(k97Var.K1).M0(Long.valueOf(-p))) != null) {
                            uebVar2 = new ueb();
                            uebVar2.b = Long.valueOf(p);
                            uebVar2.e = true;
                            uebVar2.a = k97Var.K1;
                            uebVar2.f = true;
                            Boolean C = ufb.C(k97Var);
                            uebVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? k97Var.k.fwd_from.channel_post : k97Var.f1() : 0);
                            uebVar2.k = new SpannableStringBuilder(se2.V(M0) ? k97.F() : k97.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = uebVar2;
                return uebVar2;
            }
        }
        return uebVar;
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
        udb udbVar = this.b;
        if (udbVar != null) {
            return udbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return k97.K4(document) || "video/mp4".equals(document.mime_type);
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
        dd8 dd8Var = this.k;
        oc8 oc8Var = dd8Var.k0;
        cd8 cd8Var = dd8Var.o1;
        udb udbVar = cd8Var.b;
        if (udbVar != null) {
            CharSequence charSequence = udbVar.c.C0;
            this.h = charSequence;
            CharSequence m = yx3.m(charSequence, oc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1));
            if (dd8Var.b1 < 0 || qh7.s1(dd8Var.c2).n5(X1)) {
                k97.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, jbc.C0())) {
                String str = cd8Var.a.caption;
                this.h = str;
                CharSequence m2 = yx3.m(str, oc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || cd8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.C5(new SpannableStringBuilder(cd8Var.a.caption), cd8Var.a.entities, oc8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(yx3.m(valueOf, oc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (dd8Var.b1 < 0 || qh7.s1(dd8Var.c2).n5(qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1)))) ? 1 : 0;
                if (i != 0) {
                    k97.d(valueOf, true);
                }
                k97.b(valueOf, cd8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = cd8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = yx3.m(str2, oc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(k97.C5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, oc8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(yx3.m(valueOf2, oc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (dd8Var.b1 < 0 || qh7.s1(dd8Var.c2).n5(qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1)))) ? 1 : 0;
            if (i != 0) {
                k97.d(valueOf2, true);
            }
            k97.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
