// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class nb8 {
    public TL_stories.StoryItem a = null;
    public wbb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public wcb i;
    public wcb j;
    public final /* synthetic */ ob8 k;

    public nb8(ob8 ob8Var) {
        this.k = ob8Var;
    }

    public final boolean a() {
        wbb wbbVar = this.b;
        if (wbbVar != null) {
            return wbbVar.c.H0;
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
        TLRPC.Chat M0 = zg7.s1(this.k.w2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        ob8 ob8Var = this.k;
        nb8 nb8Var = ob8Var.I1;
        if (nb8Var.a == null) {
            return null;
        }
        long j = ob8Var.v1;
        int i = ob8Var.w2;
        if (j > 0) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(ob8Var.v1));
            if (mhc.p(X1) != null) {
                return nb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", mhc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", mhc.p(X1), Integer.valueOf(nb8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-ob8Var.v1));
        if (ne2.K(M0, false) == null) {
            return null;
        }
        return nb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", ne2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ne2.K(M0, false), Integer.valueOf(nb8Var.a.id));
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
            return dn9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return dn9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final wcb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        wcb wcbVar = this.i;
        if (wcbVar != null || (storyItem = this.a) == null) {
            return wcbVar;
        }
        TLRPC.Document document = storyItem.music;
        wcb wcbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) ol.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                wcbVar2 = new wcb();
                wcbVar2.f = true;
                wcbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    wcbVar2.k = new SpannableStringBuilder(wcb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    wcbVar2.k = new SpannableStringBuilder(wcb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(wcb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    wcbVar2.k = append;
                    int length = append.length();
                    wcbVar2.k.append((CharSequence) " ・ ");
                    wcbVar2.k.setSpan(new vcb(), length, wcbVar2.k.length(), 33);
                    wcbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = wcbVar2;
        return wcbVar2;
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
            ob8 ob8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                qe4.H(ob8Var.w2);
                File J = qe4.J(xbb.B(ob8Var.w2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = qe4.J(document);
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
                        File J3 = qe4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return qe4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = qe4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                qe4.H(ob8Var.w2);
                File L = qe4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                qe4.H(ob8Var.w2);
                return qe4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final wcb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        wcb wcbVar = this.j;
        if (wcbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            wcb wcbVar2 = null;
            if (storyItem != null) {
                int i = this.k.w2;
                if (storyItem.fwd_from != null) {
                    wcbVar2 = new wcb();
                    wcbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = uh3.n(peer);
                        wcbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            wcbVar2.k = new SpannableStringBuilder(t87.h6()).append((CharSequence) " ").append((CharSequence) mhc.r(zg7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = zg7.s1(i).M0(Long.valueOf(-n));
                            wcbVar2.k = new SpannableStringBuilder(ne2.V(M03) ? t87.F() : t87.m2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        wcbVar2.k = new SpannableStringBuilder(t87.h6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    wcbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        wcbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    wcbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = zg7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        wcbVar2 = new wcb();
                        wcbVar2.b = Long.valueOf(-M02.id);
                        wcbVar2.e = true;
                        wcbVar2.a = i;
                        wcbVar2.f = true;
                        wcbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        wcbVar2.k = new SpannableStringBuilder(ne2.V(M02) ? t87.F() : t87.m2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = wcbVar2;
                return wcbVar2;
            }
            wbb wbbVar = this.b;
            if (wbbVar != null) {
                wdb wdbVar = wbbVar.c;
                if (wdbVar != null) {
                    if (wdbVar.n) {
                        wcbVar2 = new wcb();
                        wcbVar2.k = wdbVar.p;
                        String str = wdbVar.s;
                        wcbVar2.l = str;
                        wcbVar2.f = TextUtils.isEmpty(str);
                    } else if (wdbVar.u && (arrayList = wdbVar.v) != null && arrayList.size() > 0) {
                        t87 t87Var = (t87) wdbVar.v.get(0);
                        long p = wdb.p(t87Var);
                        if (p < 0 && (M0 = zg7.s1(t87Var.K1).M0(Long.valueOf(-p))) != null) {
                            wcbVar2 = new wcb();
                            wcbVar2.b = Long.valueOf(p);
                            wcbVar2.e = true;
                            wcbVar2.a = t87Var.K1;
                            wcbVar2.f = true;
                            Boolean C = wdb.C(t87Var);
                            wcbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? t87Var.k.fwd_from.channel_post : t87Var.e1() : 0);
                            wcbVar2.k = new SpannableStringBuilder(ne2.V(M0) ? t87.F() : t87.m2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = wcbVar2;
                return wcbVar2;
            }
        }
        return wcbVar;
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
        wbb wbbVar = this.b;
        if (wbbVar != null) {
            return wbbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return t87.J4(document) || "video/mp4".equals(document.mime_type);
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
        ob8 ob8Var = this.k;
        xa8 xa8Var = ob8Var.E0;
        nb8 nb8Var = ob8Var.I1;
        wbb wbbVar = nb8Var.b;
        if (wbbVar != null) {
            CharSequence charSequence = wbbVar.c.C0;
            this.h = charSequence;
            CharSequence m = sx3.m(charSequence, xa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = zg7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1));
            if (ob8Var.v1 < 0 || zg7.s1(ob8Var.w2).l5(X1)) {
                t87.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = nb8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, p9c.B0())) {
                String str = nb8Var.a.caption;
                this.h = str;
                CharSequence m2 = sx3.m(str, xa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || nb8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(t87.B5(new SpannableStringBuilder(nb8Var.a.caption), nb8Var.a.entities, xa8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(sx3.m(valueOf, xa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (ob8Var.v1 < 0 || zg7.s1(ob8Var.w2).l5(zg7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1)))) ? 1 : 0;
                if (i != 0) {
                    t87.d(valueOf, true);
                }
                t87.b(valueOf, nb8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = nb8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = sx3.m(str2, xa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(t87.B5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, xa8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(sx3.m(valueOf2, xa8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (ob8Var.v1 < 0 || zg7.s1(ob8Var.w2).l5(zg7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1)))) ? 1 : 0;
            if (i != 0) {
                t87.d(valueOf2, true);
            }
            t87.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
