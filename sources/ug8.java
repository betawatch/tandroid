// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ug8 {
    public TL_stories.StoryItem a = null;
    public xhb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public wib i;
    public wib j;
    public final /* synthetic */ vg8 k;

    public ug8(vg8 vg8Var) {
        this.k = vg8Var;
    }

    public final boolean a() {
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            return xhbVar.c.H0;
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
        TLRPC.Chat M0 = pk7.u1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        vg8 vg8Var = this.k;
        ug8 ug8Var = vg8Var.p1;
        if (ug8Var.a == null) {
            return null;
        }
        long j = vg8Var.c1;
        int i = vg8Var.d2;
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(vg8Var.c1));
            if (moc.p(Z1) != null) {
                return ug8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", moc.p(Z1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", moc.p(Z1), Integer.valueOf(ug8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-vg8Var.c1));
        if (bf2.K(M0, false) == null) {
            return null;
        }
        return ug8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(ug8Var.a.id));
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
            return nu9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return nu9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final wib e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        wib wibVar = this.i;
        if (wibVar != null || (storyItem = this.a) == null) {
            return wibVar;
        }
        TLRPC.Document document = storyItem.music;
        wib wibVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                wibVar2 = new wib();
                wibVar2.f = true;
                wibVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    wibVar2.k = new SpannableStringBuilder(wib.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    wibVar2.k = new SpannableStringBuilder(wib.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(wib.d()).append((CharSequence) " ").append((CharSequence) str2);
                    wibVar2.k = append;
                    int length = append.length();
                    wibVar2.k.append((CharSequence) " ・ ");
                    wibVar2.k.setSpan(new vib(), length, wibVar2.k.length(), 33);
                    wibVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = wibVar2;
        return wibVar2;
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
            vg8 vg8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                uf4.I(vg8Var.d2);
                File L = uf4.L(yhb.B(vg8Var.d2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = uf4.L(document);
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
                        File L3 = uf4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return uf4.L(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = uf4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                uf4.I(vg8Var.d2);
                File M = uf4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                uf4.I(vg8Var.d2);
                return uf4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final wib g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        wib wibVar = this.j;
        if (wibVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            wib wibVar2 = null;
            if (storyItem != null) {
                int i = this.k.d2;
                if (storyItem.fwd_from != null) {
                    wibVar2 = new wib();
                    wibVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = qi3.n(peer);
                        wibVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            wibVar2.k = new SpannableStringBuilder(fc7.t6()).append((CharSequence) " ").append((CharSequence) moc.r(pk7.u1(i).Z1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = pk7.u1(i).M0(Long.valueOf(-n));
                            wibVar2.k = new SpannableStringBuilder(bf2.V(M03) ? fc7.G() : fc7.q2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        wibVar2.k = new SpannableStringBuilder(fc7.t6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    wibVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        wibVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    wibVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = pk7.u1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        wibVar2 = new wib();
                        wibVar2.b = Long.valueOf(-M02.id);
                        wibVar2.e = true;
                        wibVar2.a = i;
                        wibVar2.f = true;
                        wibVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        wibVar2.k = new SpannableStringBuilder(bf2.V(M02) ? fc7.G() : fc7.q2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = wibVar2;
                return wibVar2;
            }
            xhb xhbVar = this.b;
            if (xhbVar != null) {
                hkb hkbVar = xhbVar.c;
                if (hkbVar != null) {
                    if (hkbVar.n) {
                        wibVar2 = new wib();
                        wibVar2.k = hkbVar.p;
                        String str = hkbVar.s;
                        wibVar2.l = str;
                        wibVar2.f = TextUtils.isEmpty(str);
                    } else if (hkbVar.u && (arrayList = hkbVar.v) != null && arrayList.size() > 0) {
                        fc7 fc7Var = (fc7) hkbVar.v.get(0);
                        long p = hkb.p(fc7Var);
                        if (p < 0 && (M0 = pk7.u1(fc7Var.K1).M0(Long.valueOf(-p))) != null) {
                            wibVar2 = new wib();
                            wibVar2.b = Long.valueOf(p);
                            wibVar2.e = true;
                            wibVar2.a = fc7Var.K1;
                            wibVar2.f = true;
                            Boolean C = hkb.C(fc7Var);
                            wibVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? fc7Var.k.fwd_from.channel_post : fc7Var.i1() : 0);
                            wibVar2.k = new SpannableStringBuilder(bf2.V(M0) ? fc7.G() : fc7.q2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = wibVar2;
                return wibVar2;
            }
        }
        return wibVar;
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
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            return xhbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return fc7.U4(document) || "video/mp4".equals(document.mime_type);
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
        vg8 vg8Var = this.k;
        gg8 gg8Var = vg8Var.l0;
        ug8 ug8Var = vg8Var.p1;
        xhb xhbVar = ug8Var.b;
        if (xhbVar != null) {
            CharSequence charSequence = xhbVar.c.C0;
            this.h = charSequence;
            CharSequence m = sy3.m(charSequence, gg8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User Z1 = pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1));
            if (vg8Var.c1 < 0 || pk7.u1(vg8Var.d2).p5(Z1)) {
                fc7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = ug8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, qgc.D0())) {
                String str = ug8Var.a.caption;
                this.h = str;
                CharSequence m2 = sy3.m(str, gg8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || ug8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fc7.M5(new SpannableStringBuilder(ug8Var.a.caption), ug8Var.a.entities, gg8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(sy3.m(valueOf, gg8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (vg8Var.c1 < 0 || pk7.u1(vg8Var.d2).p5(pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1)))) ? 1 : 0;
                if (i != 0) {
                    fc7.d(valueOf, true);
                }
                fc7.b(valueOf, ug8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = ug8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = sy3.m(str2, gg8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(fc7.M5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, gg8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(sy3.m(valueOf2, gg8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (vg8Var.c1 < 0 || pk7.u1(vg8Var.d2).p5(pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1)))) ? 1 : 0;
            if (i != 0) {
                fc7.d(valueOf2, true);
            }
            fc7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
