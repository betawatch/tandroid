// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jva(xy3 xy3Var, int i) {
        this.a = (byte) 15;
        this.b = xy3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x038a A[ADDED_TO_REGION, LOOP:1: B:141:0x038a->B:142:0x038c, LOOP_START, PHI: r9
      0x038a: PHI (r9v1 int) = (r9v0 int), (r9v2 int) binds: [B:140:0x0388, B:142:0x038c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0387  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        int i;
        byte b2 = this.a;
        boolean z4 = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                qqf qqfVar = (qqf) obj;
                y1g y1gVar = ((wzf) qqfVar.d).s0;
                if (y1gVar != null) {
                    wud wudVar = (wud) qqfVar.c;
                    if (y1gVar.B()) {
                        y1gVar.e0(y1gVar.w(wudVar));
                        break;
                    }
                }
                break;
            case 1:
                k49 k49Var = (k49) obj;
                y1g y1gVar2 = ((wzf) k49Var.c).s0;
                if (y1gVar2 != null) {
                    y1gVar2.d0((wud) k49Var.b);
                    break;
                }
                break;
            case 2:
                axa axaVar = (axa) obj;
                axaVar.m0 = false;
                axaVar.o0 = false;
                axaVar.b(axaVar.d0, axaVar.e0, axaVar.f0, axaVar.g0);
                break;
            case 3:
                ((rwa) obj).invalidateSelf();
                break;
            case 4:
                uwa uwaVar = (uwa) obj;
                twa twaVar = uwaVar.L;
                if (twaVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    b = 9;
                    if (Math.abs(uwaVar.d) <= 1.0E-4f && Math.abs(uwaVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (uwaVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(uwaVar.n, 0, uwaVar.c, 0, uwaVar.h[i2], 0);
                                uwaVar.r[i2] = uwaVar.n[c];
                            }
                            Arrays.sort(uwaVar.s, new q01(uwaVar, b));
                            uwaVar.invalidate();
                        }
                        if (!uwaVar.isAttachedToWindow()) {
                            pm.i3(uwaVar.M, 16L);
                            break;
                        }
                    } else {
                        uwaVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = twaVar.h;
                    uwa uwaVar2 = twaVar.a;
                    if (!twaVar.e && (i = twaVar.c) != 0) {
                        if (twaVar.l) {
                            uwaVar2.a();
                        } else {
                            int F = qp8.F(((swa) twaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                b = 9;
                                uwaVar2.a();
                                int i3 = twaVar.f - 1;
                                twaVar.f = i3;
                                z3 = z6;
                                c2 = c4;
                                if (i3 <= 0) {
                                    twaVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 9;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (twaVar.f / twaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(twaVar.j * f) > 1.0E-4f || Math.abs(twaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = twaVar.j * f;
                                    Objects.requireNonNull(uwaVar2);
                                    uwa.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    uwa.d(fArr2, fArr, fArr);
                                    uwa.b(0.0f, 1.0f, twaVar.k * f * 0.96f, fArr2);
                                    uwa.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = twaVar.i;
                                float[] fArr4 = uwaVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = of4.A(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                uwa.e(fArr5);
                                uwa.c(fArr5, fArr6, fArr7);
                                uwa.e(fArr7);
                                uwa.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i5 = twaVar.f - 1;
                                twaVar.f = i5;
                                z3 = z7;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(twaVar.i, 0, uwaVar2.c, 0, 16);
                                    uwaVar2.d = 0.0f;
                                    uwaVar2.e = 0.0f;
                                    twaVar.b();
                                    z3 = z7;
                                    c2 = c5;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z3 = true;
                    b = 9;
                }
                z = z3;
                z2 = z3;
                c = c2;
                if (uwaVar.K == null ? z2 : z) {
                }
                if (!uwaVar.isAttachedToWindow()) {
                }
                break;
            case 5:
                ((vwa) obj).invalidate();
                break;
            case 6:
                ((zwa) obj).invalidateSelf();
                break;
            case 7:
                vxa vxaVar = (vxa) obj;
                jva jvaVar = vxaVar.t0;
                wf0[] wf0VarArr = vxaVar.d;
                if (!wf0VarArr[2 - vxaVar.C0].getImageReceiver().B()) {
                    pm.r(jvaVar);
                    pm.i3(jvaVar, 150L);
                    break;
                } else {
                    cxa cxaVar = vxaVar.f0;
                    if (cxaVar != null && cxaVar.b == 1 && vxaVar.isAttachedToWindow()) {
                        pm.r(jvaVar);
                        ValueAnimator valueAnimator = vxaVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            vxaVar.s0 = null;
                        }
                        int i6 = 1 - vxaVar.C0;
                        vxaVar.C0 = i6;
                        a79 x = wf0VarArr[2 - i6].getImageReceiver().x();
                        a79 x2 = wf0VarArr[vxaVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        vxaVar.h0.e();
                        int i7 = vxaVar.C0 + 1;
                        twc[] twcVarArr = vxaVar.g0;
                        twc twcVar = (twc) vxaVar.j0.e();
                        twcVarArr[i7] = twcVar;
                        vxaVar.e(i7, twcVar);
                        vxaVar.g(1, (zwc) vxaVar.i0.e(), true);
                        vxaVar.a();
                        float f4 = vxaVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        vxaVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new sxa(vxaVar, (byte) 2));
                        vxaVar.s0.addListener(new uxa(vxaVar));
                        vxaVar.s0.setDuration(320L);
                        vxaVar.s0.setInterpolator(t43.h);
                        vxaVar.s0.start();
                        break;
                    }
                }
                break;
            case 8:
                n2b n2bVar = (n2b) obj;
                if (n2bVar.Y != null && n2bVar.e0 != -1) {
                    n2bVar.w1("POSTED_ALIGN");
                    n2bVar.Y.a();
                    break;
                }
                break;
            case 9:
                ((vv4) obj).setPaused(true);
                break;
            case 10:
                ((c8a[]) obj)[0].dismiss();
                break;
            case 11:
                j4h.u(((c2b) obj).getContext(), rf6.M0(2131744384, null));
                break;
            case 12:
                j4h.u(((d2b) obj).getContext(), rf6.M0(2131744384, null));
                break;
            case 13:
                t4b t4bVar = (t4b) obj;
                t4bVar.q0.a(t4bVar.n0.i0, t4bVar.o0.isAttachedToWindow());
                break;
            case 14:
                z4b z4bVar = (z4b) obj;
                if (z4bVar.isShowing()) {
                    z4bVar.z0(true);
                    break;
                }
                break;
            case 15:
                ((xy3) obj).q0(0);
                break;
            case 16:
                i5b i5bVar = (i5b) obj;
                if (!i5bVar.x) {
                    i5bVar.H = 0.0f;
                    break;
                }
                break;
            case 17:
                cw6.e0(zhf.w0).d(2, null, ((c6b) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 18:
                ((s7b) obj).b();
                break;
            case 19:
                at3 at3Var = (at3) obj;
                at3Var.c(at3Var.b);
                at3Var.c = false;
                break;
            case 20:
                ((ecb) obj).run();
                break;
            case 21:
                zi9 zi9Var = (zi9) obj;
                zi9Var.c();
                zi9Var.a(true);
                break;
            case 22:
                ((z7b) obj).a(null);
                break;
            case 23:
                ((o5b) obj).J();
                break;
            case 24:
                l9b l9bVar = (l9b) obj;
                ArrayList arrayList = l9bVar.c;
                if (arrayList != null) {
                    l9bVar.a.d1 = arrayList;
                }
                xb8 xb8Var = l9bVar.a;
                long j = l9bVar.b;
                if (xb8Var.f1 != j || xb8Var.d1 != null) {
                    xb8Var.f1 = j;
                    xb8Var.b1();
                    xb8Var.Z0();
                    xb8Var.W0(true);
                    qnc qncVar = xb8Var.n0.T0;
                    t8b t8bVar = xb8Var.w1;
                    if (qncVar != null) {
                        t8bVar.U(qncVar, true);
                        break;
                    } else {
                        qnc x3 = t8bVar.x(j);
                        if (x3 == null) {
                            x3 = t8bVar.y(j);
                        } else {
                            z4 = false;
                        }
                        t8bVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 25:
                ((x96) obj).e(true);
                break;
            case 26:
                ((tab) obj).requestLayout();
                break;
            case 27:
                tbb tbbVar = (tbb) obj;
                wj5 wj5Var = tbbVar.c;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    tbbVar.c = null;
                }
                tbbVar.b(false);
                break;
            case 28:
                rbb rbbVar = (rbb) obj;
                if (rbbVar.w) {
                    rbbVar.I = true;
                    rbbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    rbbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    rbbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    rbbVar.invalidate();
                    break;
                }
                break;
            default:
                k61 k61Var = (k61) obj;
                if (k61Var != null) {
                    k61Var.setLoading(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jva(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
