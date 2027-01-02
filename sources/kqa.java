// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kqa(kx3 kx3Var, int i) {
        this.a = (byte) 14;
        this.b = kx3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0395  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        int i2;
        byte b = this.a;
        byte b2 = 4;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                u38 u38Var = (u38) obj;
                u1g u1gVar = ((szf) u38Var.c).s0;
                if (u1gVar != null) {
                    u1gVar.d0((bvd) u38Var.b);
                    break;
                }
                break;
            case 1:
                dsa dsaVar = (dsa) obj;
                dsaVar.m0 = false;
                dsaVar.o0 = false;
                dsaVar.b(dsaVar.d0, dsaVar.e0, dsaVar.f0, dsaVar.g0);
                break;
            case 2:
                ((ura) obj).invalidateSelf();
                break;
            case 3:
                xra xraVar = (xra) obj;
                wra wraVar = xraVar.L;
                if (wraVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    i = 6;
                    if (Math.abs(xraVar.d) <= 1.0E-4f && Math.abs(xraVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (xraVar.K == null ? z2 : z) {
                            int i3 = i;
                            for (int i4 = 0; i4 < i3; i4++) {
                                Matrix.multiplyMV(xraVar.n, 0, xraVar.c, 0, xraVar.h[i4], 0);
                                xraVar.r[i4] = xraVar.n[c];
                            }
                            Arrays.sort(xraVar.s, new l01(xraVar, (byte) 9));
                            xraVar.invalidate();
                        }
                        if (!xraVar.isAttachedToWindow()) {
                            pm.i3(xraVar.M, 16L);
                            break;
                        }
                    } else {
                        xraVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = wraVar.h;
                    xra xraVar2 = wraVar.a;
                    if (!wraVar.e && (i2 = wraVar.c) != 0) {
                        if (wraVar.l) {
                            xraVar2.a();
                        } else {
                            int F = qm8.F(((vra) wraVar.b.get(i2 - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                i = 6;
                                xraVar2.a();
                                int i5 = wraVar.f - 1;
                                wraVar.f = i5;
                                z3 = z6;
                                c2 = c4;
                                if (i5 <= 0) {
                                    wraVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                i = 6;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (wraVar.f / wraVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(wraVar.j * f) > 1.0E-4f || Math.abs(wraVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = wraVar.j * f;
                                    Objects.requireNonNull(xraVar2);
                                    xra.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    xra.d(fArr2, fArr, fArr);
                                    xra.b(0.0f, 1.0f, wraVar.k * f * 0.96f, fArr2);
                                    xra.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = wraVar.i;
                                float[] fArr4 = xraVar2.c;
                                int i6 = 0;
                                while (i6 < 16) {
                                    float f3 = fArr[i6];
                                    fArr4[i6] = vd4.A(fArr3[i6], f3, pow, f3);
                                    i6++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                xra.e(fArr5);
                                xra.c(fArr5, fArr6, fArr7);
                                xra.e(fArr7);
                                xra.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i7 = wraVar.f - 1;
                                wraVar.f = i7;
                                z3 = z7;
                                c2 = c5;
                                if (i7 <= 0) {
                                    System.arraycopy(wraVar.i, 0, xraVar2.c, 0, 16);
                                    xraVar2.d = 0.0f;
                                    xraVar2.e = 0.0f;
                                    wraVar.b();
                                    z3 = z7;
                                    c2 = c5;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z3 = true;
                    i = 6;
                }
                z = z3;
                z2 = z3;
                c = c2;
                if (xraVar.K == null ? z2 : z) {
                }
                if (!xraVar.isAttachedToWindow()) {
                }
                break;
            case 4:
                ((yra) obj).invalidate();
                break;
            case 5:
                ((csa) obj).invalidateSelf();
                break;
            case 6:
                xsa xsaVar = (xsa) obj;
                kqa kqaVar = xsaVar.t0;
                vf0[] vf0VarArr = xsaVar.d;
                if (!vf0VarArr[2 - xsaVar.C0].getImageReceiver().B()) {
                    pm.r(kqaVar);
                    pm.i3(kqaVar, 150L);
                    break;
                } else {
                    fsa fsaVar = xsaVar.f0;
                    if (fsaVar != null && fsaVar.b == 1 && xsaVar.isAttachedToWindow()) {
                        pm.r(kqaVar);
                        ValueAnimator valueAnimator = xsaVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            xsaVar.s0 = null;
                        }
                        int i8 = 1 - xsaVar.C0;
                        xsaVar.C0 = i8;
                        n39 x = vf0VarArr[2 - i8].getImageReceiver().x();
                        n39 x2 = vf0VarArr[xsaVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        xsaVar.h0.e();
                        int i9 = xsaVar.C0 + 1;
                        qwc[] qwcVarArr = xsaVar.g0;
                        qwc qwcVar = (qwc) xsaVar.j0.e();
                        qwcVarArr[i9] = qwcVar;
                        xsaVar.e(i9, qwcVar);
                        xsaVar.g(1, (wwc) xsaVar.i0.e(), true);
                        xsaVar.a();
                        float f4 = xsaVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        xsaVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new vsa(xsaVar, (byte) 2));
                        xsaVar.s0.addListener(new wsa(xsaVar, b2));
                        xsaVar.s0.setDuration(320L);
                        xsaVar.s0.setInterpolator(q33.h);
                        xsaVar.s0.start();
                        break;
                    }
                }
                break;
            case 7:
                oxa oxaVar = (oxa) obj;
                if (oxaVar.Y != null && oxaVar.e0 != -1) {
                    oxaVar.w1("POSTED_ALIGN");
                    oxaVar.Y.a();
                    break;
                }
                break;
            case 8:
                ((bu4) obj).setPaused(true);
                break;
            case 9:
                ((q3a[]) obj)[0].dismiss();
                break;
            case 10:
                i4h.u(((dxa) obj).getContext(), md6.M0(2131744380, null));
                break;
            case 11:
                i4h.u(((exa) obj).getContext(), md6.M0(2131744380, null));
                break;
            case 12:
                tza tzaVar = (tza) obj;
                tzaVar.q0.a(tzaVar.n0.i0, tzaVar.o0.isAttachedToWindow());
                break;
            case 13:
                zza zzaVar = (zza) obj;
                if (zzaVar.isShowing()) {
                    zzaVar.A0(true);
                    break;
                }
                break;
            case 14:
                ((kx3) obj).q0(0);
                break;
            case 15:
                i0b i0bVar = (i0b) obj;
                if (!i0bVar.x) {
                    i0bVar.H = 0.0f;
                    break;
                }
                break;
            case 16:
                ut6.e0(yhf.w0).d(2, null, ((c1b) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 17:
                ((n2b) obj).b();
                break;
            case 18:
                rr3 rr3Var = (rr3) obj;
                rr3Var.c(rr3Var.b);
                rr3Var.c = false;
                break;
            case 19:
                ((v6b) obj).run();
                break;
            case 20:
                ef9 ef9Var = (ef9) obj;
                ef9Var.c();
                ef9Var.a(true);
                break;
            case 21:
                ((u2b) obj).a(null);
                break;
            case 22:
                ((o0b) obj).J();
                break;
            case 23:
                g4b g4bVar = (g4b) obj;
                ArrayList arrayList = g4bVar.c;
                if (arrayList != null) {
                    g4bVar.a.d1 = arrayList;
                }
                f98 f98Var = g4bVar.a;
                long j = g4bVar.b;
                if (f98Var.f1 != j || f98Var.d1 != null) {
                    f98Var.f1 = j;
                    f98Var.b1();
                    f98Var.Z0();
                    f98Var.W0(true);
                    nmc nmcVar = f98Var.n0.T0;
                    o3b o3bVar = f98Var.w1;
                    if (nmcVar != null) {
                        o3bVar.U(nmcVar, true);
                        break;
                    } else {
                        nmc x3 = o3bVar.x(j);
                        if (x3 == null) {
                            x3 = o3bVar.y(j);
                        } else {
                            z4 = false;
                        }
                        o3bVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 24:
                ((u76) obj).f(true);
                break;
            case 25:
                ((m5b) obj).requestLayout();
                break;
            case 26:
                k6b k6bVar = (k6b) obj;
                yh5 yh5Var = k6bVar.c;
                if (yh5Var != null) {
                    yh5Var.f(true);
                    k6bVar.c = null;
                }
                k6bVar.b(false);
                break;
            case 27:
                i6b i6bVar = (i6b) obj;
                if (i6bVar.w) {
                    i6bVar.I = true;
                    i6bVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    i6bVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    i6bVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    i6bVar.invalidate();
                    break;
                }
                break;
            case 28:
                e61 e61Var = (e61) obj;
                if (e61Var != null) {
                    e61Var.setLoading(false);
                    break;
                }
                break;
            default:
                ((g7b) ((l2a) obj).n).fullScroll(jq7.N1);
                break;
        }
    }

    public /* synthetic */ kqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
