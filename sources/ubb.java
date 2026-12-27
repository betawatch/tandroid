// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ubb(p34 p34Var, int i) {
        this.a = (byte) 13;
        this.b = p34Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ab A[ADDED_TO_REGION, LOOP:1: B:145:0x03ab->B:146:0x03ad, LOOP_START, PHI: r9
      0x03ab: PHI (r9v1 int) = (r9v0 int), (r9v2 int) binds: [B:144:0x03a9, B:146:0x03ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a8  */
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
                gcb gcbVar = (gcb) obj;
                gcbVar.m0 = false;
                gcbVar.o0 = false;
                gcbVar.b(gcbVar.d0, gcbVar.e0, gcbVar.f0, gcbVar.g0);
                break;
            case 1:
                ((wbb) obj).invalidateSelf();
                break;
            case 2:
                acb acbVar = (acb) obj;
                zbb zbbVar = acbVar.L;
                if (zbbVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    b = 9;
                    if (Math.abs(acbVar.d) <= 1.0E-4f && Math.abs(acbVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (acbVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(acbVar.n, 0, acbVar.c, 0, acbVar.h[i2], 0);
                                acbVar.r[i2] = acbVar.n[c];
                            }
                            Arrays.sort(acbVar.s, new b21(acbVar, b));
                            acbVar.invalidate();
                        }
                        if (!acbVar.isAttachedToWindow()) {
                            an.i3(acbVar.M, 16L);
                            break;
                        }
                    } else {
                        acbVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = zbbVar.h;
                    acb acbVar2 = zbbVar.a;
                    if (!zbbVar.e && (i = zbbVar.c) != 0) {
                        if (zbbVar.l) {
                            acbVar2.a();
                        } else {
                            int F = g09.F(((ybb) zbbVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                b = 9;
                                acbVar2.a();
                                int i3 = zbbVar.f - 1;
                                zbbVar.f = i3;
                                z3 = z6;
                                c2 = c4;
                                if (i3 <= 0) {
                                    zbbVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 9;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (zbbVar.f / zbbVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(zbbVar.j * f) > 1.0E-4f || Math.abs(zbbVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = zbbVar.j * f;
                                    Objects.requireNonNull(acbVar2);
                                    acb.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    acb.d(fArr2, fArr, fArr);
                                    acb.b(0.0f, 1.0f, zbbVar.k * f * 0.96f, fArr2);
                                    acb.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = zbbVar.i;
                                float[] fArr4 = acbVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = jl4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                acb.e(fArr5);
                                acb.c(fArr5, fArr6, fArr7);
                                acb.e(fArr7);
                                acb.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i5 = zbbVar.f - 1;
                                zbbVar.f = i5;
                                z3 = z7;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(zbbVar.i, 0, acbVar2.c, 0, 16);
                                    acbVar2.d = 0.0f;
                                    acbVar2.e = 0.0f;
                                    zbbVar.b();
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
                if (acbVar.K == null ? z2 : z) {
                }
                if (!acbVar.isAttachedToWindow()) {
                }
                break;
            case 3:
                ((bcb) obj).invalidate();
                break;
            case 4:
                ((fcb) obj).invalidateSelf();
                break;
            case 5:
                ddb ddbVar = (ddb) obj;
                ubb ubbVar = ddbVar.t0;
                vg0[] vg0VarArr = ddbVar.d;
                if (!vg0VarArr[2 - ddbVar.C0].getImageReceiver().B()) {
                    an.r(ubbVar);
                    an.i3(ubbVar, 150L);
                    break;
                } else {
                    jcb jcbVar = ddbVar.f0;
                    if (jcbVar != null && jcbVar.b == 1 && ddbVar.isAttachedToWindow()) {
                        an.r(ubbVar);
                        ValueAnimator valueAnimator = ddbVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ddbVar.s0 = null;
                        }
                        int i6 = 1 - ddbVar.C0;
                        ddbVar.C0 = i6;
                        qi9 x = vg0VarArr[2 - i6].getImageReceiver().x();
                        qi9 x2 = vg0VarArr[ddbVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        ddbVar.h0.e();
                        int i7 = ddbVar.C0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = ddbVar.g0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ddbVar.j0.e();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        ddbVar.e(i7, stargiftattributebackdrop);
                        ddbVar.g(1, (TL_stars.starGiftAttributePattern) ddbVar.i0.e(), true);
                        ddbVar.a();
                        float f4 = ddbVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        ddbVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new adb(ddbVar, (byte) 2));
                        ddbVar.s0.addListener(new cdb(ddbVar));
                        ddbVar.s0.setDuration(320L);
                        ddbVar.s0.setInterpolator(c93.h);
                        ddbVar.s0.start();
                        break;
                    }
                }
                break;
            case 6:
                xhb xhbVar = (xhb) obj;
                if (xhbVar.Y != null && xhbVar.e0 != -1) {
                    xhbVar.w1("POSTED_ALIGN");
                    xhbVar.Y.a();
                    break;
                }
                break;
            case 7:
                ((j25) obj).setPaused(true);
                break;
            case 8:
                ((mla[]) obj)[0].dismiss();
                break;
            case 9:
                f31.u(((mhb) obj).getContext(), oo6.M0(2131744419, null));
                break;
            case 10:
                f31.u(((nhb) obj).getContext(), oo6.M0(2131744419, null));
                break;
            case 11:
                fkb fkbVar = (fkb) obj;
                fkbVar.q0.a(fkbVar.n0.i0, fkbVar.o0.isAttachedToWindow());
                break;
            case 12:
                pkb pkbVar = (pkb) obj;
                if (pkbVar.isShowing()) {
                    pkbVar.A0(true);
                    break;
                }
                break;
            case 13:
                ((p34) obj).q0(0);
                break;
            case 14:
                ykb ykbVar = (ykb) obj;
                if (!ykbVar.x) {
                    ykbVar.H = 0.0f;
                    break;
                }
                break;
            case 15:
                c57.e0(aee.w0).d(2, null, ((tlb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 16:
                ((mnb) obj).b();
                break;
            case 17:
                qx3 qx3Var = (qx3) obj;
                qx3Var.c(qx3Var.b);
                qx3Var.c = false;
                break;
            case 18:
                ((csb) obj).run();
                break;
            case 19:
                av9 av9Var = (av9) obj;
                av9Var.c();
                av9Var.a(true);
                break;
            case 20:
                ((snb) obj).a(null);
                break;
            case 21:
                ((apb) obj).J();
                break;
            case 22:
                hpb hpbVar = (hpb) obj;
                ArrayList arrayList = hpbVar.c;
                if (arrayList != null) {
                    hpbVar.a.d1 = arrayList;
                }
                fm8 fm8Var = hpbVar.a;
                long j = hpbVar.b;
                if (fm8Var.f1 != j || fm8Var.d1 != null) {
                    fm8Var.f1 = j;
                    fm8Var.b1();
                    fm8Var.Z0();
                    fm8Var.W0(true);
                    TL_stories.PeerStories peerStories = fm8Var.n0.T0;
                    nob nobVar = fm8Var.w1;
                    if (peerStories != null) {
                        nobVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x3 = nobVar.x(j);
                        if (x3 == null) {
                            x3 = nobVar.y(j);
                        } else {
                            z4 = false;
                        }
                        nobVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 23:
                ((kj6) obj).e(true);
                break;
            case 24:
                ((nqb) obj).requestLayout();
                break;
            case 25:
                orb orbVar = (orb) obj;
                ls5 ls5Var = orbVar.c;
                if (ls5Var != null) {
                    ls5Var.f(true);
                    orbVar.c = null;
                }
                orbVar.b(false);
                break;
            case 26:
                mrb mrbVar = (mrb) obj;
                if (mrbVar.w) {
                    mrbVar.I = true;
                    mrbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    mrbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mrbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mrbVar.invalidate();
                    break;
                }
                break;
            case 27:
                y71 y71Var = (y71) obj;
                if (y71Var != null) {
                    y71Var.setLoading(false);
                    break;
                }
                break;
            case 28:
                ((nsb) ((fka) obj).n).fullScroll(q28.N1);
                break;
            default:
                mub mubVar = (mub) obj;
                mubVar.b0.onTouchEvent(an.S());
                mubVar.a0.P(an.S());
                break;
        }
    }

    public /* synthetic */ ubb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
