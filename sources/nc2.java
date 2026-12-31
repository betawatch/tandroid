// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nc2 {
    public boolean A;
    public int A1;
    public boolean B;
    public int[] B0;
    public boolean B1;
    public boolean C;
    public boolean C0;
    public boolean C1;
    public float C2;
    public float D;
    public boolean D0;
    public int D1;
    public float D2;
    public float E;
    public boolean E1;
    public int E2;
    public int F;
    public boolean F0;
    public boolean F1;
    public int F2;
    public boolean G;
    public boolean G0;
    public boolean G1;
    public boolean G2;
    public StaticLayout H;
    public boolean H0;
    public boolean H1;
    public StaticLayout H2;
    public StaticLayout I;
    public ArrayList I0;
    public boolean I1;
    public boolean I2;
    public float J;
    public ArrayList J0;
    public int J1;
    public int J2;
    public float K;
    public int K0;
    public int K1;
    public int K2;
    public float L;
    public boolean L0;
    public boolean L1;
    public int L2;
    public float M;
    public fp9 M0;
    public boolean M1;
    public float M2;
    public int N;
    public fp9 N0;
    public boolean N2;
    public int O;
    public float O0;
    public boolean O2;
    public int P;
    public ln P0;
    public boolean P2;
    public int Q;
    public float Q0;
    public boolean Q1;
    public boolean Q2;
    public boolean R;
    public float R0;
    public int R1;
    public boolean R2;
    public float S;
    public StaticLayout S0;
    public int S1;
    public boolean S2;
    public boolean T;
    public ln T0;
    public boolean T2;
    public StaticLayout U;
    public boolean U0;
    public boolean U2;
    public boolean V;
    public StaticLayout V0;
    public float V1;
    public int V2;
    public StaticLayout W;
    public StaticLayout W0;
    public float W1;
    public int W2;
    public float X;
    public int X0;
    public float X1;
    public boolean X2;
    public int Y;
    public int Y0;
    public float Y1;
    public int Y2;
    public int Z;
    public int Z0;
    public boolean Z1;
    public int Z2;
    public final hc2 a;
    public int a0;
    public boolean a1;
    public int a2;
    public boolean a3;
    public float b;
    public boolean b0;
    public boolean b1;
    public int b2;
    public boolean b3;
    public float c;
    public boolean c0;
    public boolean c1;
    public boolean c2;
    public boolean c3;
    public float d;
    public boolean d0;
    public boolean d1;
    public boolean d3;
    public float e;
    public float e0;
    public x77 e1;
    public int e2;
    public boolean e3;
    public float f;
    public String f0;
    public x77 f1;
    public StaticLayout f2;
    public HashSet f3;
    public float g;
    public boolean g0;
    public boolean g1;
    public StaticLayout g2;
    public HashSet g3;
    public boolean h;
    public float h0;
    public boolean h1;
    public boolean h2;
    public boolean h3;
    public boolean i;
    public float i0;
    public int i1;
    public boolean i2;
    public boolean i3;
    public boolean j;
    public float j0;
    public int j1;
    public boolean j2;
    public boolean j3;
    public boolean k;
    public float k0;
    public boolean k1;
    public boolean k2;
    public boolean k3;
    public String l;
    public float l0;
    public int l1;
    public StaticLayout l2;
    public boolean l3;
    public float m;
    public float m0;
    public int m1;
    public boolean m2;
    public StaticLayout m3;
    public StaticLayout n;
    public float n0;
    public boolean n1;
    public boolean n2;
    public StaticLayout n3;
    public StaticLayout o;
    public float o0;
    public boolean o1;
    public boolean o2;
    public ln o3;
    public boolean p;
    public float p0;
    public boolean p1;
    public float p2;
    public boolean q;
    public float q0;
    public boolean q1;
    public float q2;
    public float r;
    public float r0;
    public float r1;
    public float r2;
    public float s;
    public float s0;
    public float s1;
    public int s2;
    public float t;
    public boolean t0;
    public float t1;
    public int t2;
    public float u;
    public float u1;
    public boolean u2;
    public boolean v;
    public boolean v1;
    public int v2;
    public int w;
    public boolean w0;
    public int w1;
    public boolean w2;
    public int x;
    public boolean x0;
    public boolean x1;
    public int x2;
    public int y;
    public boolean y0;
    public boolean y1;
    public int y2;
    public boolean z;
    public boolean z0;
    public boolean z1;
    public boolean z2;
    public final int[] u0 = new int[4];
    public float v0 = 1.0f;
    public float A0 = 1.0f;
    public final Rect E0 = new Rect();
    public float N1 = 1.0f;
    public final ArrayList O1 = new ArrayList();
    public final ArrayList P1 = new ArrayList();
    public float T1 = 0.0f;
    public float U1 = 1.0f;
    public int d2 = -1;
    public final StaticLayout[] A2 = new StaticLayout[2];
    public final StaticLayout[] B2 = new StaticLayout[2];

    public nc2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a2, code lost:
    
        if (android.text.TextUtils.equals(((fq9) r1).c0.url, ((fq9) r3).c0.url) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x03e3, code lost:
    
        if (r3.equals(r5) != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x03cf, code lost:
    
        if (r6 == (r11 == null ? 0 : r11.c)) goto L224;
     */
    /* JADX WARN: Removed duplicated region for block: B:257:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z;
        boolean z2;
        float f;
        int i;
        int i2;
        int i3;
        jc2 jc2Var;
        HashSet hashSet;
        HashSet hashSet2;
        int size;
        boolean z3;
        z77 z77Var;
        int i4;
        z77 z77Var2;
        StaticLayout staticLayout;
        boolean z4;
        jk1 jk1Var;
        fp9 fp9Var;
        nn nnVar;
        hc2 hc2Var = this.a;
        q99 q99Var = hc2Var.R;
        ArrayList arrayList = hc2Var.O5;
        if (!this.w0) {
            return false;
        }
        this.y1 = false;
        this.G0 = false;
        boolean z5 = this.F0;
        boolean z6 = hc2Var.g7;
        byte b = 1;
        if (z5 != z6) {
            this.G0 = true;
            z = true;
        } else {
            z = false;
        }
        this.H0 = false;
        z77 z77Var3 = hc2Var.W5;
        ArrayList arrayList2 = z77Var3.C2;
        ArrayList arrayList3 = this.J0;
        if (arrayList2 != arrayList3) {
            boolean z7 = z77Var3.w2 == this.K0 || z5 == z6;
            if (arrayList2 != null && arrayList3 != null && arrayList2.size() == this.J0.size()) {
                for (int i5 = 0; i5 < this.J0.size(); i5++) {
                    String charSequence = ((w77) hc2Var.W5.C2.get(i5)).e == null ? null : ((w77) hc2Var.W5.C2.get(i5)).e.getText().toString();
                    String charSequence2 = ((w77) this.J0.get(i5)).e == null ? null : ((w77) this.J0.get(i5)).e.getText().toString();
                    if (charSequence == null) {
                        if (charSequence2 != null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                            ln lnVar = hc2Var.mb;
                            if (lnVar != null) {
                                StaticLayout staticLayout2 = ((w77) hc2Var.W5.C2.get(i5)).e;
                                StaticLayout staticLayout3 = ((w77) this.J0.get(i5)).e;
                                HashMap hashMap = lnVar.b;
                                if (staticLayout3 != null && (nnVar = (nn) hashMap.remove(staticLayout3)) != null) {
                                    ArrayList arrayList4 = nnVar.b;
                                    nnVar.a = staticLayout2;
                                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                        ((kn) arrayList4.get(i6)).c = staticLayout2;
                                    }
                                    hashMap.put(staticLayout2, nnVar);
                                }
                            }
                        }
                    } else {
                        if (charSequence2 == null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                        }
                    }
                }
                if (z7) {
                    z77 z77Var4 = hc2Var.W5;
                    if (z77Var4 == null || (z77Var4.l2() < 0 && hc2Var.e9 == null)) {
                        this.H0 = true;
                        ArrayList arrayList5 = this.J0;
                        this.I0 = arrayList5;
                        this.O0 = this.r2;
                        this.P0 = pn.update(0, (View) hc2Var, this.P0, (ArrayList<w77>) arrayList5, true);
                        hc2Var.mb = pn.update(0, hc2Var, hc2Var.mb, (ArrayList<w77>) hc2Var.W5.C2);
                    } else {
                        hc2Var.mb = pn.update(0, hc2Var, hc2Var.mb, (ArrayList<w77>) hc2Var.W5.C2);
                    }
                    z = true;
                } else {
                    hc2Var.mb = pn.update(0, hc2Var, hc2Var.mb, (ArrayList<w77>) hc2Var.W5.C2);
                }
            }
            z7 = false;
            if (z7) {
            }
        }
        fp9 fp9Var2 = hc2Var.W5.z2;
        if (fp9Var2 != null && (fp9Var2.s || fp9Var2.u)) {
            this.y1 = true;
            z = true;
        }
        this.L0 = false;
        if (fp9Var2 != this.N0) {
            gm7 gm7Var = hc2Var.yd;
            boolean z8 = gm7Var != null && gm7Var.h;
            fp9 fp9Var3 = this.M0;
            if (fp9Var3 != null) {
                fp9Var3.f(hc2Var);
                this.M0 = null;
            }
            z77 z77Var5 = hc2Var.W5;
            if (z8) {
                fp9 fp9Var4 = z77Var5.z2;
                if (fp9Var4 != null && (fp9Var = this.N0) != null) {
                    fp9Var4.I(fp9Var);
                }
            } else {
                fp9 fp9Var5 = z77Var5.z2;
                if (fp9Var5 != null) {
                    fp9 fp9Var6 = this.N0;
                    ArrayList arrayList6 = fp9Var5.g;
                    if (fp9Var6 != null) {
                        ArrayList arrayList7 = fp9Var6.g;
                        if (arrayList6.size() == 1 && arrayList7.size() == 1) {
                            bo9 bo9Var = (bo9) arrayList6.get(0);
                            bo9 bo9Var2 = (bo9) arrayList7.get(0);
                            if (bo9Var instanceof fq9) {
                                if (bo9Var2 instanceof fq9) {
                                }
                            }
                        }
                    }
                }
                this.L0 = true;
                fp9 fp9Var7 = this.N0;
                this.M0 = fp9Var7;
                if (fp9Var7 != null) {
                    fp9Var7.b(hc2Var);
                }
            }
        }
        this.R2 = false;
        if (hc2Var.R9 != this.P2) {
            this.R2 = true;
            z = true;
        }
        this.S2 = false;
        if (hc2Var.S9 != this.Q2) {
            this.S2 = true;
            z = true;
        }
        StaticLayout staticLayout4 = hc2Var.Z7;
        if (staticLayout4 != this.H2) {
            CharSequence text = staticLayout4 != null ? staticLayout4.getText() : null;
            StaticLayout staticLayout5 = this.H2;
            if (!TextUtils.equals(text, staticLayout5 != null ? staticLayout5.getText() : null)) {
                this.R0 = this.Q0;
                StaticLayout staticLayout6 = this.H2;
                this.S0 = staticLayout6;
                this.M2 = this.L2;
                this.T0 = pn.update(0, (View) hc2Var, false, this.T0, true, staticLayout6);
                z = true;
            }
        }
        boolean z9 = hc2Var.Wb;
        if (z9 && !this.a1 && hc2Var.ha != null) {
            String M0 = rf6.M0(2131751133, "EditedMessage");
            CharSequence text2 = hc2Var.ha.getText();
            int indexOf = text2.toString().indexOf(M0);
            if (indexOf >= 0) {
                if (indexOf == 0) {
                    TextPaint textPaint = ave.N2;
                    int M = pm.M(100.0f) + hc2Var.ja;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    this.V0 = new StaticLayout(M0, textPaint, M, alignment, 1.0f, 0.0f, false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) M0);
                    spannableStringBuilder.append(text2.subSequence(M0.length(), text2.length()));
                    spannableStringBuilder.setSpan(new ny2(b), 0, M0.length(), 0);
                    this.W0 = new StaticLayout(spannableStringBuilder, ave.N2, pm.M(100.0f) + hc2Var.ja, alignment, 1.0f, 0.0f, false);
                    this.Z0 = hc2Var.ia - this.Y0;
                } else {
                    this.Z0 = 0;
                    this.V0 = null;
                    this.W0 = this.l2;
                }
                this.U0 = true;
                this.X0 = this.Y0;
                this.j1 = this.i1;
                this.k1 = true;
                z = true;
            }
            hc2Var.S2 = null;
        } else if (!z9 && this.a1 && hc2Var.ha != null) {
            this.W0 = this.l2;
            int i7 = hc2Var.ia;
            int i8 = this.Y0;
            this.Z0 = i7 - i8;
            this.U0 = true;
            this.X0 = i8;
            this.j1 = this.i1;
            this.k1 = true;
            z = true;
        }
        this.o1 = false;
        if (hc2Var.O6 != this.n1) {
            this.o1 = true;
            z = true;
        }
        this.v1 = false;
        if (hc2Var.A1 != this.v) {
            this.v1 = true;
            float f2 = this.d;
            this.r1 = f2;
            float f3 = this.e;
            this.s1 = f3;
            this.t1 = (f2 / 2.0f) + this.b;
            this.u1 = (f3 / 2.0f) + this.c;
            z = true;
        }
        this.x1 = false;
        int i9 = hc2Var.j0;
        int i10 = this.w;
        if (i9 != i10) {
            this.y1 = true;
            this.w1 = i10;
            this.x1 = true;
            z = true;
        }
        this.B1 = false;
        int i11 = hc2Var.c0;
        int i12 = this.x;
        if (i11 != i12) {
            this.A1 = i12;
            this.B1 = true;
            z = true;
        }
        this.z1 = false;
        if ((hc2Var.W != null) != this.z) {
            this.z1 = true;
            z = true;
        }
        this.E1 = false;
        int i13 = hc2Var.h0;
        int i14 = this.y;
        if (i13 != i14) {
            this.D1 = i14;
            this.E1 = true;
            z = true;
        }
        this.C1 = false;
        if ((hc2Var.e0 != null) != this.A) {
            this.C1 = true;
            z = true;
        }
        this.O2 = false;
        if ((hc2Var.W5.D == 27 && (jk1Var = hc2Var.s) != null && jk1Var.d()) != this.N2) {
            this.O2 = true;
            z = true;
        }
        this.G1 = false;
        if (hc2Var.y1 != this.F1) {
            this.G1 = true;
            z = true;
        }
        this.I1 = false;
        if (hc2Var.z1 != this.H1) {
            this.I1 = true;
            z = true;
        }
        this.L1 = false;
        if (hc2Var.U1) {
            int i15 = hc2Var.Z1;
            int i16 = this.J1;
            if (i15 != i16) {
                this.L1 = true;
                this.K1 = i16;
                z = true;
            }
        }
        this.q1 = false;
        if (hc2Var.O4 != this.p1) {
            this.q1 = true;
            z = true;
        }
        z77 z77Var6 = hc2Var.W5;
        boolean z10 = z77Var6 != null ? z77Var6.N2 : false;
        x77 x77Var = hc2Var.s3;
        x77 x77Var2 = this.f1;
        if (x77Var != x77Var2) {
            String charSequence3 = x77Var2 == null ? null : x77Var2.a.toString();
            x77 x77Var3 = hc2Var.s3;
            String charSequence4 = x77Var3 == null ? null : x77Var3.a.toString();
            xb2 xb2Var = hc2Var.Z2;
            if (xb2Var == null || !xb2Var.g()) {
                if (this.F0 != hc2Var.g7 || this.g1 != z10) {
                    x77 x77Var4 = hc2Var.s3;
                    int i17 = x77Var4 == null ? 0 : x77Var4.c;
                    x77 x77Var5 = this.f1;
                }
                if ((charSequence4 == null) == (charSequence3 == null)) {
                    if (charSequence3 != null) {
                    }
                }
                this.b1 = true;
                this.e1 = this.f1;
                this.c1 = charSequence3 != null && charSequence4 != null && (z4 = hc2Var.je) != this.d1 && this.F0 == hc2Var.g7 && this.g1 == z10 && (!z4 ? !charSequence4.startsWith(charSequence3) : !charSequence3.startsWith(charSequence4));
                x77 x77Var6 = this.e1;
                this.P0 = pn.update(0, hc2Var, (ln) null, (ArrayList<w77>) (x77Var6 == null ? null : x77Var6.f));
                ln lnVar2 = hc2Var.mb;
                x77 x77Var7 = hc2Var.s3;
                hc2Var.mb = pn.update(0, hc2Var, lnVar2, (ArrayList<w77>) (x77Var7 == null ? null : x77Var7.f));
                if (this.F0 != hc2Var.g7 || this.g1 != z10) {
                    this.t0 = true;
                    this.r0 = this.f;
                    this.s0 = this.g;
                }
                z = true;
            }
            hc2Var.n4();
            xb2 xb2Var2 = hc2Var.Z2;
            if ((xb2Var2 == null || !xb2Var2.g()) && this.f1 != null) {
                float f4 = this.f;
                if (f4 != hc2Var.y3 || this.g != hc2Var.z3) {
                    this.t0 = true;
                    this.r0 = f4;
                    this.s0 = this.g;
                    z = true;
                }
            }
        } else if (x77Var != null && x77Var2 != null) {
            hc2Var.n4();
            float f5 = this.f;
            if (f5 != hc2Var.y3 || this.g != hc2Var.z3) {
                this.t0 = true;
                this.r0 = f5;
                this.s0 = this.g;
                z = true;
            }
        }
        ArrayList arrayList8 = this.O1;
        if (!arrayList8.isEmpty() || !arrayList.isEmpty()) {
            if (arrayList8.size() != arrayList.size()) {
                this.G2 = true;
            }
            if (!this.G2) {
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    kq0 kq0Var = (kq0) arrayList.get(i18);
                    kq0 kq0Var2 = (kq0) arrayList8.get(i18);
                    if (!kq0Var.b && !kq0Var2.b && (Math.abs(kq0Var.c - kq0Var2.c) > 0.01f || Math.abs(kq0Var.e - kq0Var2.e) > 0.01f || !TextUtils.equals(kq0Var.h.i(), kq0Var2.h.i()))) {
                        this.G2 = true;
                        break;
                    }
                }
            }
            if (this.G2) {
                this.P1.addAll(arrayList8);
            }
        }
        int i19 = this.S1;
        if (i19 != hc2Var.Q5) {
            this.R1 = i19;
            this.Q1 = true;
        }
        byte b2 = hc2Var.P1;
        if (b2 == 5 || b2 == 3 || b2 == 1) {
            float f6 = hc2Var.Q3;
            float f7 = this.V1;
            if (f6 != f7 || hc2Var.R3 != this.W1) {
                this.X1 = f7;
                this.Y1 = this.W1;
                this.Z1 = true;
                z = true;
            }
        }
        int i20 = hc2Var.a2;
        int i21 = this.a2;
        if (i20 != i21) {
            this.b2 = i21;
            this.c2 = true;
            z = true;
        }
        if (this.B != hc2Var.w6) {
            this.C = true;
            hc2Var.S2 = null;
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if ((this.H != null || hc2Var.Sa != null) && this.F != hc2Var.getRepliesCount()) {
            this.I = this.H;
            this.G = true;
            hc2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (this.f2 != null && this.e2 != hc2Var.getMessageObject().k.views) {
            this.g2 = this.f2;
            hc2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (hc2Var.v7 != null && this.N != hc2Var.getRepliesCount()) {
            StaticLayout staticLayout7 = this.U;
            if (staticLayout7 == null || TextUtils.equals(staticLayout7.getText(), hc2Var.v7.getText())) {
                this.W = null;
            } else {
                this.W = this.U;
            }
            this.Y = this.O;
            this.X = this.S;
            this.Z = this.P;
            this.a0 = this.Q;
            this.b0 = this.R;
            this.c0 = this.T;
            this.V = true;
            z = true;
        }
        if (!TextUtils.equals(this.f0, hc2Var.F5)) {
            this.d0 = true;
            this.e0 = hc2Var.O9;
            z = true;
        }
        if (this.h1 == hc2Var.oa) {
            this.M1 = true;
            this.g2 = null;
        } else {
            if (this.h2 == hc2Var.c4()) {
                if (z2 || (Math.abs(hc2Var.ka - this.i1) > 1 && this.F0 == hc2Var.g7)) {
                    this.k1 = true;
                    this.X0 = this.Y0;
                    this.j1 = this.i1;
                    this.L = this.M;
                    this.J = this.K;
                    this.E = this.D;
                }
                if (this.j2 != hc2Var.b4()) {
                    this.k2 = true;
                }
                if (this.k != hc2Var.n3) {
                    this.j = true;
                }
                if (this.m2 != hc2Var.mc) {
                    this.n2 = true;
                    z = true;
                }
                f = this.p2;
                if (f != hc2Var.x0) {
                    this.o2 = true;
                    this.q2 = f;
                    z = true;
                }
                i = this.s2;
                if (i != hc2Var.t0) {
                    this.u2 = true;
                    this.t2 = i;
                    z = true;
                }
                i2 = this.Y2;
                if (i2 != hc2Var.T1) {
                    this.X2 = true;
                    this.Z2 = i2;
                    z = true;
                }
                i3 = this.V2;
                jc2Var = hc2Var.v0;
                if (i3 != (jc2Var == null ? jc2Var.r : 0)) {
                    this.a3 = true;
                    this.W2 = i3;
                    z = true;
                }
                if (this.b3 != (hc2Var.getPrimaryMessageObject() == null && hc2Var.getPrimaryMessageObject().l3)) {
                    this.c3 = true;
                    z = true;
                }
                if (this.T2 != hc2Var.r2()) {
                    this.U2 = true;
                    z = true;
                }
                if (this.d3 != hc2Var.A8) {
                    this.e3 = true;
                    z = true;
                }
                hashSet = this.f3;
                z77 z77Var7 = hc2Var.W5;
                hashSet2 = z77Var7 != null ? z77Var7.K0 : null;
                if (hashSet != null) {
                    if (hashSet2 != null) {
                        size = 0;
                    }
                    z3 = this.i3;
                    z77Var = hc2Var.W5;
                    if (z3 != (z77Var == null && z77Var.L0)) {
                        this.k3 = true;
                        this.j3 = z3;
                        z = true;
                    }
                    if (z77Var != null || this.z2 == z77Var.D5()) {
                        i4 = this.K2;
                        if (i4 != hc2Var.Gb) {
                            this.I2 = true;
                            this.J2 = i4;
                        }
                        hc2Var.u4();
                        if (q99Var.a()) {
                            z = true;
                        }
                        if (hc2Var.W5.u4()) {
                            float M2 = hc2Var.m7 - pm.M(28 - (hc2Var.M ? 2 : 0));
                            if (!q99Var.p) {
                                M2 -= q99Var.n;
                            }
                            float f8 = this.r;
                            if (M2 != f8) {
                                this.q = true;
                                this.s = f8;
                                z = true;
                            }
                        }
                        if (hc2Var.Y7 != null) {
                            float f9 = hc2Var.c8;
                            float f10 = this.t;
                            if (f9 != f10 && f10 != 0.0f) {
                                this.u = f10;
                                z = true;
                            }
                        }
                        z77Var2 = hc2Var.W5;
                        if ((z77Var2 == null && z77Var2.M2) != this.l3 || hc2Var.r2 == null || (staticLayout = this.m3) == null) {
                            return z;
                        }
                        this.n3 = staticLayout;
                        this.o3 = pn.update(0, (View) hc2Var, false, this.o3, staticLayout);
                        return true;
                    }
                    this.w2 = true;
                    StaticLayout[] staticLayoutArr = this.A2;
                    StaticLayout staticLayout8 = staticLayoutArr[0];
                    StaticLayout[] staticLayoutArr2 = this.B2;
                    staticLayoutArr2[0] = staticLayout8;
                    staticLayoutArr2[1] = staticLayoutArr[1];
                    this.C2 = this.D2;
                    this.x2 = this.y2;
                    this.E2 = this.F2;
                    z = true;
                    hc2Var.u4();
                    if (q99Var.a()) {
                    }
                    if (hc2Var.W5.u4()) {
                    }
                    if (hc2Var.Y7 != null) {
                    }
                    z77Var2 = hc2Var.W5;
                    if ((z77Var2 == null && z77Var2.M2) != this.l3) {
                    }
                    return z;
                }
                size = hashSet.size();
                if (size == (hashSet2 != null ? 0 : hashSet2.size()) || hashSet == null || !hashSet.equals(hashSet2)) {
                    this.h3 = true;
                    this.g3 = this.f3;
                    z = true;
                }
                z3 = this.i3;
                z77Var = hc2Var.W5;
                if (z3 != (z77Var == null && z77Var.L0)) {
                }
                if (z77Var != null) {
                }
                i4 = this.K2;
                if (i4 != hc2Var.Gb) {
                }
                hc2Var.u4();
                if (q99Var.a()) {
                }
                if (hc2Var.W5.u4()) {
                }
                if (hc2Var.Y7 != null) {
                }
                z77Var2 = hc2Var.W5;
                if ((z77Var2 == null && z77Var2.M2) != this.l3) {
                }
                return z;
            }
            this.U0 = false;
            this.i2 = true;
            this.j1 = this.i1;
            this.W0 = this.l2;
            this.X0 = this.Y0;
        }
        z = true;
        if (this.j2 != hc2Var.b4()) {
        }
        if (this.k != hc2Var.n3) {
        }
        if (this.m2 != hc2Var.mc) {
        }
        f = this.p2;
        if (f != hc2Var.x0) {
        }
        i = this.s2;
        if (i != hc2Var.t0) {
        }
        i2 = this.Y2;
        if (i2 != hc2Var.T1) {
        }
        i3 = this.V2;
        jc2Var = hc2Var.v0;
        if (i3 != (jc2Var == null ? jc2Var.r : 0)) {
        }
        if (this.b3 != (hc2Var.getPrimaryMessageObject() == null && hc2Var.getPrimaryMessageObject().l3)) {
        }
        if (this.T2 != hc2Var.r2()) {
        }
        if (this.d3 != hc2Var.A8) {
        }
        hashSet = this.f3;
        z77 z77Var72 = hc2Var.W5;
        if (z77Var72 != null) {
        }
        if (hashSet != null) {
        }
        if (size == (hashSet2 != null ? 0 : hashSet2.size())) {
        }
        this.h3 = true;
        this.g3 = this.f3;
        z = true;
        z3 = this.i3;
        z77Var = hc2Var.W5;
        if (z3 != (z77Var == null && z77Var.L0)) {
        }
        if (z77Var != null) {
        }
        i4 = this.K2;
        if (i4 != hc2Var.Gb) {
        }
        hc2Var.u4();
        if (q99Var.a()) {
        }
        if (hc2Var.W5.u4()) {
        }
        if (hc2Var.Y7 != null) {
        }
        z77Var2 = hc2Var.W5;
        if ((z77Var2 == null && z77Var2.M2) != this.l3) {
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() {
        boolean z;
        int i;
        boolean z2;
        z77 z77Var;
        hc2 hc2Var = this.a;
        boolean c4 = hc2Var.W5.c4();
        z77 z77Var2 = hc2Var.W5;
        boolean z3 = true;
        if (!c4) {
            if (!z77Var2.B4() && !hc2Var.W5.m3()) {
                z3 = false;
            }
            return (z3 ? 4 : 0) | (hc2Var.W5.A4() ? 8 : 0);
        }
        if (!z77Var2.B4() && !hc2Var.W5.m3()) {
            if (hc2Var.W5.A4()) {
                z2 = true;
                i = 0;
                z = false;
                z3 = false;
            } else if (hc2Var.W5.D4()) {
                z77 z77Var3 = hc2Var.W5;
                i = (z77Var3.r1 || z77Var3.T4()) ? 0 : 1;
                z = false;
                z2 = false;
            } else {
                i = 0;
                z = false;
                z3 = false;
            }
            z77Var = hc2Var.W5;
            if (!z77Var.w1 || z77.o4(z77Var.k)) {
                i = 0;
                z = false;
                z3 = false;
            }
            return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
        }
        z = true;
        i = 0;
        z3 = false;
        z2 = z3;
        z77Var = hc2Var.W5;
        if (!z77Var.w1) {
        }
        i = 0;
        z = false;
        z3 = false;
        return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
    }

    public final void c() {
        jk1 jk1Var;
        this.w0 = true;
        hc2 hc2Var = this.a;
        ArrayList arrayList = hc2Var.O5;
        vb2 vb2Var = hc2Var.X0;
        this.b = vb2Var.O0;
        this.c = vb2Var.P0;
        this.d = vb2Var.Q0;
        this.e = vb2Var.R0;
        System.arraycopy(vb2Var.a1, 0, this.u0, 0, 4);
        c77 c77Var = hc2Var.T6;
        if (c77Var != null) {
            this.E0.set(c77Var.getBounds());
        }
        this.F0 = hc2Var.g7;
        z77 z77Var = hc2Var.W5;
        this.J0 = z77Var != null ? z77Var.C2 : null;
        this.K0 = z77Var != null ? z77Var.w2 : 0;
        this.a1 = hc2Var.Wb;
        this.N0 = z77Var != null ? z77Var.z2 : null;
        this.f = hc2Var.y3;
        this.g = hc2Var.z3;
        this.f1 = hc2Var.s3;
        this.d1 = hc2Var.je;
        this.g1 = z77Var != null ? z77Var.N2 : false;
        ArrayList arrayList2 = this.O1;
        arrayList2.clear();
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        this.v = hc2Var.A1;
        this.w = hc2Var.j0;
        this.x = hc2Var.c0;
        this.y = hc2Var.h0;
        this.z = hc2Var.W != null;
        this.A = hc2Var.e0 != null;
        this.J1 = hc2Var.Z1;
        this.F1 = hc2Var.y1;
        this.H1 = hc2Var.z1;
        z77 z77Var2 = hc2Var.W5;
        this.N2 = z77Var2 != null && z77Var2.D == 27 && (jk1Var = hc2Var.s) != null && jk1Var.d();
        if (hc2Var.v7 != null) {
            this.N = hc2Var.getRepliesCount();
            this.O = hc2Var.D7;
            this.U = hc2Var.v7;
            this.P = hc2Var.y7;
            this.Q = hc2Var.z7;
            this.R = hc2Var.A7;
            this.S = hc2Var.C7;
            this.T = hc2Var.x7;
        }
        this.F = hc2Var.getRepliesCount();
        this.e2 = hc2Var.getMessageObject().k.views;
        this.H = hc2Var.Sa;
        this.f2 = hc2Var.Pa;
        this.B = hc2Var.w6;
        this.f0 = hc2Var.F5;
        this.n1 = hc2Var.O6;
        this.p1 = hc2Var.O4;
        this.V1 = hc2Var.Q3;
        this.W1 = hc2Var.R3;
        this.a2 = hc2Var.a2;
        this.h1 = !hc2Var.oa;
        this.i1 = hc2Var.ka;
        this.l2 = hc2Var.ha;
        this.Y0 = hc2Var.ia;
        this.h2 = hc2Var.c4();
        this.v2 = hc2Var.getTopMediaOffset();
        this.j2 = hc2Var.b4();
        this.k = hc2Var.n3;
        this.m2 = hc2Var.mc;
        this.p2 = hc2Var.x0;
        this.s2 = hc2Var.t0;
        this.S1 = hc2Var.Q5;
        StaticLayout[] staticLayoutArr = hc2Var.Y9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.A2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        z77 z77Var3 = hc2Var.W5;
        this.z2 = z77Var3 != null && z77Var3.D5();
        this.D2 = hc2Var.ba;
        int i = hc2Var.Gb;
        this.y2 = i;
        this.K2 = i;
        this.F2 = hc2Var.Z9;
        this.l1 = hc2Var.getCurrentBackgroundLeft();
        c77 c77Var2 = hc2Var.T6;
        if (c77Var2 != null) {
            this.m1 = c77Var2.getBounds().right;
        }
        z77 z77Var4 = hc2Var.W5;
        this.r2 = z77Var4 != null ? z77Var4.y2 : 0.0f;
        this.Q0 = hc2Var.i8;
        this.H2 = hc2Var.Z7;
        this.L2 = hc2Var.j8;
        hc2Var.R.q();
        if (hc2Var.Y7 != null) {
            this.t = hc2Var.d8;
        } else {
            this.t = 0.0f;
        }
        this.P2 = hc2Var.R9;
        this.Q2 = hc2Var.S9;
        jc2 jc2Var = hc2Var.v0;
        this.V2 = jc2Var != null ? jc2Var.r : 0;
        this.b3 = hc2Var.getPrimaryMessageObject() != null && hc2Var.getPrimaryMessageObject().l3;
        this.T2 = hc2Var.r2();
        this.Y2 = hc2Var.T1;
        this.d3 = hc2Var.A8;
        this.f3 = hc2Var.getPrimaryMessageObject() != null ? hc2Var.getPrimaryMessageObject().K0 : null;
        z77 z77Var5 = hc2Var.W5;
        this.i3 = z77Var5 != null && z77Var5.L0;
        this.l3 = z77Var5 != null && z77Var5.M2;
        this.m3 = hc2Var.r2;
    }

    public final void d() {
        hc2 hc2Var = this.a;
        StaticLayout[] staticLayoutArr = hc2Var.Y9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.A2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        this.z2 = hc2Var.W5.D5();
        this.D2 = hc2Var.ba;
        int i = hc2Var.Gb;
        this.y2 = i;
        this.K2 = i;
        this.F2 = hc2Var.Z9;
    }

    public final void e() {
        hc2 hc2Var = this.a;
        vb2 vb2Var = hc2Var.X0;
        this.h = false;
        this.C = false;
        this.x0 = false;
        this.h0 = 0.0f;
        this.i0 = 0.0f;
        this.j0 = 0.0f;
        this.k0 = 0.0f;
        this.l0 = 0.0f;
        this.m0 = 0.0f;
        if (this.g0) {
            float f = this.p0;
            if (f != 0.0f) {
                float f2 = this.q0;
                if (f2 != 0.0f) {
                    vb2Var.g0(this.n0, this.o0, f, f2);
                }
            }
        }
        if (this.C0) {
            vb2Var.q0(this.B0);
        }
        this.n0 = 0.0f;
        this.o0 = 0.0f;
        this.p0 = 0.0f;
        this.q0 = 0.0f;
        this.g0 = false;
        this.A0 = 1.0f;
        this.v0 = 1.0f;
        this.C0 = false;
        this.N1 = 1.0f;
        this.T1 = 0.0f;
        this.U1 = 1.0f;
        this.H0 = false;
        this.L0 = false;
        this.G0 = false;
        this.R2 = false;
        this.S2 = false;
        this.I0 = null;
        fp9 fp9Var = this.M0;
        if (fp9Var != null) {
            fp9Var.f(hc2Var);
        }
        this.M0 = null;
        this.V0 = null;
        this.W0 = null;
        this.U0 = false;
        this.b1 = false;
        this.c1 = false;
        this.D0 = false;
        this.e1 = null;
        pn.release(hc2Var, this.P0);
        this.P0 = null;
        this.t0 = false;
        this.M1 = false;
        this.P1.clear();
        this.Z1 = false;
        this.G2 = false;
        this.Q1 = false;
        this.c2 = false;
        this.S0 = null;
        this.G = false;
        this.I = null;
        this.V = false;
        this.W = null;
        this.g2 = null;
        this.i2 = false;
        this.k2 = false;
        this.k1 = false;
        this.o1 = false;
        this.d0 = false;
        this.v1 = false;
        this.x1 = false;
        this.B1 = false;
        this.z1 = false;
        this.C1 = false;
        this.E1 = false;
        this.y1 = false;
        this.G1 = false;
        this.I1 = false;
        this.O2 = false;
        this.M1 = false;
        this.j = false;
        this.n2 = false;
        this.o2 = false;
        this.u2 = false;
        this.a3 = false;
        this.c3 = false;
        this.h3 = false;
        this.k3 = false;
        this.U2 = false;
        this.e3 = false;
        this.w2 = false;
        this.I2 = false;
        StaticLayout[] staticLayoutArr = this.B2;
        staticLayoutArr[0] = null;
        staticLayoutArr[1] = null;
        this.q = false;
        q99 q99Var = hc2Var.R;
        ArrayList arrayList = q99Var.s;
        ArrayList arrayList2 = q99Var.t;
        for (int i = 0; i < arrayList2.size(); i++) {
            ((n99) arrayList2.get(i)).b();
        }
        arrayList2.clear();
        q99Var.i = false;
        q99Var.j = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((n99) arrayList.get(i2)).b = (byte) 0;
        }
        this.n3 = null;
        pn.release(hc2Var, this.o3);
    }

    public final void f() {
        float max = Math.max(0.0f, Math.min(1.0f, this.N1));
        this.T1 = (float) Math.pow(1.0f - max, 0.5d);
        this.U1 = (float) Math.pow(max, 0.5d);
    }
}
