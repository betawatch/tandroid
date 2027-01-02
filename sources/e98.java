// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e98 {
    public i0d a = null;
    public n3b b = null;
    public i0d c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public k4b i;
    public k4b j;
    public final /* synthetic */ f98 k;

    public e98(f98 f98Var) {
        this.k = f98Var;
    }

    public final boolean a() {
        n3b n3bVar = this.b;
        if (n3bVar != null) {
            return n3bVar.c.H0;
        }
        i0d i0dVar = this.a;
        if (i0dVar == null) {
            return true;
        }
        if (i0dVar.noforwards) {
            return false;
        }
        if (!i0dVar.pinned) {
            return true;
        }
        jlb O0 = rd7.w1(this.k.g2).O0(Long.valueOf(-i0dVar.dialogId));
        return O0 == null || !O0.noforwards;
    }

    public final String b() {
        f98 f98Var = this.k;
        e98 e98Var = f98Var.s1;
        if (e98Var.a == null) {
            return null;
        }
        long j = f98Var.f1;
        int i = f98Var.g2;
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(f98Var.f1));
            if (hif.p(b2) != null) {
                return e98Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", hif.p(b2)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", hif.p(b2), Integer.valueOf(e98Var.a.id));
            }
            return null;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-f98Var.f1));
        if (lc2.K(false, O0) == null) {
            return null;
        }
        return e98Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", lc2.K(false, O0)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", lc2.K(false, O0), Integer.valueOf(e98Var.a.id));
    }

    public final String c() {
        i0d i0dVar = this.a;
        if (i0dVar != null) {
            return i0dVar.attachPath;
        }
        return null;
    }

    public final String d() {
        i0d i0dVar = this.a;
        if (i0dVar == null || kdi.a(i0dVar) == null) {
            if (this.b == null) {
                return "unknown";
            }
            return "uploading from " + this.b.e;
        }
        TLRPC.Photo photo = kdi.a(this.a).photo;
        i0d i0dVar2 = this.a;
        if (photo != null) {
            StringBuilder sb = new StringBuilder("photo#");
            sb.append(kdi.a(i0dVar2).photo.id);
            sb.append("at");
            return dja.k(sb, kdi.a(this.a).photo.dc_id, "dc");
        }
        if (kdi.a(i0dVar2).document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(kdi.a(this.a).document.id);
        sb2.append("at");
        return dja.k(sb2, kdi.a(this.a).document.dc_id, "dc");
    }

    public final k4b e() {
        i0d i0dVar;
        gsb gsbVar;
        k4b k4bVar = this.i;
        if (k4bVar != null || (i0dVar = this.a) == null) {
            return k4bVar;
        }
        dsb dsbVar = i0dVar.music;
        k4b k4bVar2 = null;
        if (dsbVar != null && (gsbVar = (gsb) pm.W(gsb.class, dsbVar.attributes)) != null) {
            String str = gsbVar.title;
            String str2 = gsbVar.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                k4bVar2 = new k4b();
                k4bVar2.f = true;
                k4bVar2.g = dsbVar;
                if (TextUtils.isEmpty(str)) {
                    k4bVar2.k = new SpannableStringBuilder(k4b.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    k4bVar2.k = new SpannableStringBuilder(k4b.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(k4b.d()).append((CharSequence) " ").append((CharSequence) str2);
                    k4bVar2.k = append;
                    int length = append.length();
                    k4bVar2.k.append((CharSequence) " ・ ");
                    k4bVar2.k.setSpan(new yk2((byte) 7), length, k4bVar2.k.length(), 33);
                    k4bVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = k4bVar2;
        return k4bVar2;
    }

    public final File f() {
        if (c() != null) {
            return new File(c());
        }
        i0d i0dVar = this.a;
        if (i0dVar != null) {
            fec a = kdi.a(i0dVar);
            int i = 0;
            f98 f98Var = this.k;
            if (a != null && qvd.b(kdi.a(this.a)) != null) {
                sc4.I(f98Var.g2);
                File L = sc4.L(o3b.B(f98Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                if (kdi.a(this.a).document != null) {
                    File L2 = sc4.L(kdi.a(this.a).document);
                    if (L2.exists()) {
                        return L2;
                    }
                }
                ArrayList<dsb> arrayList = kdi.a(this.a).alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    dsb dsbVar = arrayList.get(i);
                    i++;
                    dsb dsbVar2 = dsbVar;
                    if (dsbVar2 != null) {
                        File L3 = sc4.L(dsbVar2);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return sc4.L(qvd.b(kdi.a(this.a)));
            }
            if (kdi.a(this.a) != null && kdi.a(this.a).photo != null) {
                qnc y = sc4.y(kdi.a(this.a).photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                sc4.I(f98Var.g2);
                File M = sc4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                sc4.I(f98Var.g2);
                return sc4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final k4b g() {
        ArrayList arrayList;
        jlb O0;
        jlb O02;
        k4b k4bVar = this.j;
        if (k4bVar == null) {
            i0d i0dVar = this.a;
            k4b k4bVar2 = null;
            if (i0dVar != null) {
                int i = this.k.g2;
                if (i0dVar.fwd_from != null) {
                    k4bVar2 = new k4b();
                    k4bVar2.a = i;
                    h0d h0dVar = i0dVar.fwd_from;
                    ylc ylcVar = h0dVar.from;
                    if (ylcVar != null) {
                        long n = pth.n(ylcVar);
                        k4bVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            k4bVar2.k = new SpannableStringBuilder(n57.x6()).append((CharSequence) " ").append((CharSequence) hif.r(rd7.w1(i).b2(Long.valueOf(n))));
                        } else {
                            jlb O03 = rd7.w1(i).O0(Long.valueOf(-n));
                            k4bVar2.k = new SpannableStringBuilder(lc2.V(O03) ? n57.G() : n57.w2()).append((CharSequence) " ").append((CharSequence) (O03 != null ? O03.title : ""));
                        }
                    } else if (h0dVar.from_name != null) {
                        k4bVar2.k = new SpannableStringBuilder(n57.x6()).append((CharSequence) " ").append((CharSequence) i0dVar.fwd_from.from_name);
                    }
                    k4bVar2.f = true;
                    h0d h0dVar2 = i0dVar.fwd_from;
                    if ((h0dVar2.flags & 4) != 0) {
                        k4bVar2.c = Integer.valueOf(h0dVar2.story_id);
                    }
                    k4bVar2.c();
                } else if (i0dVar.media_areas != null) {
                    s8c s8cVar = null;
                    while (r2 < i0dVar.media_areas.size()) {
                        if (i0dVar.media_areas.get(r2) instanceof s8c) {
                            s8cVar = (s8c) i0dVar.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (s8cVar != null && (O02 = rd7.w1(i).O0(Long.valueOf(s8cVar.channel_id))) != null) {
                        k4bVar2 = new k4b();
                        k4bVar2.b = Long.valueOf(-O02.id);
                        k4bVar2.e = true;
                        k4bVar2.a = i;
                        k4bVar2.f = true;
                        k4bVar2.d = Integer.valueOf(s8cVar.msg_id);
                        k4bVar2.k = new SpannableStringBuilder(lc2.V(O02) ? n57.G() : n57.w2()).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = k4bVar2;
                return k4bVar2;
            }
            n3b n3bVar = this.b;
            if (n3bVar != null) {
                s5b s5bVar = n3bVar.c;
                if (s5bVar != null) {
                    if (s5bVar.n) {
                        k4bVar2 = new k4b();
                        k4bVar2.k = s5bVar.p;
                        String str = s5bVar.s;
                        k4bVar2.l = str;
                        k4bVar2.f = TextUtils.isEmpty(str);
                    } else if (s5bVar.u && (arrayList = s5bVar.v) != null && arrayList.size() > 0) {
                        n57 n57Var = (n57) s5bVar.v.get(0);
                        long p = s5b.p(n57Var);
                        if (p < 0 && (O0 = rd7.w1(n57Var.K1).O0(Long.valueOf(-p))) != null) {
                            k4bVar2 = new k4b();
                            k4bVar2.b = Long.valueOf(p);
                            k4bVar2.e = true;
                            k4bVar2.a = n57Var.K1;
                            k4bVar2.f = true;
                            Boolean C = s5b.C(n57Var);
                            k4bVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? n57Var.k.fwd_from.channel_post : n57Var.j1() : 0);
                            k4bVar2.k = new SpannableStringBuilder(lc2.V(O0) ? n57.G() : n57.w2()).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = k4bVar2;
                return k4bVar2;
            }
        }
        return k4bVar;
    }

    public final boolean h() {
        dsb b;
        if (!this.e) {
            return false;
        }
        i0d i0dVar = this.a;
        if (i0dVar == null || kdi.a(i0dVar) == null || (b = qvd.b(kdi.a(this.a))) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < b.attributes.size(); i++) {
            esb esbVar = b.attributes.get(i);
            if ((esbVar instanceof psb) && ((psb) esbVar).nosound) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(long j) {
        i0d i0dVar = this.a;
        return i0dVar != null && (kdi.a(i0dVar) instanceof hfc) && j == ((hfc) kdi.a(this.a)).call.id;
    }

    public final boolean j() {
        String str;
        n3b n3bVar = this.b;
        if (n3bVar != null) {
            return n3bVar.s;
        }
        i0d i0dVar = this.a;
        if (i0dVar != null && kdi.a(i0dVar) != null && qvd.b(kdi.a(this.a)) != null) {
            dsb b = qvd.b(kdi.a(this.a));
            return n57.Y4(b) || "video/mp4".equals(b.mime_type);
        }
        i0d i0dVar2 = this.a;
        if (i0dVar2 == null || kdi.a(i0dVar2) != null || (str = this.a.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(i0d i0dVar) {
        this.a = i0dVar;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = i0dVar instanceof m0d;
        this.e = j();
        i0d i0dVar2 = this.a;
        this.f = (i0dVar2 == null || kdi.a(i0dVar2) == null || !(kdi.a(this.a) instanceof hfc)) ? false : true;
    }

    public final void l() {
        int i;
        this.g = false;
        f98 f98Var = this.k;
        q88 q88Var = f98Var.o0;
        e98 e98Var = f98Var.s1;
        n3b n3bVar = e98Var.b;
        if (n3bVar != null) {
            CharSequence charSequence = n3bVar.c.C0;
            this.h = charSequence;
            CharSequence m = lw3.m(charSequence, q88Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            w8d b2 = rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1));
            if (f98Var.f1 < 0 || rd7.w1(f98Var.g2).r5(b2)) {
                n57.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        i0d i0dVar = e98Var.a;
        if (i0dVar != null) {
            if (!i0dVar.translated || i0dVar.translatedText == null || !TextUtils.equals(i0dVar.translatedLng, qaf.E0())) {
                String str = e98Var.a.caption;
                this.h = str;
                CharSequence m2 = lw3.m(str, q88Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || e98Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(n57.Q5(new SpannableStringBuilder(e98Var.a.caption), e98Var.a.entities, q88Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(lw3.m(valueOf, q88Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (f98Var.f1 < 0 || rd7.w1(f98Var.g2).r5(rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1)))) ? 1 : 0;
                if (i != 0) {
                    n57.d(valueOf, true);
                }
                n57.b(valueOf, e98Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            h1d h1dVar = e98Var.a.translatedText;
            String str2 = h1dVar.text;
            this.h = str2;
            CharSequence m3 = lw3.m(str2, q88Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || h1dVar.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(n57.Q5(new SpannableStringBuilder(h1dVar.text), h1dVar.entities, q88Var.e0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(lw3.m(valueOf2, q88Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (f98Var.f1 < 0 || rd7.w1(f98Var.g2).r5(rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1)))) ? 1 : 0;
            if (i != 0) {
                n57.d(valueOf2, true);
            }
            n57.b(valueOf2, h1dVar.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
