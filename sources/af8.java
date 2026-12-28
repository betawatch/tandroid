// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class af8 {
    public TL_stories.StoryItem a = null;
    public ceb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public bfb i;
    public bfb j;
    public final /* synthetic */ bf8 k;

    public af8(bf8 bf8Var) {
        this.k = bf8Var;
    }

    public final boolean a() {
        ceb cebVar = this.b;
        if (cebVar != null) {
            return cebVar.c.H0;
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
        tub O0 = gj7.w1(this.k.g2).O0(Long.valueOf(-storyItem.dialogId));
        return O0 == null || !O0.noforwards;
    }

    public final String b() {
        bf8 bf8Var = this.k;
        af8 af8Var = bf8Var.s1;
        if (af8Var.a == null) {
            return null;
        }
        long j = bf8Var.f1;
        int i = bf8Var.g2;
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(bf8Var.f1));
            if (n6f.p(b2) != null) {
                return af8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", n6f.p(b2)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", n6f.p(b2), Integer.valueOf(af8Var.a.id));
            }
            return null;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-bf8Var.f1));
        if (pe2.K(O0, false) == null) {
            return null;
        }
        return af8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", pe2.K(O0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", pe2.K(O0, false), Integer.valueOf(af8Var.a.id));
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
            return emb.k(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return emb.k(sb2, this.a.media.document.dc_id, "dc");
    }

    public final bfb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        bfb bfbVar = this.i;
        if (bfbVar != null || (storyItem = this.a) == null) {
            return bfbVar;
        }
        TLRPC.Document document = storyItem.music;
        bfb bfbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                bfbVar2 = new bfb();
                bfbVar2.f = true;
                bfbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    bfbVar2.k = new SpannableStringBuilder(bfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    bfbVar2.k = new SpannableStringBuilder(bfb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(bfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    bfbVar2.k = append;
                    int length = append.length();
                    bfbVar2.k.append((CharSequence) " ・ ");
                    bfbVar2.k.setSpan(new afb(), length, bfbVar2.k.length(), 33);
                    bfbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = bfbVar2;
        return bfbVar2;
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
            bf8 bf8Var = this.k;
            if (messageMedia != null && ojd.a(messageMedia) != null) {
                og4.I(bf8Var.g2);
                File L = og4.L(deb.B(bf8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = og4.L(document);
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
                        File L3 = og4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return og4.L(ojd.a(this.a.media));
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = og4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                og4.I(bf8Var.g2);
                File M = og4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                og4.I(bf8Var.g2);
                return og4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final bfb g() {
        ArrayList arrayList;
        tub O0;
        tub O02;
        bfb bfbVar = this.j;
        if (bfbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            bfb bfbVar2 = null;
            if (storyItem != null) {
                int i = this.k.g2;
                if (storyItem.fwd_from != null) {
                    bfbVar2 = new bfb();
                    bfbVar2.a = i;
                    yrc yrcVar = storyItem.fwd_from;
                    cic cicVar = yrcVar.from;
                    if (cicVar != null) {
                        long n = fj3.n(cicVar);
                        bfbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            bfbVar2.k = new SpannableStringBuilder(xa7.w6()).append((CharSequence) " ").append((CharSequence) n6f.r(gj7.w1(i).b2(Long.valueOf(n))));
                        } else {
                            tub O03 = gj7.w1(i).O0(Long.valueOf(-n));
                            bfbVar2.k = new SpannableStringBuilder(pe2.V(O03) ? xa7.G() : xa7.v2()).append((CharSequence) " ").append((CharSequence) (O03 != null ? O03.title : ""));
                        }
                    } else if (yrcVar.from_name != null) {
                        bfbVar2.k = new SpannableStringBuilder(xa7.w6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    bfbVar2.f = true;
                    yrc yrcVar2 = storyItem.fwd_from;
                    if ((yrcVar2.flags & 4) != 0) {
                        bfbVar2.c = Integer.valueOf(yrcVar2.story_id);
                    }
                    bfbVar2.c();
                } else if (storyItem.media_areas != null) {
                    abc abcVar = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof abc) {
                            abcVar = (abc) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (abcVar != null && (O02 = gj7.w1(i).O0(Long.valueOf(abcVar.channel_id))) != null) {
                        bfbVar2 = new bfb();
                        bfbVar2.b = Long.valueOf(-O02.id);
                        bfbVar2.e = true;
                        bfbVar2.a = i;
                        bfbVar2.f = true;
                        bfbVar2.d = Integer.valueOf(abcVar.msg_id);
                        bfbVar2.k = new SpannableStringBuilder(pe2.V(O02) ? xa7.G() : xa7.v2()).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = bfbVar2;
                return bfbVar2;
            }
            ceb cebVar = this.b;
            if (cebVar != null) {
                kgb kgbVar = cebVar.c;
                if (kgbVar != null) {
                    if (kgbVar.n) {
                        bfbVar2 = new bfb();
                        bfbVar2.k = kgbVar.p;
                        String str = kgbVar.s;
                        bfbVar2.l = str;
                        bfbVar2.f = TextUtils.isEmpty(str);
                    } else if (kgbVar.u && (arrayList = kgbVar.v) != null && arrayList.size() > 0) {
                        xa7 xa7Var = (xa7) kgbVar.v.get(0);
                        long p = kgb.p(xa7Var);
                        if (p < 0 && (O0 = gj7.w1(xa7Var.K1).O0(Long.valueOf(-p))) != null) {
                            bfbVar2 = new bfb();
                            bfbVar2.b = Long.valueOf(p);
                            bfbVar2.e = true;
                            bfbVar2.a = xa7Var.K1;
                            bfbVar2.f = true;
                            Boolean C = kgb.C(xa7Var);
                            bfbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? xa7Var.k.fwd_from.channel_post : xa7Var.j1() : 0);
                            bfbVar2.k = new SpannableStringBuilder(pe2.V(O0) ? xa7.G() : xa7.v2()).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = bfbVar2;
                return bfbVar2;
            }
        }
        return bfbVar;
    }

    public final boolean h() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document a;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null || (a = ojd.a(messageMedia)) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < a.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = a.attributes.get(i);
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
        ceb cebVar = this.b;
        if (cebVar != null) {
            return cebVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && ojd.a(messageMedia) != null) {
            TLRPC.Document a = ojd.a(this.a.media);
            return xa7.X4(a) || "video/mp4".equals(a.mime_type);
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
        bf8 bf8Var = this.k;
        me8 me8Var = bf8Var.o0;
        af8 af8Var = bf8Var.s1;
        ceb cebVar = af8Var.b;
        if (cebVar != null) {
            CharSequence charSequence = cebVar.c.C0;
            this.h = charSequence;
            CharSequence m = nz3.m(charSequence, me8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            qzc b2 = gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1));
            if (bf8Var.f1 < 0 || gj7.w1(bf8Var.g2).t5(b2)) {
                xa7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, yye.D0())) {
                String str = af8Var.a.caption;
                this.h = str;
                CharSequence m2 = nz3.m(str, me8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || af8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.P5(new SpannableStringBuilder(af8Var.a.caption), af8Var.a.entities, me8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(nz3.m(valueOf, me8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (bf8Var.f1 < 0 || gj7.w1(bf8Var.g2).t5(gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1)))) ? 1 : 0;
                if (i != 0) {
                    xa7.d(valueOf, true);
                }
                xa7.b(valueOf, af8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = af8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = nz3.m(str2, me8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(xa7.P5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, me8Var.e0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(nz3.m(valueOf2, me8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (bf8Var.f1 < 0 || gj7.w1(bf8Var.g2).t5(gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1)))) ? 1 : 0;
            if (i != 0) {
                xa7.d(valueOf2, true);
            }
            xa7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
