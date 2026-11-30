// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class s98 {
    public TL_stories.StoryItem a = null;
    public y9b b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public xab i;
    public xab j;
    public final /* synthetic */ t98 k;

    public s98(t98 t98Var) {
        this.k = t98Var;
    }

    public final boolean a() {
        y9b y9bVar = this.b;
        if (y9bVar != null) {
            return y9bVar.c.H0;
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
        TLRPC.Chat M0 = ef7.s1(this.k.s2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        t98 t98Var = this.k;
        s98 s98Var = t98Var.E1;
        if (s98Var.a == null) {
            return null;
        }
        long j = t98Var.r1;
        int i = t98Var.s2;
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(t98Var.r1));
            if (jfc.p(X1) != null) {
                return s98Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", jfc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", jfc.p(X1), Integer.valueOf(s98Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-t98Var.r1));
        if (gd2.K(M0, false) == null) {
            return null;
        }
        return s98Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", gd2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", gd2.K(M0, false), Integer.valueOf(s98Var.a.id));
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
            return jl9.k(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return jl9.k(sb2, this.a.media.document.dc_id, "dc");
    }

    public final xab e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        xab xabVar = this.i;
        if (xabVar != null || (storyItem = this.a) == null) {
            return xabVar;
        }
        TLRPC.Document document = storyItem.music;
        xab xabVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) hl.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                xabVar2 = new xab();
                xabVar2.f = true;
                xabVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    xabVar2.k = new SpannableStringBuilder(xab.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    xabVar2.k = new SpannableStringBuilder(xab.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(xab.d()).append((CharSequence) " ").append((CharSequence) str2);
                    xabVar2.k = append;
                    int length = append.length();
                    xabVar2.k.append((CharSequence) " ・ ");
                    xabVar2.k.setSpan(new wab(), length, xabVar2.k.length(), 33);
                    xabVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = xabVar2;
        return xabVar2;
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
            t98 t98Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                zc4.H(t98Var.s2);
                File J = zc4.J(z9b.B(t98Var.s2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = zc4.J(document);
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
                        File J3 = zc4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return zc4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = zc4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                zc4.H(t98Var.s2);
                File K = zc4.K(x, null, true, true);
                if (K.exists()) {
                    return K;
                }
                zc4.H(t98Var.s2);
                return zc4.K(x, null, false, true);
            }
        }
        return null;
    }

    public final xab g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        xab xabVar = this.j;
        if (xabVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            xab xabVar2 = null;
            if (storyItem != null) {
                int i = this.k.s2;
                if (storyItem.fwd_from != null) {
                    xabVar2 = new xab();
                    xabVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = ig3.n(peer);
                        xabVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            xabVar2.k = new SpannableStringBuilder(a77.g6()).append((CharSequence) " ").append((CharSequence) jfc.r(ef7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = ef7.s1(i).M0(Long.valueOf(-n));
                            xabVar2.k = new SpannableStringBuilder(gd2.V(M03) ? a77.F() : a77.m2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        xabVar2.k = new SpannableStringBuilder(a77.g6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    xabVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        xabVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    xabVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = ef7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        xabVar2 = new xab();
                        xabVar2.b = Long.valueOf(-M02.id);
                        xabVar2.e = true;
                        xabVar2.a = i;
                        xabVar2.f = true;
                        xabVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        xabVar2.k = new SpannableStringBuilder(gd2.V(M02) ? a77.F() : a77.m2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = xabVar2;
                return xabVar2;
            }
            y9b y9bVar = this.b;
            if (y9bVar != null) {
                zbb zbbVar = y9bVar.c;
                if (zbbVar != null) {
                    if (zbbVar.n) {
                        xabVar2 = new xab();
                        xabVar2.k = zbbVar.p;
                        String str = zbbVar.s;
                        xabVar2.l = str;
                        xabVar2.f = TextUtils.isEmpty(str);
                    } else if (zbbVar.u && (arrayList = zbbVar.v) != null && arrayList.size() > 0) {
                        a77 a77Var = (a77) zbbVar.v.get(0);
                        long p = zbb.p(a77Var);
                        if (p < 0 && (M0 = ef7.s1(a77Var.K1).M0(Long.valueOf(-p))) != null) {
                            xabVar2 = new xab();
                            xabVar2.b = Long.valueOf(p);
                            xabVar2.e = true;
                            xabVar2.a = a77Var.K1;
                            xabVar2.f = true;
                            Boolean C = zbb.C(a77Var);
                            xabVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? a77Var.k.fwd_from.channel_post : a77Var.e1() : 0);
                            xabVar2.k = new SpannableStringBuilder(gd2.V(M0) ? a77.F() : a77.m2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = xabVar2;
                return xabVar2;
            }
        }
        return xabVar;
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
        y9b y9bVar = this.b;
        if (y9bVar != null) {
            return y9bVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return a77.J4(document) || "video/mp4".equals(document.mime_type);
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
        t98 t98Var = this.k;
        d98 d98Var = t98Var.A0;
        s98 s98Var = t98Var.E1;
        y9b y9bVar = s98Var.b;
        if (y9bVar != null) {
            CharSequence charSequence = y9bVar.c.C0;
            this.h = charSequence;
            CharSequence m = bw3.m(charSequence, d98Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1));
            if (t98Var.r1 < 0 || ef7.s1(t98Var.s2).m5(X1)) {
                a77.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, p7c.H0())) {
                String str = s98Var.a.caption;
                this.h = str;
                CharSequence m2 = bw3.m(str, d98Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || s98Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.A5(new SpannableStringBuilder(s98Var.a.caption), s98Var.a.entities, d98Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(bw3.m(valueOf, d98Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (t98Var.r1 < 0 || ef7.s1(t98Var.s2).m5(ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1)))) ? 1 : 0;
                if (i != 0) {
                    a77.d(valueOf, true);
                }
                a77.b(valueOf, s98Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = s98Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = bw3.m(str2, d98Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(a77.A5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, d98Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(bw3.m(valueOf2, d98Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (t98Var.r1 < 0 || ef7.s1(t98Var.s2).m5(ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1)))) ? 1 : 0;
            if (i != 0) {
                a77.d(valueOf2, true);
            }
            a77.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
