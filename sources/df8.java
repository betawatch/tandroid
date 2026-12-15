// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class df8 {
    public TL_stories.StoryItem a = null;
    public agb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public zgb i;
    public zgb j;
    public final /* synthetic */ ef8 k;

    public df8(ef8 ef8Var) {
        this.k = ef8Var;
    }

    public final boolean a() {
        agb agbVar = this.b;
        if (agbVar != null) {
            return agbVar.c.H0;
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
        TLRPC.Chat M0 = lj7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        ef8 ef8Var = this.k;
        df8 df8Var = ef8Var.p1;
        if (df8Var.a == null) {
            return null;
        }
        long j = ef8Var.c1;
        int i = ef8Var.d2;
        if (j > 0) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(ef8Var.c1));
            if (rlc.p(X1) != null) {
                return df8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", rlc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", rlc.p(X1), Integer.valueOf(df8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-ef8Var.c1));
        if (bf2.K(M0, false) == null) {
            return null;
        }
        return df8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(df8Var.a.id));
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
            return ps9.k(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return ps9.k(sb2, this.a.media.document.dc_id, "dc");
    }

    public final zgb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        zgb zgbVar = this.i;
        if (zgbVar != null || (storyItem = this.a) == null) {
            return zgbVar;
        }
        TLRPC.Document document = storyItem.music;
        zgb zgbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                zgbVar2 = new zgb();
                zgbVar2.f = true;
                zgbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    zgbVar2.k = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    zgbVar2.k = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    zgbVar2.k = append;
                    int length = append.length();
                    zgbVar2.k.append((CharSequence) " ・ ");
                    zgbVar2.k.setSpan(new ygb(), length, zgbVar2.k.length(), 33);
                    zgbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = zgbVar2;
        return zgbVar2;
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
            ef8 ef8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                wf4.H(ef8Var.d2);
                File K = wf4.K(bgb.B(ef8Var.d2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = wf4.K(document);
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
                        File K3 = wf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return wf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = wf4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                wf4.H(ef8Var.d2);
                File L = wf4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                wf4.H(ef8Var.d2);
                return wf4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final zgb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        zgb zgbVar = this.j;
        if (zgbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            zgb zgbVar2 = null;
            if (storyItem != null) {
                int i = this.k.d2;
                if (storyItem.fwd_from != null) {
                    zgbVar2 = new zgb();
                    zgbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = si3.n(peer);
                        zgbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            zgbVar2.k = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append((CharSequence) rlc.r(lj7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = lj7.s1(i).M0(Long.valueOf(-n));
                            zgbVar2.k = new SpannableStringBuilder(bf2.V(M03) ? ab7.F() : ab7.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        zgbVar2.k = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    zgbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        zgbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    zgbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = lj7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        zgbVar2 = new zgb();
                        zgbVar2.b = Long.valueOf(-M02.id);
                        zgbVar2.e = true;
                        zgbVar2.a = i;
                        zgbVar2.f = true;
                        zgbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        zgbVar2.k = new SpannableStringBuilder(bf2.V(M02) ? ab7.F() : ab7.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = zgbVar2;
                return zgbVar2;
            }
            agb agbVar = this.b;
            if (agbVar != null) {
                dib dibVar = agbVar.c;
                if (dibVar != null) {
                    if (dibVar.n) {
                        zgbVar2 = new zgb();
                        zgbVar2.k = dibVar.p;
                        String str = dibVar.s;
                        zgbVar2.l = str;
                        zgbVar2.f = TextUtils.isEmpty(str);
                    } else if (dibVar.u && (arrayList = dibVar.v) != null && arrayList.size() > 0) {
                        ab7 ab7Var = (ab7) dibVar.v.get(0);
                        long p = dib.p(ab7Var);
                        if (p < 0 && (M0 = lj7.s1(ab7Var.K1).M0(Long.valueOf(-p))) != null) {
                            zgbVar2 = new zgb();
                            zgbVar2.b = Long.valueOf(p);
                            zgbVar2.e = true;
                            zgbVar2.a = ab7Var.K1;
                            zgbVar2.f = true;
                            Boolean C = dib.C(ab7Var);
                            zgbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? ab7Var.k.fwd_from.channel_post : ab7Var.f1() : 0);
                            zgbVar2.k = new SpannableStringBuilder(bf2.V(M0) ? ab7.F() : ab7.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = zgbVar2;
                return zgbVar2;
            }
        }
        return zgbVar;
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
        agb agbVar = this.b;
        if (agbVar != null) {
            return agbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return ab7.M4(document) || "video/mp4".equals(document.mime_type);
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
        ef8 ef8Var = this.k;
        oe8 oe8Var = ef8Var.l0;
        df8 df8Var = ef8Var.p1;
        agb agbVar = df8Var.b;
        if (agbVar != null) {
            CharSequence charSequence = agbVar.c.C0;
            this.h = charSequence;
            CharSequence m = qy3.m(charSequence, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
            if (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(X1)) {
                ab7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, xdc.C0())) {
                String str = df8Var.a.caption;
                this.h = str;
                CharSequence m2 = qy3.m(str, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || df8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ab7.E5(new SpannableStringBuilder(df8Var.a.caption), df8Var.a.entities, oe8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(qy3.m(valueOf, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1)))) ? 1 : 0;
                if (i != 0) {
                    ab7.d(valueOf, true);
                }
                ab7.b(valueOf, df8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = df8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = qy3.m(str2, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(ab7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, oe8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(qy3.m(valueOf2, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1)))) ? 1 : 0;
            if (i != 0) {
                ab7.d(valueOf2, true);
            }
            ab7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
