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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class if2 {
    public boolean A;
    public boolean A1;
    public float A2;
    public boolean B;
    public int[] B0;
    public int B1;
    public float B2;
    public boolean C;
    public boolean C0;
    public boolean C1;
    public int C2;
    public float D;
    public boolean D0;
    public boolean D1;
    public int D2;
    public float E;
    public boolean E1;
    public boolean E2;
    public int F;
    public boolean F0;
    public boolean F1;
    public StaticLayout F2;
    public boolean G;
    public boolean G0;
    public boolean G1;
    public boolean G2;
    public StaticLayout H;
    public boolean H0;
    public int H1;
    public int H2;
    public StaticLayout I;
    public ArrayList I0;
    public int I1;
    public int I2;
    public float J;
    public ArrayList J0;
    public boolean J1;
    public int J2;
    public float K;
    public int K0;
    public boolean K1;
    public float K2;
    public float L;
    public boolean L0;
    public boolean L2;
    public float M;
    public d1a M0;
    public boolean M2;
    public int N;
    public d1a N0;
    public boolean N2;
    public int O;
    public float O0;
    public boolean O1;
    public boolean O2;
    public int P;
    public ym P0;
    public int P1;
    public boolean P2;
    public int Q;
    public float Q0;
    public int Q1;
    public boolean Q2;
    public boolean R;
    public float R0;
    public boolean R2;
    public float S;
    public StaticLayout S0;
    public boolean S2;
    public boolean T;
    public ym T0;
    public float T1;
    public int T2;
    public StaticLayout U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean V;
    public StaticLayout V0;
    public float V1;
    public boolean V2;
    public StaticLayout W;
    public StaticLayout W0;
    public float W1;
    public int W2;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int Y;
    public int Y0;
    public int Y1;
    public boolean Y2;
    public int Z;
    public int Z0;
    public int Z1;
    public boolean Z2;
    public final bf2 a;
    public int a0;
    public boolean a1;
    public boolean a2;
    public boolean a3;
    public float b;
    public boolean b0;
    public boolean b1;
    public boolean b3;
    public float c;
    public boolean c0;
    public sg7 c1;
    public int c2;
    public boolean c3;
    public float d;
    public boolean d0;
    public sg7 d1;
    public StaticLayout d2;
    public HashSet d3;
    public float e;
    public float e0;
    public boolean e1;
    public StaticLayout e2;
    public HashSet e3;
    public float f;
    public String f0;
    public boolean f1;
    public boolean f2;
    public boolean f3;
    public float g;
    public boolean g0;
    public int g1;
    public boolean g2;
    public boolean g3;
    public boolean h;
    public float h0;
    public int h1;
    public boolean h2;
    public boolean h3;
    public boolean i;
    public float i0;
    public boolean i1;
    public boolean i2;
    public boolean i3;
    public boolean j;
    public float j0;
    public int j1;
    public StaticLayout j2;
    public boolean j3;
    public boolean k;
    public float k0;
    public int k1;
    public boolean k2;
    public StaticLayout k3;
    public String l;
    public float l0;
    public boolean l1;
    public boolean l2;
    public StaticLayout l3;
    public float m;
    public float m0;
    public boolean m1;
    public boolean m2;
    public ym m3;
    public StaticLayout n;
    public float n0;
    public boolean n1;
    public float n2;
    public StaticLayout o;
    public float o0;
    public boolean o1;
    public float o2;
    public boolean p;
    public float p0;
    public float p1;
    public float p2;
    public boolean q;
    public float q0;
    public float q1;
    public int q2;
    public float r;
    public float r0;
    public float r1;
    public int r2;
    public float s;
    public float s0;
    public float s1;
    public boolean s2;
    public float t;
    public boolean t0;
    public boolean t1;
    public int t2;
    public float u;
    public int u1;
    public boolean u2;
    public boolean v;
    public boolean v1;
    public int v2;
    public int w;
    public boolean w0;
    public boolean w1;
    public int w2;
    public int x;
    public boolean x0;
    public boolean x1;
    public boolean x2;
    public int y;
    public boolean y0;
    public int y1;
    public boolean z;
    public boolean z0;
    public boolean z1;
    public final int[] u0 = new int[4];
    public float v0 = 1.0f;
    public float A0 = 1.0f;
    public final Rect E0 = new Rect();
    public float L1 = 1.0f;
    public final ArrayList M1 = new ArrayList();
    public final ArrayList N1 = new ArrayList();
    public float R1 = 0.0f;
    public float S1 = 1.0f;
    public int b2 = -1;
    public final StaticLayout[] y2 = new StaticLayout[2];
    public final StaticLayout[] z2 = new StaticLayout[2];

    public if2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:420:0x03c8, code lost:
    
        if (r3.equals(r5) != false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x03b4, code lost:
    
        if (r6 == (r11 == null ? 0 : r11.c)) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0187, code lost:
    
        if (android.text.TextUtils.equals(((j2a) r1).c0.url, ((j2a) r3).c0.url) != false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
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
        df2 df2Var;
        HashSet hashSet;
        HashSet hashSet2;
        int size;
        boolean z3;
        ug7 ug7Var;
        int i4;
        ug7 ug7Var2;
        StaticLayout staticLayout;
        ul1 ul1Var;
        d1a d1aVar;
        an anVar;
        bf2 bf2Var = this.a;
        wk9 wk9Var = bf2Var.R;
        ArrayList arrayList = bf2Var.O5;
        if (!this.w0) {
            return false;
        }
        this.w1 = false;
        this.G0 = false;
        boolean z4 = this.F0;
        boolean z5 = bf2Var.g7;
        byte b = 1;
        if (z4 != z5) {
            this.G0 = true;
            z = true;
        } else {
            z = false;
        }
        this.H0 = false;
        ug7 ug7Var3 = bf2Var.W5;
        ArrayList arrayList2 = ug7Var3.B2;
        ArrayList arrayList3 = this.J0;
        if (arrayList2 != arrayList3) {
            boolean z6 = ug7Var3.v2 == this.K0 || z4 == z5;
            if (arrayList2 != null && arrayList3 != null && arrayList2.size() == this.J0.size()) {
                for (int i5 = 0; i5 < this.J0.size(); i5++) {
                    String charSequence = ((rg7) bf2Var.W5.B2.get(i5)).e == null ? null : ((rg7) bf2Var.W5.B2.get(i5)).e.getText().toString();
                    String charSequence2 = ((rg7) this.J0.get(i5)).e == null ? null : ((rg7) this.J0.get(i5)).e.getText().toString();
                    if (charSequence == null) {
                        if (charSequence2 != null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                            ym ymVar = bf2Var.Za;
                            if (ymVar != null) {
                                StaticLayout staticLayout2 = ((rg7) bf2Var.W5.B2.get(i5)).e;
                                StaticLayout staticLayout3 = ((rg7) this.J0.get(i5)).e;
                                HashMap hashMap = ymVar.b;
                                if (staticLayout3 != null && (anVar = (an) hashMap.remove(staticLayout3)) != null) {
                                    ArrayList arrayList4 = anVar.b;
                                    anVar.a = staticLayout2;
                                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                        ((xm) arrayList4.get(i6)).c = staticLayout2;
                                    }
                                    hashMap.put(staticLayout2, anVar);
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
                if (z6) {
                    this.H0 = true;
                    ArrayList arrayList5 = this.J0;
                    this.I0 = arrayList5;
                    this.O0 = this.p2;
                    this.P0 = cn.update(0, (View) bf2Var, this.P0, (ArrayList<rg7>) arrayList5, true);
                    bf2Var.Za = cn.update(0, bf2Var, bf2Var.Za, (ArrayList<rg7>) bf2Var.W5.B2);
                    z = true;
                } else {
                    bf2Var.Za = cn.update(0, bf2Var, bf2Var.Za, (ArrayList<rg7>) bf2Var.W5.B2);
                }
            }
            z6 = false;
            if (z6) {
            }
        }
        d1a d1aVar2 = bf2Var.W5.y2;
        if (d1aVar2 != null && (d1aVar2.s || d1aVar2.u)) {
            this.w1 = true;
            z = true;
        }
        this.L0 = false;
        if (d1aVar2 != this.N0) {
            ev7 ev7Var = bf2Var.bd;
            boolean z7 = ev7Var != null && ev7Var.h;
            d1a d1aVar3 = this.M0;
            if (d1aVar3 != null) {
                d1aVar3.f(bf2Var);
                this.M0 = null;
            }
            ug7 ug7Var4 = bf2Var.W5;
            if (z7) {
                d1a d1aVar4 = ug7Var4.y2;
                if (d1aVar4 != null && (d1aVar = this.N0) != null) {
                    d1aVar4.I(d1aVar);
                }
            } else {
                d1a d1aVar5 = ug7Var4.y2;
                if (d1aVar5 != null) {
                    d1a d1aVar6 = this.N0;
                    ArrayList arrayList6 = d1aVar5.g;
                    if (d1aVar6 != null) {
                        ArrayList arrayList7 = d1aVar6.g;
                        if (arrayList6.size() == 1 && arrayList7.size() == 1) {
                            yz9 yz9Var = (yz9) arrayList6.get(0);
                            yz9 yz9Var2 = (yz9) arrayList7.get(0);
                            if (yz9Var instanceof j2a) {
                                if (yz9Var2 instanceof j2a) {
                                }
                            }
                        }
                    }
                }
                this.L0 = true;
                d1a d1aVar7 = this.N0;
                this.M0 = d1aVar7;
                if (d1aVar7 != null) {
                    d1aVar7.b(bf2Var);
                }
            }
        }
        this.P2 = false;
        if (bf2Var.E9 != this.N2) {
            this.P2 = true;
            z = true;
        }
        this.Q2 = false;
        if (bf2Var.F9 != this.O2) {
            this.Q2 = true;
            z = true;
        }
        StaticLayout staticLayout4 = bf2Var.Z7;
        if (staticLayout4 != this.F2) {
            CharSequence text = staticLayout4 != null ? staticLayout4.getText() : null;
            StaticLayout staticLayout5 = this.F2;
            if (!TextUtils.equals(text, staticLayout5 != null ? staticLayout5.getText() : null)) {
                this.R0 = this.Q0;
                StaticLayout staticLayout6 = this.F2;
                this.S0 = staticLayout6;
                this.K2 = this.J2;
                this.T0 = cn.update(0, (View) bf2Var, false, this.T0, true, staticLayout6);
                z = true;
            }
        }
        boolean z8 = bf2Var.Ib;
        if (z8 && !this.a1 && bf2Var.U9 != null) {
            String M0 = on6.M0(2131751169, "EditedMessage");
            CharSequence text2 = bf2Var.U9.getText();
            int indexOf = text2.toString().indexOf(M0);
            if (indexOf >= 0) {
                if (indexOf == 0) {
                    TextPaint textPaint = j6c.N2;
                    int M = cm.M(100.0f) + bf2Var.W9;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    this.V0 = new StaticLayout(M0, textPaint, M, alignment, 1.0f, 0.0f, false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) M0);
                    spannableStringBuilder.append(text2.subSequence(M0.length(), text2.length()));
                    spannableStringBuilder.setSpan(new b23(b), 0, M0.length(), 0);
                    this.W0 = new StaticLayout(spannableStringBuilder, j6c.N2, cm.M(100.0f) + bf2Var.W9, alignment, 1.0f, 0.0f, false);
                    this.Z0 = bf2Var.V9 - this.Y0;
                } else {
                    this.Z0 = 0;
                    this.V0 = null;
                    this.W0 = this.j2;
                }
                this.U0 = true;
                this.X0 = this.Y0;
                this.h1 = this.g1;
                this.i1 = true;
                z = true;
            }
            bf2Var.S2 = null;
        } else if (!z8 && this.a1 && bf2Var.U9 != null) {
            this.W0 = this.j2;
            int i7 = bf2Var.V9;
            int i8 = this.Y0;
            this.Z0 = i7 - i8;
            this.U0 = true;
            this.X0 = i8;
            this.h1 = this.g1;
            this.i1 = true;
            z = true;
        }
        this.m1 = false;
        if (bf2Var.O6 != this.l1) {
            this.m1 = true;
            z = true;
        }
        this.t1 = false;
        if (bf2Var.A1 != this.v) {
            this.t1 = true;
            float f2 = this.d;
            this.p1 = f2;
            float f3 = this.e;
            this.q1 = f3;
            this.r1 = (f2 / 2.0f) + this.b;
            this.s1 = (f3 / 2.0f) + this.c;
            z = true;
        }
        this.v1 = false;
        int i9 = bf2Var.j0;
        int i10 = this.w;
        if (i9 != i10) {
            this.w1 = true;
            this.u1 = i10;
            this.v1 = true;
            z = true;
        }
        this.z1 = false;
        int i11 = bf2Var.c0;
        int i12 = this.x;
        if (i11 != i12) {
            this.y1 = i12;
            this.z1 = true;
            z = true;
        }
        this.x1 = false;
        if ((bf2Var.W != null) != this.z) {
            this.x1 = true;
            z = true;
        }
        this.C1 = false;
        int i13 = bf2Var.h0;
        int i14 = this.y;
        if (i13 != i14) {
            this.B1 = i14;
            this.C1 = true;
            z = true;
        }
        this.A1 = false;
        if ((bf2Var.e0 != null) != this.A) {
            this.A1 = true;
            z = true;
        }
        this.M2 = false;
        if ((bf2Var.W5.D == 27 && (ul1Var = bf2Var.s) != null && ul1Var.d()) != this.L2) {
            this.M2 = true;
            z = true;
        }
        this.E1 = false;
        if (bf2Var.y1 != this.D1) {
            this.E1 = true;
            z = true;
        }
        this.G1 = false;
        if (bf2Var.z1 != this.F1) {
            this.G1 = true;
            z = true;
        }
        this.J1 = false;
        if (bf2Var.U1) {
            int i15 = bf2Var.Z1;
            int i16 = this.H1;
            if (i15 != i16) {
                this.J1 = true;
                this.I1 = i16;
                z = true;
            }
        }
        this.o1 = false;
        if (bf2Var.O4 != this.n1) {
            this.o1 = true;
            z = true;
        }
        ug7 ug7Var5 = bf2Var.W5;
        boolean z9 = ug7Var5 != null ? ug7Var5.M2 : false;
        sg7 sg7Var = bf2Var.s3;
        sg7 sg7Var2 = this.d1;
        if (sg7Var != sg7Var2) {
            String charSequence3 = sg7Var2 == null ? null : sg7Var2.a.toString();
            sg7 sg7Var3 = bf2Var.s3;
            String charSequence4 = sg7Var3 == null ? null : sg7Var3.a.toString();
            re2 re2Var = bf2Var.Z2;
            if (re2Var == null || !re2Var.d()) {
                if (this.F0 != bf2Var.g7 || this.e1 != z9) {
                    sg7 sg7Var4 = bf2Var.s3;
                    int i17 = sg7Var4 == null ? 0 : sg7Var4.c;
                    sg7 sg7Var5 = this.d1;
                }
                if ((charSequence4 == null) == (charSequence3 == null)) {
                    if (charSequence3 != null) {
                    }
                }
                this.b1 = true;
                sg7 sg7Var6 = this.d1;
                this.c1 = sg7Var6;
                this.P0 = cn.update(0, bf2Var, (ym) null, (ArrayList<rg7>) (sg7Var6 == null ? null : sg7Var6.f));
                ym ymVar2 = bf2Var.Za;
                sg7 sg7Var7 = bf2Var.s3;
                bf2Var.Za = cn.update(0, bf2Var, ymVar2, (ArrayList<rg7>) (sg7Var7 == null ? null : sg7Var7.f));
                if (this.F0 != bf2Var.g7 || this.e1 != z9) {
                    this.t0 = true;
                    this.r0 = this.f;
                    this.s0 = this.g;
                }
                z = true;
            }
            bf2Var.Z3();
            re2 re2Var2 = bf2Var.Z2;
            if ((re2Var2 == null || !re2Var2.d()) && this.d1 != null) {
                float f4 = this.f;
                if (f4 != bf2Var.y3 || this.g != bf2Var.z3) {
                    this.t0 = true;
                    this.r0 = f4;
                    this.s0 = this.g;
                    z = true;
                }
            }
        } else if (sg7Var != null && sg7Var2 != null) {
            bf2Var.Z3();
            float f5 = this.f;
            if (f5 != bf2Var.y3 || this.g != bf2Var.z3) {
                this.t0 = true;
                this.r0 = f5;
                this.s0 = this.g;
                z = true;
            }
        }
        ArrayList arrayList8 = this.M1;
        if (!arrayList8.isEmpty() || !arrayList.isEmpty()) {
            if (arrayList8.size() != arrayList.size()) {
                this.E2 = true;
            }
            if (!this.E2) {
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    vq0 vq0Var = (vq0) arrayList.get(i18);
                    vq0 vq0Var2 = (vq0) arrayList8.get(i18);
                    if (!vq0Var.b && !vq0Var2.b && (Math.abs(vq0Var.c - vq0Var2.c) > 0.01f || Math.abs(vq0Var.e - vq0Var2.e) > 0.01f || !TextUtils.equals(vq0Var.h.i(), vq0Var2.h.i()))) {
                        this.E2 = true;
                        break;
                    }
                }
            }
            if (this.E2) {
                this.N1.addAll(arrayList8);
            }
        }
        int i19 = this.Q1;
        if (i19 != bf2Var.Q5) {
            this.P1 = i19;
            this.O1 = true;
        }
        byte b2 = bf2Var.P1;
        if (b2 == 5 || b2 == 3 || b2 == 1) {
            float f6 = bf2Var.Q3;
            float f7 = this.T1;
            if (f6 != f7 || bf2Var.R3 != this.U1) {
                this.V1 = f7;
                this.W1 = this.U1;
                this.X1 = true;
                z = true;
            }
        }
        int i20 = bf2Var.a2;
        int i21 = this.Y1;
        if (i20 != i21) {
            this.Z1 = i21;
            this.a2 = true;
            z = true;
        }
        if (this.B != bf2Var.w6) {
            this.C = true;
            bf2Var.S2 = null;
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if ((this.H != null || bf2Var.Fa != null) && this.F != bf2Var.getRepliesCount()) {
            this.I = this.H;
            this.G = true;
            bf2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (this.d2 != null && this.c2 != bf2Var.getMessageObject().k.views) {
            this.e2 = this.d2;
            bf2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (bf2Var.v7 != null && this.N != bf2Var.getRepliesCount()) {
            StaticLayout staticLayout7 = this.U;
            if (staticLayout7 == null || TextUtils.equals(staticLayout7.getText(), bf2Var.v7.getText())) {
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
        if (!TextUtils.equals(this.f0, bf2Var.F5)) {
            this.d0 = true;
            this.e0 = bf2Var.B9;
            z = true;
        }
        if (this.f1 == bf2Var.ba) {
            this.K1 = true;
            this.e2 = null;
        } else {
            if (this.f2 == bf2Var.P3()) {
                if (z2 || (Math.abs(bf2Var.X9 - this.g1) > 1 && this.F0 == bf2Var.g7)) {
                    this.i1 = true;
                    this.X0 = this.Y0;
                    this.h1 = this.g1;
                    this.L = this.M;
                    this.J = this.K;
                    this.E = this.D;
                }
                if (this.h2 != bf2Var.O3()) {
                    this.i2 = true;
                }
                if (this.k != bf2Var.n3) {
                    this.j = true;
                }
                if (this.k2 != bf2Var.Yb) {
                    this.l2 = true;
                    z = true;
                }
                f = this.n2;
                if (f != bf2Var.x0) {
                    this.m2 = true;
                    this.o2 = f;
                    z = true;
                }
                i = this.q2;
                if (i != bf2Var.t0) {
                    this.s2 = true;
                    this.r2 = i;
                    z = true;
                }
                i2 = this.W2;
                if (i2 != bf2Var.T1) {
                    this.V2 = true;
                    this.X2 = i2;
                    z = true;
                }
                i3 = this.T2;
                df2Var = bf2Var.v0;
                if (i3 != (df2Var == null ? df2Var.r : 0)) {
                    this.Y2 = true;
                    this.U2 = i3;
                    z = true;
                }
                if (this.Z2 != (bf2Var.getPrimaryMessageObject() == null && bf2Var.getPrimaryMessageObject().g3)) {
                    this.a3 = true;
                    z = true;
                }
                if (this.R2 != bf2Var.j2()) {
                    this.S2 = true;
                    z = true;
                }
                if (this.b3 != bf2Var.A8) {
                    this.c3 = true;
                    z = true;
                }
                hashSet = this.d3;
                ug7 ug7Var6 = bf2Var.W5;
                hashSet2 = ug7Var6 != null ? ug7Var6.K0 : null;
                if (hashSet != null) {
                    if (hashSet2 != null) {
                        size = 0;
                    }
                    z3 = this.g3;
                    ug7Var = bf2Var.W5;
                    if (z3 != (ug7Var == null && ug7Var.L0)) {
                        this.i3 = true;
                        this.h3 = z3;
                        z = true;
                    }
                    if (ug7Var != null || this.x2 == ug7Var.u5()) {
                        i4 = this.I2;
                        if (i4 != bf2Var.tb) {
                            this.G2 = true;
                            this.H2 = i4;
                        }
                        bf2Var.f4();
                        if (wk9Var.a()) {
                            z = true;
                        }
                        if (bf2Var.W5.l4()) {
                            float M2 = bf2Var.m7 - cm.M(28 - (bf2Var.M ? 2 : 0));
                            if (!wk9Var.p) {
                                M2 -= wk9Var.n;
                            }
                            float f8 = this.r;
                            if (M2 != f8) {
                                this.q = true;
                                this.s = f8;
                                z = true;
                            }
                        }
                        if (bf2Var.Y7 != null) {
                            float f9 = bf2Var.c8;
                            float f10 = this.t;
                            if (f9 != f10 && f10 != 0.0f) {
                                this.u = f10;
                                z = true;
                            }
                        }
                        ug7Var2 = bf2Var.W5;
                        if ((ug7Var2 == null && ug7Var2.L2) != this.j3 || bf2Var.r2 == null || (staticLayout = this.k3) == null) {
                            return z;
                        }
                        this.l3 = staticLayout;
                        this.m3 = cn.update(0, (View) bf2Var, false, this.m3, staticLayout);
                        return true;
                    }
                    this.u2 = true;
                    StaticLayout[] staticLayoutArr = this.y2;
                    StaticLayout staticLayout8 = staticLayoutArr[0];
                    StaticLayout[] staticLayoutArr2 = this.z2;
                    staticLayoutArr2[0] = staticLayout8;
                    staticLayoutArr2[1] = staticLayoutArr[1];
                    this.A2 = this.B2;
                    this.v2 = this.w2;
                    this.C2 = this.D2;
                    z = true;
                    bf2Var.f4();
                    if (wk9Var.a()) {
                    }
                    if (bf2Var.W5.l4()) {
                    }
                    if (bf2Var.Y7 != null) {
                    }
                    ug7Var2 = bf2Var.W5;
                    if ((ug7Var2 == null && ug7Var2.L2) != this.j3) {
                    }
                    return z;
                }
                size = hashSet.size();
                if (size == (hashSet2 != null ? 0 : hashSet2.size()) || hashSet == null || !hashSet.equals(hashSet2)) {
                    this.f3 = true;
                    this.e3 = this.d3;
                    z = true;
                }
                z3 = this.g3;
                ug7Var = bf2Var.W5;
                if (z3 != (ug7Var == null && ug7Var.L0)) {
                }
                if (ug7Var != null) {
                }
                i4 = this.I2;
                if (i4 != bf2Var.tb) {
                }
                bf2Var.f4();
                if (wk9Var.a()) {
                }
                if (bf2Var.W5.l4()) {
                }
                if (bf2Var.Y7 != null) {
                }
                ug7Var2 = bf2Var.W5;
                if ((ug7Var2 == null && ug7Var2.L2) != this.j3) {
                }
                return z;
            }
            this.U0 = false;
            this.g2 = true;
            this.h1 = this.g1;
            this.W0 = this.j2;
            this.X0 = this.Y0;
        }
        z = true;
        if (this.h2 != bf2Var.O3()) {
        }
        if (this.k != bf2Var.n3) {
        }
        if (this.k2 != bf2Var.Yb) {
        }
        f = this.n2;
        if (f != bf2Var.x0) {
        }
        i = this.q2;
        if (i != bf2Var.t0) {
        }
        i2 = this.W2;
        if (i2 != bf2Var.T1) {
        }
        i3 = this.T2;
        df2Var = bf2Var.v0;
        if (i3 != (df2Var == null ? df2Var.r : 0)) {
        }
        if (this.Z2 != (bf2Var.getPrimaryMessageObject() == null && bf2Var.getPrimaryMessageObject().g3)) {
        }
        if (this.R2 != bf2Var.j2()) {
        }
        if (this.b3 != bf2Var.A8) {
        }
        hashSet = this.d3;
        ug7 ug7Var62 = bf2Var.W5;
        if (ug7Var62 != null) {
        }
        if (hashSet != null) {
        }
        if (size == (hashSet2 != null ? 0 : hashSet2.size())) {
        }
        this.f3 = true;
        this.e3 = this.d3;
        z = true;
        z3 = this.g3;
        ug7Var = bf2Var.W5;
        if (z3 != (ug7Var == null && ug7Var.L0)) {
        }
        if (ug7Var != null) {
        }
        i4 = this.I2;
        if (i4 != bf2Var.tb) {
        }
        bf2Var.f4();
        if (wk9Var.a()) {
        }
        if (bf2Var.W5.l4()) {
        }
        if (bf2Var.Y7 != null) {
        }
        ug7Var2 = bf2Var.W5;
        if ((ug7Var2 == null && ug7Var2.L2) != this.j3) {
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
        ug7 ug7Var;
        bf2 bf2Var = this.a;
        boolean T3 = bf2Var.W5.T3();
        ug7 ug7Var2 = bf2Var.W5;
        boolean z3 = true;
        if (!T3) {
            if (!ug7Var2.s4() && !bf2Var.W5.d3()) {
                z3 = false;
            }
            return (z3 ? 4 : 0) | (bf2Var.W5.r4() ? 8 : 0);
        }
        if (!ug7Var2.s4() && !bf2Var.W5.d3()) {
            if (bf2Var.W5.r4()) {
                z2 = true;
                i = 0;
                z = false;
                z3 = false;
            } else if (bf2Var.W5.u4()) {
                ug7 ug7Var3 = bf2Var.W5;
                i = (ug7Var3.r1 || ug7Var3.K4()) ? 0 : 1;
                z = false;
                z2 = false;
            } else {
                i = 0;
                z = false;
                z3 = false;
            }
            ug7Var = bf2Var.W5;
            if (!ug7Var.w1 || ug7.f4(ug7Var.k)) {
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
        ug7Var = bf2Var.W5;
        if (!ug7Var.w1) {
        }
        i = 0;
        z = false;
        z3 = false;
        return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
    }

    public final void c() {
        ul1 ul1Var;
        this.w0 = true;
        bf2 bf2Var = this.a;
        ArrayList arrayList = bf2Var.O5;
        im imVar = bf2Var.X0;
        this.b = imVar.O0;
        this.c = imVar.P0;
        this.d = imVar.Q0;
        this.e = imVar.R0;
        System.arraycopy(imVar.a1, 0, this.u0, 0, 4);
        sf7 sf7Var = bf2Var.T6;
        if (sf7Var != null) {
            this.E0.set(sf7Var.getBounds());
        }
        this.F0 = bf2Var.g7;
        ug7 ug7Var = bf2Var.W5;
        this.J0 = ug7Var != null ? ug7Var.B2 : null;
        this.K0 = ug7Var != null ? ug7Var.v2 : 0;
        this.a1 = bf2Var.Ib;
        this.N0 = ug7Var != null ? ug7Var.y2 : null;
        this.f = bf2Var.y3;
        this.g = bf2Var.z3;
        this.d1 = bf2Var.s3;
        this.e1 = ug7Var != null ? ug7Var.M2 : false;
        ArrayList arrayList2 = this.M1;
        arrayList2.clear();
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        this.v = bf2Var.A1;
        this.w = bf2Var.j0;
        this.x = bf2Var.c0;
        this.y = bf2Var.h0;
        this.z = bf2Var.W != null;
        this.A = bf2Var.e0 != null;
        this.H1 = bf2Var.Z1;
        this.D1 = bf2Var.y1;
        this.F1 = bf2Var.z1;
        ug7 ug7Var2 = bf2Var.W5;
        this.L2 = ug7Var2 != null && ug7Var2.D == 27 && (ul1Var = bf2Var.s) != null && ul1Var.d();
        if (bf2Var.v7 != null) {
            this.N = bf2Var.getRepliesCount();
            this.O = bf2Var.D7;
            this.U = bf2Var.v7;
            this.P = bf2Var.y7;
            this.Q = bf2Var.z7;
            this.R = bf2Var.A7;
            this.S = bf2Var.C7;
            this.T = bf2Var.x7;
        }
        this.F = bf2Var.getRepliesCount();
        this.c2 = bf2Var.getMessageObject().k.views;
        this.H = bf2Var.Fa;
        this.d2 = bf2Var.Ca;
        this.B = bf2Var.w6;
        this.f0 = bf2Var.F5;
        this.l1 = bf2Var.O6;
        this.n1 = bf2Var.O4;
        this.T1 = bf2Var.Q3;
        this.U1 = bf2Var.R3;
        this.Y1 = bf2Var.a2;
        this.f1 = !bf2Var.ba;
        this.g1 = bf2Var.X9;
        this.j2 = bf2Var.U9;
        this.Y0 = bf2Var.V9;
        this.f2 = bf2Var.P3();
        this.t2 = bf2Var.getTopMediaOffset();
        this.h2 = bf2Var.O3();
        this.k = bf2Var.n3;
        this.k2 = bf2Var.Yb;
        this.n2 = bf2Var.x0;
        this.q2 = bf2Var.t0;
        this.Q1 = bf2Var.Q5;
        StaticLayout[] staticLayoutArr = bf2Var.L9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.y2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        ug7 ug7Var3 = bf2Var.W5;
        this.x2 = ug7Var3 != null && ug7Var3.u5();
        this.B2 = bf2Var.O9;
        int i = bf2Var.tb;
        this.w2 = i;
        this.I2 = i;
        this.D2 = bf2Var.M9;
        this.j1 = bf2Var.getCurrentBackgroundLeft();
        sf7 sf7Var2 = bf2Var.T6;
        if (sf7Var2 != null) {
            this.k1 = sf7Var2.getBounds().right;
        }
        ug7 ug7Var4 = bf2Var.W5;
        this.p2 = ug7Var4 != null ? ug7Var4.x2 : 0.0f;
        this.Q0 = bf2Var.i8;
        this.F2 = bf2Var.Z7;
        this.J2 = bf2Var.j8;
        bf2Var.R.q();
        if (bf2Var.Y7 != null) {
            this.t = bf2Var.d8;
        } else {
            this.t = 0.0f;
        }
        this.N2 = bf2Var.E9;
        this.O2 = bf2Var.F9;
        df2 df2Var = bf2Var.v0;
        this.T2 = df2Var != null ? df2Var.r : 0;
        this.Z2 = bf2Var.getPrimaryMessageObject() != null && bf2Var.getPrimaryMessageObject().g3;
        this.R2 = bf2Var.j2();
        this.W2 = bf2Var.T1;
        this.b3 = bf2Var.A8;
        this.d3 = bf2Var.getPrimaryMessageObject() != null ? bf2Var.getPrimaryMessageObject().K0 : null;
        ug7 ug7Var5 = bf2Var.W5;
        this.g3 = ug7Var5 != null && ug7Var5.L0;
        this.j3 = ug7Var5 != null && ug7Var5.L2;
        this.k3 = bf2Var.r2;
    }

    public final void d() {
        bf2 bf2Var = this.a;
        StaticLayout[] staticLayoutArr = bf2Var.L9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.y2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        this.x2 = bf2Var.W5.u5();
        this.B2 = bf2Var.O9;
        int i = bf2Var.tb;
        this.w2 = i;
        this.I2 = i;
        this.D2 = bf2Var.M9;
    }

    public final void e() {
        bf2 bf2Var = this.a;
        im imVar = bf2Var.X0;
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
                    imVar.h0(this.n0, this.o0, f, f2);
                }
            }
        }
        if (this.C0) {
            imVar.r0(this.B0);
        }
        this.n0 = 0.0f;
        this.o0 = 0.0f;
        this.p0 = 0.0f;
        this.q0 = 0.0f;
        this.g0 = false;
        this.A0 = 1.0f;
        this.v0 = 1.0f;
        this.C0 = false;
        this.L1 = 1.0f;
        this.R1 = 0.0f;
        this.S1 = 1.0f;
        this.H0 = false;
        this.L0 = false;
        this.G0 = false;
        this.P2 = false;
        this.Q2 = false;
        this.I0 = null;
        d1a d1aVar = this.M0;
        if (d1aVar != null) {
            d1aVar.f(bf2Var);
        }
        this.M0 = null;
        this.V0 = null;
        this.W0 = null;
        this.U0 = false;
        this.b1 = false;
        this.D0 = false;
        this.c1 = null;
        cn.release(bf2Var, this.P0);
        this.P0 = null;
        this.t0 = false;
        this.K1 = false;
        this.N1.clear();
        this.X1 = false;
        this.E2 = false;
        this.O1 = false;
        this.a2 = false;
        this.S0 = null;
        this.G = false;
        this.I = null;
        this.V = false;
        this.W = null;
        this.e2 = null;
        this.g2 = false;
        this.i2 = false;
        this.i1 = false;
        this.m1 = false;
        this.d0 = false;
        this.t1 = false;
        this.v1 = false;
        this.z1 = false;
        this.x1 = false;
        this.A1 = false;
        this.C1 = false;
        this.w1 = false;
        this.E1 = false;
        this.G1 = false;
        this.M2 = false;
        this.K1 = false;
        this.j = false;
        this.l2 = false;
        this.m2 = false;
        this.s2 = false;
        this.Y2 = false;
        this.a3 = false;
        this.f3 = false;
        this.i3 = false;
        this.S2 = false;
        this.c3 = false;
        this.u2 = false;
        this.G2 = false;
        StaticLayout[] staticLayoutArr = this.z2;
        staticLayoutArr[0] = null;
        staticLayoutArr[1] = null;
        this.q = false;
        wk9 wk9Var = bf2Var.R;
        ArrayList arrayList = wk9Var.s;
        ArrayList arrayList2 = wk9Var.t;
        for (int i = 0; i < arrayList2.size(); i++) {
            ((tk9) arrayList2.get(i)).b();
        }
        arrayList2.clear();
        wk9Var.i = false;
        wk9Var.j = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((tk9) arrayList.get(i2)).b = (byte) 0;
        }
        this.l3 = null;
        cn.release(bf2Var, this.m3);
    }

    public final void f() {
        float max = Math.max(0.0f, Math.min(1.0f, this.L1));
        this.R1 = (float) Math.pow(1.0f - max, 0.5d);
        this.S1 = (float) Math.pow(max, 0.5d);
    }
}
