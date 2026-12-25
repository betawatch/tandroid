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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kg2 {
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
    public s1a M0;
    public boolean M1;
    public float M2;
    public int N;
    public s1a N0;
    public boolean N2;
    public int O;
    public float O0;
    public boolean O2;
    public int P;
    public yn P0;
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
    public yn T0;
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
    public final dg2 a;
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
    public oh7 e1;
    public int e2;
    public boolean e3;
    public float f;
    public String f0;
    public oh7 f1;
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
    public yn o3;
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

    public kg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:420:0x03c8, code lost:
    
        if (r3.equals(r5) != false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x03b4, code lost:
    
        if (r6 == (r11 == null ? 0 : r11.c)) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0187, code lost:
    
        if (android.text.TextUtils.equals(((y2a) r1).c0.url, ((y2a) r3).c0.url) != false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0650  */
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
        fg2 fg2Var;
        HashSet hashSet;
        HashSet hashSet2;
        int size;
        boolean z3;
        qh7 qh7Var;
        int i4;
        qh7 qh7Var2;
        StaticLayout staticLayout;
        boolean z4;
        qm1 qm1Var;
        s1a s1aVar;
        ao aoVar;
        dg2 dg2Var = this.a;
        ql9 ql9Var = dg2Var.R;
        ArrayList arrayList = dg2Var.O5;
        if (!this.w0) {
            return false;
        }
        this.y1 = false;
        this.G0 = false;
        boolean z5 = this.F0;
        boolean z6 = dg2Var.g7;
        byte b = 1;
        if (z5 != z6) {
            this.G0 = true;
            z = true;
        } else {
            z = false;
        }
        this.H0 = false;
        qh7 qh7Var3 = dg2Var.W5;
        ArrayList arrayList2 = qh7Var3.C2;
        ArrayList arrayList3 = this.J0;
        if (arrayList2 != arrayList3) {
            boolean z7 = qh7Var3.w2 == this.K0 || z5 == z6;
            if (arrayList2 != null && arrayList3 != null && arrayList2.size() == this.J0.size()) {
                for (int i5 = 0; i5 < this.J0.size(); i5++) {
                    String charSequence = ((nh7) dg2Var.W5.C2.get(i5)).e == null ? null : ((nh7) dg2Var.W5.C2.get(i5)).e.getText().toString();
                    String charSequence2 = ((nh7) this.J0.get(i5)).e == null ? null : ((nh7) this.J0.get(i5)).e.getText().toString();
                    if (charSequence == null) {
                        if (charSequence2 != null) {
                        }
                        if (!charSequence.equals(charSequence2)) {
                            yn ynVar = dg2Var.Za;
                            if (ynVar != null) {
                                StaticLayout staticLayout2 = ((nh7) dg2Var.W5.C2.get(i5)).e;
                                StaticLayout staticLayout3 = ((nh7) this.J0.get(i5)).e;
                                HashMap hashMap = ynVar.b;
                                if (staticLayout3 != null && (aoVar = (ao) hashMap.remove(staticLayout3)) != null) {
                                    ArrayList arrayList4 = aoVar.b;
                                    aoVar.a = staticLayout2;
                                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                        ((xn) arrayList4.get(i6)).c = staticLayout2;
                                    }
                                    hashMap.put(staticLayout2, aoVar);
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
                    this.H0 = true;
                    ArrayList arrayList5 = this.J0;
                    this.I0 = arrayList5;
                    this.O0 = this.r2;
                    this.P0 = co.update(0, (View) dg2Var, this.P0, (ArrayList<nh7>) arrayList5, true);
                    dg2Var.Za = co.update(0, dg2Var, dg2Var.Za, (ArrayList<nh7>) dg2Var.W5.C2);
                    z = true;
                } else {
                    dg2Var.Za = co.update(0, dg2Var, dg2Var.Za, (ArrayList<nh7>) dg2Var.W5.C2);
                }
            }
            z7 = false;
            if (z7) {
            }
        }
        s1a s1aVar2 = dg2Var.W5.z2;
        if (s1aVar2 != null && (s1aVar2.s || s1aVar2.u)) {
            this.y1 = true;
            z = true;
        }
        this.L0 = false;
        if (s1aVar2 != this.N0) {
            bw7 bw7Var = dg2Var.kd;
            boolean z8 = bw7Var != null && bw7Var.h;
            s1a s1aVar3 = this.M0;
            if (s1aVar3 != null) {
                s1aVar3.f(dg2Var);
                this.M0 = null;
            }
            qh7 qh7Var4 = dg2Var.W5;
            if (z8) {
                s1a s1aVar4 = qh7Var4.z2;
                if (s1aVar4 != null && (s1aVar = this.N0) != null) {
                    s1aVar4.I(s1aVar);
                }
            } else {
                s1a s1aVar5 = qh7Var4.z2;
                if (s1aVar5 != null) {
                    s1a s1aVar6 = this.N0;
                    ArrayList arrayList6 = s1aVar5.g;
                    if (s1aVar6 != null) {
                        ArrayList arrayList7 = s1aVar6.g;
                        if (arrayList6.size() == 1 && arrayList7.size() == 1) {
                            o0a o0aVar = (o0a) arrayList6.get(0);
                            o0a o0aVar2 = (o0a) arrayList7.get(0);
                            if (o0aVar instanceof y2a) {
                                if (o0aVar2 instanceof y2a) {
                                }
                            }
                        }
                    }
                }
                this.L0 = true;
                s1a s1aVar7 = this.N0;
                this.M0 = s1aVar7;
                if (s1aVar7 != null) {
                    s1aVar7.b(dg2Var);
                }
            }
        }
        this.R2 = false;
        if (dg2Var.E9 != this.P2) {
            this.R2 = true;
            z = true;
        }
        this.S2 = false;
        if (dg2Var.F9 != this.Q2) {
            this.S2 = true;
            z = true;
        }
        StaticLayout staticLayout4 = dg2Var.Z7;
        if (staticLayout4 != this.H2) {
            CharSequence text = staticLayout4 != null ? staticLayout4.getText() : null;
            StaticLayout staticLayout5 = this.H2;
            if (!TextUtils.equals(text, staticLayout5 != null ? staticLayout5.getText() : null)) {
                this.R0 = this.Q0;
                StaticLayout staticLayout6 = this.H2;
                this.S0 = staticLayout6;
                this.M2 = this.L2;
                this.T0 = co.update(0, (View) dg2Var, false, this.T0, true, staticLayout6);
                z = true;
            }
        }
        boolean z9 = dg2Var.Ib;
        if (z9 && !this.a1 && dg2Var.U9 != null) {
            String M0 = uo6.M0(2131751133, "EditedMessage");
            CharSequence text2 = dg2Var.U9.getText();
            int indexOf = text2.toString().indexOf(M0);
            if (indexOf >= 0) {
                if (indexOf == 0) {
                    TextPaint textPaint = d7c.N2;
                    int M = cn.M(100.0f) + dg2Var.W9;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    this.V0 = new StaticLayout(M0, textPaint, M, alignment, 1.0f, 0.0f, false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) M0);
                    spannableStringBuilder.append(text2.subSequence(M0.length(), text2.length()));
                    spannableStringBuilder.setSpan(new b33(b), 0, M0.length(), 0);
                    this.W0 = new StaticLayout(spannableStringBuilder, d7c.N2, cn.M(100.0f) + dg2Var.W9, alignment, 1.0f, 0.0f, false);
                    this.Z0 = dg2Var.V9 - this.Y0;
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
            dg2Var.S2 = null;
        } else if (!z9 && this.a1 && dg2Var.U9 != null) {
            this.W0 = this.l2;
            int i7 = dg2Var.V9;
            int i8 = this.Y0;
            this.Z0 = i7 - i8;
            this.U0 = true;
            this.X0 = i8;
            this.j1 = this.i1;
            this.k1 = true;
            z = true;
        }
        this.o1 = false;
        if (dg2Var.O6 != this.n1) {
            this.o1 = true;
            z = true;
        }
        this.v1 = false;
        if (dg2Var.A1 != this.v) {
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
        int i9 = dg2Var.j0;
        int i10 = this.w;
        if (i9 != i10) {
            this.y1 = true;
            this.w1 = i10;
            this.x1 = true;
            z = true;
        }
        this.B1 = false;
        int i11 = dg2Var.c0;
        int i12 = this.x;
        if (i11 != i12) {
            this.A1 = i12;
            this.B1 = true;
            z = true;
        }
        this.z1 = false;
        if ((dg2Var.W != null) != this.z) {
            this.z1 = true;
            z = true;
        }
        this.E1 = false;
        int i13 = dg2Var.h0;
        int i14 = this.y;
        if (i13 != i14) {
            this.D1 = i14;
            this.E1 = true;
            z = true;
        }
        this.C1 = false;
        if ((dg2Var.e0 != null) != this.A) {
            this.C1 = true;
            z = true;
        }
        this.O2 = false;
        if ((dg2Var.W5.D == 27 && (qm1Var = dg2Var.s) != null && qm1Var.d()) != this.N2) {
            this.O2 = true;
            z = true;
        }
        this.G1 = false;
        if (dg2Var.y1 != this.F1) {
            this.G1 = true;
            z = true;
        }
        this.I1 = false;
        if (dg2Var.z1 != this.H1) {
            this.I1 = true;
            z = true;
        }
        this.L1 = false;
        if (dg2Var.U1) {
            int i15 = dg2Var.Z1;
            int i16 = this.J1;
            if (i15 != i16) {
                this.L1 = true;
                this.K1 = i16;
                z = true;
            }
        }
        this.q1 = false;
        if (dg2Var.O4 != this.p1) {
            this.q1 = true;
            z = true;
        }
        qh7 qh7Var5 = dg2Var.W5;
        boolean z10 = qh7Var5 != null ? qh7Var5.N2 : false;
        oh7 oh7Var = dg2Var.s3;
        oh7 oh7Var2 = this.f1;
        if (oh7Var != oh7Var2) {
            String charSequence3 = oh7Var2 == null ? null : oh7Var2.a.toString();
            oh7 oh7Var3 = dg2Var.s3;
            String charSequence4 = oh7Var3 == null ? null : oh7Var3.a.toString();
            tf2 tf2Var = dg2Var.Z2;
            if (tf2Var == null || !tf2Var.d()) {
                if (this.F0 != dg2Var.g7 || this.g1 != z10) {
                    oh7 oh7Var4 = dg2Var.s3;
                    int i17 = oh7Var4 == null ? 0 : oh7Var4.c;
                    oh7 oh7Var5 = this.f1;
                }
                if ((charSequence4 == null) == (charSequence3 == null)) {
                    if (charSequence3 != null) {
                    }
                }
                this.b1 = true;
                this.e1 = this.f1;
                this.c1 = charSequence3 != null && charSequence4 != null && (z4 = dg2Var.Vd) != this.d1 && this.F0 == dg2Var.g7 && this.g1 == z10 && (!z4 ? !charSequence4.startsWith(charSequence3) : !charSequence3.startsWith(charSequence4));
                oh7 oh7Var6 = this.e1;
                this.P0 = co.update(0, dg2Var, (yn) null, (ArrayList<nh7>) (oh7Var6 == null ? null : oh7Var6.f));
                yn ynVar2 = dg2Var.Za;
                oh7 oh7Var7 = dg2Var.s3;
                dg2Var.Za = co.update(0, dg2Var, ynVar2, (ArrayList<nh7>) (oh7Var7 == null ? null : oh7Var7.f));
                if (this.F0 != dg2Var.g7 || this.g1 != z10) {
                    this.t0 = true;
                    this.r0 = this.f;
                    this.s0 = this.g;
                }
                z = true;
            }
            dg2Var.i4();
            tf2 tf2Var2 = dg2Var.Z2;
            if ((tf2Var2 == null || !tf2Var2.d()) && this.f1 != null) {
                float f4 = this.f;
                if (f4 != dg2Var.y3 || this.g != dg2Var.z3) {
                    this.t0 = true;
                    this.r0 = f4;
                    this.s0 = this.g;
                    z = true;
                }
            }
        } else if (oh7Var != null && oh7Var2 != null) {
            dg2Var.i4();
            float f5 = this.f;
            if (f5 != dg2Var.y3 || this.g != dg2Var.z3) {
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
                    ur0 ur0Var = (ur0) arrayList.get(i18);
                    ur0 ur0Var2 = (ur0) arrayList8.get(i18);
                    if (!ur0Var.b && !ur0Var2.b && (Math.abs(ur0Var.c - ur0Var2.c) > 0.01f || Math.abs(ur0Var.e - ur0Var2.e) > 0.01f || !TextUtils.equals(ur0Var.h.i(), ur0Var2.h.i()))) {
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
        if (i19 != dg2Var.Q5) {
            this.R1 = i19;
            this.Q1 = true;
        }
        byte b2 = dg2Var.P1;
        if (b2 == 5 || b2 == 3 || b2 == 1) {
            float f6 = dg2Var.Q3;
            float f7 = this.V1;
            if (f6 != f7 || dg2Var.R3 != this.W1) {
                this.X1 = f7;
                this.Y1 = this.W1;
                this.Z1 = true;
                z = true;
            }
        }
        int i20 = dg2Var.a2;
        int i21 = this.a2;
        if (i20 != i21) {
            this.b2 = i21;
            this.c2 = true;
            z = true;
        }
        if (this.B != dg2Var.w6) {
            this.C = true;
            dg2Var.S2 = null;
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        if ((this.H != null || dg2Var.Fa != null) && this.F != dg2Var.getRepliesCount()) {
            this.I = this.H;
            this.G = true;
            dg2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (this.f2 != null && this.e2 != dg2Var.getMessageObject().k.views) {
            this.g2 = this.f2;
            dg2Var.S2 = null;
            z2 = true;
            z = true;
        }
        if (dg2Var.v7 != null && this.N != dg2Var.getRepliesCount()) {
            StaticLayout staticLayout7 = this.U;
            if (staticLayout7 == null || TextUtils.equals(staticLayout7.getText(), dg2Var.v7.getText())) {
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
        if (!TextUtils.equals(this.f0, dg2Var.F5)) {
            this.d0 = true;
            this.e0 = dg2Var.B9;
            z = true;
        }
        if (this.h1 == dg2Var.ba) {
            this.M1 = true;
            this.g2 = null;
        } else {
            if (this.h2 == dg2Var.Y3()) {
                if (z2 || (Math.abs(dg2Var.X9 - this.i1) > 1 && this.F0 == dg2Var.g7)) {
                    this.k1 = true;
                    this.X0 = this.Y0;
                    this.j1 = this.i1;
                    this.L = this.M;
                    this.J = this.K;
                    this.E = this.D;
                }
                if (this.j2 != dg2Var.X3()) {
                    this.k2 = true;
                }
                if (this.k != dg2Var.n3) {
                    this.j = true;
                }
                if (this.m2 != dg2Var.Yb) {
                    this.n2 = true;
                    z = true;
                }
                f = this.p2;
                if (f != dg2Var.x0) {
                    this.o2 = true;
                    this.q2 = f;
                    z = true;
                }
                i = this.s2;
                if (i != dg2Var.t0) {
                    this.u2 = true;
                    this.t2 = i;
                    z = true;
                }
                i2 = this.Y2;
                if (i2 != dg2Var.T1) {
                    this.X2 = true;
                    this.Z2 = i2;
                    z = true;
                }
                i3 = this.V2;
                fg2Var = dg2Var.v0;
                if (i3 != (fg2Var == null ? fg2Var.r : 0)) {
                    this.a3 = true;
                    this.W2 = i3;
                    z = true;
                }
                if (this.b3 != (dg2Var.getPrimaryMessageObject() == null && dg2Var.getPrimaryMessageObject().k3)) {
                    this.c3 = true;
                    z = true;
                }
                if (this.T2 != dg2Var.o2()) {
                    this.U2 = true;
                    z = true;
                }
                if (this.d3 != dg2Var.A8) {
                    this.e3 = true;
                    z = true;
                }
                hashSet = this.f3;
                qh7 qh7Var6 = dg2Var.W5;
                hashSet2 = qh7Var6 != null ? qh7Var6.K0 : null;
                if (hashSet != null) {
                    if (hashSet2 != null) {
                        size = 0;
                    }
                    z3 = this.i3;
                    qh7Var = dg2Var.W5;
                    if (z3 != (qh7Var == null && qh7Var.L0)) {
                        this.k3 = true;
                        this.j3 = z3;
                        z = true;
                    }
                    if (qh7Var != null || this.z2 == qh7Var.B5()) {
                        i4 = this.K2;
                        if (i4 != dg2Var.tb) {
                            this.I2 = true;
                            this.J2 = i4;
                        }
                        dg2Var.p4();
                        if (ql9Var.a()) {
                            z = true;
                        }
                        if (dg2Var.W5.s4()) {
                            float M2 = dg2Var.m7 - cn.M(28 - (dg2Var.M ? 2 : 0));
                            if (!ql9Var.p) {
                                M2 -= ql9Var.n;
                            }
                            float f8 = this.r;
                            if (M2 != f8) {
                                this.q = true;
                                this.s = f8;
                                z = true;
                            }
                        }
                        if (dg2Var.Y7 != null) {
                            float f9 = dg2Var.c8;
                            float f10 = this.t;
                            if (f9 != f10 && f10 != 0.0f) {
                                this.u = f10;
                                z = true;
                            }
                        }
                        qh7Var2 = dg2Var.W5;
                        if ((qh7Var2 == null && qh7Var2.M2) != this.l3 || dg2Var.r2 == null || (staticLayout = this.m3) == null) {
                            return z;
                        }
                        this.n3 = staticLayout;
                        this.o3 = co.update(0, (View) dg2Var, false, this.o3, staticLayout);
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
                    dg2Var.p4();
                    if (ql9Var.a()) {
                    }
                    if (dg2Var.W5.s4()) {
                    }
                    if (dg2Var.Y7 != null) {
                    }
                    qh7Var2 = dg2Var.W5;
                    if ((qh7Var2 == null && qh7Var2.M2) != this.l3) {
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
                qh7Var = dg2Var.W5;
                if (z3 != (qh7Var == null && qh7Var.L0)) {
                }
                if (qh7Var != null) {
                }
                i4 = this.K2;
                if (i4 != dg2Var.tb) {
                }
                dg2Var.p4();
                if (ql9Var.a()) {
                }
                if (dg2Var.W5.s4()) {
                }
                if (dg2Var.Y7 != null) {
                }
                qh7Var2 = dg2Var.W5;
                if ((qh7Var2 == null && qh7Var2.M2) != this.l3) {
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
        if (this.j2 != dg2Var.X3()) {
        }
        if (this.k != dg2Var.n3) {
        }
        if (this.m2 != dg2Var.Yb) {
        }
        f = this.p2;
        if (f != dg2Var.x0) {
        }
        i = this.s2;
        if (i != dg2Var.t0) {
        }
        i2 = this.Y2;
        if (i2 != dg2Var.T1) {
        }
        i3 = this.V2;
        fg2Var = dg2Var.v0;
        if (i3 != (fg2Var == null ? fg2Var.r : 0)) {
        }
        if (this.b3 != (dg2Var.getPrimaryMessageObject() == null && dg2Var.getPrimaryMessageObject().k3)) {
        }
        if (this.T2 != dg2Var.o2()) {
        }
        if (this.d3 != dg2Var.A8) {
        }
        hashSet = this.f3;
        qh7 qh7Var62 = dg2Var.W5;
        if (qh7Var62 != null) {
        }
        if (hashSet != null) {
        }
        if (size == (hashSet2 != null ? 0 : hashSet2.size())) {
        }
        this.h3 = true;
        this.g3 = this.f3;
        z = true;
        z3 = this.i3;
        qh7Var = dg2Var.W5;
        if (z3 != (qh7Var == null && qh7Var.L0)) {
        }
        if (qh7Var != null) {
        }
        i4 = this.K2;
        if (i4 != dg2Var.tb) {
        }
        dg2Var.p4();
        if (ql9Var.a()) {
        }
        if (dg2Var.W5.s4()) {
        }
        if (dg2Var.Y7 != null) {
        }
        qh7Var2 = dg2Var.W5;
        if ((qh7Var2 == null && qh7Var2.M2) != this.l3) {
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
        qh7 qh7Var;
        dg2 dg2Var = this.a;
        boolean a4 = dg2Var.W5.a4();
        qh7 qh7Var2 = dg2Var.W5;
        boolean z3 = true;
        if (!a4) {
            if (!qh7Var2.z4() && !dg2Var.W5.k3()) {
                z3 = false;
            }
            return (z3 ? 4 : 0) | (dg2Var.W5.y4() ? 8 : 0);
        }
        if (!qh7Var2.z4() && !dg2Var.W5.k3()) {
            if (dg2Var.W5.y4()) {
                z2 = true;
                i = 0;
                z = false;
                z3 = false;
            } else if (dg2Var.W5.B4()) {
                qh7 qh7Var3 = dg2Var.W5;
                i = (qh7Var3.r1 || qh7Var3.R4()) ? 0 : 1;
                z = false;
                z2 = false;
            } else {
                i = 0;
                z = false;
                z3 = false;
            }
            qh7Var = dg2Var.W5;
            if (!qh7Var.w1 || qh7.m4(qh7Var.k)) {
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
        qh7Var = dg2Var.W5;
        if (!qh7Var.w1) {
        }
        i = 0;
        z = false;
        z3 = false;
        return i | (!z3 ? 2 : 0) | (z ? 4 : 0) | (z2 ? 8 : 0);
    }

    public final void c() {
        qm1 qm1Var;
        this.w0 = true;
        dg2 dg2Var = this.a;
        ArrayList arrayList = dg2Var.O5;
        rf2 rf2Var = dg2Var.X0;
        this.b = rf2Var.O0;
        this.c = rf2Var.P0;
        this.d = rf2Var.Q0;
        this.e = rf2Var.R0;
        System.arraycopy(rf2Var.a1, 0, this.u0, 0, 4);
        qg7 qg7Var = dg2Var.T6;
        if (qg7Var != null) {
            this.E0.set(qg7Var.getBounds());
        }
        this.F0 = dg2Var.g7;
        qh7 qh7Var = dg2Var.W5;
        this.J0 = qh7Var != null ? qh7Var.C2 : null;
        this.K0 = qh7Var != null ? qh7Var.w2 : 0;
        this.a1 = dg2Var.Ib;
        this.N0 = qh7Var != null ? qh7Var.z2 : null;
        this.f = dg2Var.y3;
        this.g = dg2Var.z3;
        this.f1 = dg2Var.s3;
        this.d1 = dg2Var.Vd;
        this.g1 = qh7Var != null ? qh7Var.N2 : false;
        ArrayList arrayList2 = this.O1;
        arrayList2.clear();
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        this.v = dg2Var.A1;
        this.w = dg2Var.j0;
        this.x = dg2Var.c0;
        this.y = dg2Var.h0;
        this.z = dg2Var.W != null;
        this.A = dg2Var.e0 != null;
        this.J1 = dg2Var.Z1;
        this.F1 = dg2Var.y1;
        this.H1 = dg2Var.z1;
        qh7 qh7Var2 = dg2Var.W5;
        this.N2 = qh7Var2 != null && qh7Var2.D == 27 && (qm1Var = dg2Var.s) != null && qm1Var.d();
        if (dg2Var.v7 != null) {
            this.N = dg2Var.getRepliesCount();
            this.O = dg2Var.D7;
            this.U = dg2Var.v7;
            this.P = dg2Var.y7;
            this.Q = dg2Var.z7;
            this.R = dg2Var.A7;
            this.S = dg2Var.C7;
            this.T = dg2Var.x7;
        }
        this.F = dg2Var.getRepliesCount();
        this.e2 = dg2Var.getMessageObject().k.views;
        this.H = dg2Var.Fa;
        this.f2 = dg2Var.Ca;
        this.B = dg2Var.w6;
        this.f0 = dg2Var.F5;
        this.n1 = dg2Var.O6;
        this.p1 = dg2Var.O4;
        this.V1 = dg2Var.Q3;
        this.W1 = dg2Var.R3;
        this.a2 = dg2Var.a2;
        this.h1 = !dg2Var.ba;
        this.i1 = dg2Var.X9;
        this.l2 = dg2Var.U9;
        this.Y0 = dg2Var.V9;
        this.h2 = dg2Var.Y3();
        this.v2 = dg2Var.getTopMediaOffset();
        this.j2 = dg2Var.X3();
        this.k = dg2Var.n3;
        this.m2 = dg2Var.Yb;
        this.p2 = dg2Var.x0;
        this.s2 = dg2Var.t0;
        this.S1 = dg2Var.Q5;
        StaticLayout[] staticLayoutArr = dg2Var.L9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.A2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        qh7 qh7Var3 = dg2Var.W5;
        this.z2 = qh7Var3 != null && qh7Var3.B5();
        this.D2 = dg2Var.O9;
        int i = dg2Var.tb;
        this.y2 = i;
        this.K2 = i;
        this.F2 = dg2Var.M9;
        this.l1 = dg2Var.getCurrentBackgroundLeft();
        qg7 qg7Var2 = dg2Var.T6;
        if (qg7Var2 != null) {
            this.m1 = qg7Var2.getBounds().right;
        }
        qh7 qh7Var4 = dg2Var.W5;
        this.r2 = qh7Var4 != null ? qh7Var4.y2 : 0.0f;
        this.Q0 = dg2Var.i8;
        this.H2 = dg2Var.Z7;
        this.L2 = dg2Var.j8;
        dg2Var.R.q();
        if (dg2Var.Y7 != null) {
            this.t = dg2Var.d8;
        } else {
            this.t = 0.0f;
        }
        this.P2 = dg2Var.E9;
        this.Q2 = dg2Var.F9;
        fg2 fg2Var = dg2Var.v0;
        this.V2 = fg2Var != null ? fg2Var.r : 0;
        this.b3 = dg2Var.getPrimaryMessageObject() != null && dg2Var.getPrimaryMessageObject().k3;
        this.T2 = dg2Var.o2();
        this.Y2 = dg2Var.T1;
        this.d3 = dg2Var.A8;
        this.f3 = dg2Var.getPrimaryMessageObject() != null ? dg2Var.getPrimaryMessageObject().K0 : null;
        qh7 qh7Var5 = dg2Var.W5;
        this.i3 = qh7Var5 != null && qh7Var5.L0;
        this.l3 = qh7Var5 != null && qh7Var5.M2;
        this.m3 = dg2Var.r2;
    }

    public final void d() {
        dg2 dg2Var = this.a;
        StaticLayout[] staticLayoutArr = dg2Var.L9;
        StaticLayout staticLayout = staticLayoutArr[0];
        StaticLayout[] staticLayoutArr2 = this.A2;
        staticLayoutArr2[0] = staticLayout;
        staticLayoutArr2[1] = staticLayoutArr[1];
        this.z2 = dg2Var.W5.B5();
        this.D2 = dg2Var.O9;
        int i = dg2Var.tb;
        this.y2 = i;
        this.K2 = i;
        this.F2 = dg2Var.M9;
    }

    public final void e() {
        dg2 dg2Var = this.a;
        rf2 rf2Var = dg2Var.X0;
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
                    rf2Var.h0(this.n0, this.o0, f, f2);
                }
            }
        }
        if (this.C0) {
            rf2Var.r0(this.B0);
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
        s1a s1aVar = this.M0;
        if (s1aVar != null) {
            s1aVar.f(dg2Var);
        }
        this.M0 = null;
        this.V0 = null;
        this.W0 = null;
        this.U0 = false;
        this.b1 = false;
        this.c1 = false;
        this.D0 = false;
        this.e1 = null;
        co.release(dg2Var, this.P0);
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
        ql9 ql9Var = dg2Var.R;
        ArrayList arrayList = ql9Var.s;
        ArrayList arrayList2 = ql9Var.t;
        for (int i = 0; i < arrayList2.size(); i++) {
            ((nl9) arrayList2.get(i)).b();
        }
        arrayList2.clear();
        ql9Var.i = false;
        ql9Var.j = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((nl9) arrayList.get(i2)).b = (byte) 0;
        }
        this.n3 = null;
        co.release(dg2Var, this.o3);
    }

    public final void f() {
        float max = Math.max(0.0f, Math.min(1.0f, this.N1));
        this.T1 = (float) Math.pow(1.0f - max, 0.5d);
        this.U1 = (float) Math.pow(max, 0.5d);
    }
}
