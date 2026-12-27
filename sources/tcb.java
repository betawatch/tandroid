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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tcb(q34 q34Var, int i) {
        this.a = (byte) 13;
        this.b = q34Var;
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
                fdb fdbVar = (fdb) obj;
                fdbVar.m0 = false;
                fdbVar.o0 = false;
                fdbVar.b(fdbVar.d0, fdbVar.e0, fdbVar.f0, fdbVar.g0);
                break;
            case 1:
                ((vcb) obj).invalidateSelf();
                break;
            case 2:
                zcb zcbVar = (zcb) obj;
                ycb ycbVar = zcbVar.L;
                if (ycbVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    b = 9;
                    if (Math.abs(zcbVar.d) <= 1.0E-4f && Math.abs(zcbVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (zcbVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(zcbVar.n, 0, zcbVar.c, 0, zcbVar.h[i2], 0);
                                zcbVar.r[i2] = zcbVar.n[c];
                            }
                            Arrays.sort(zcbVar.s, new c21(zcbVar, b));
                            zcbVar.invalidate();
                        }
                        if (!zcbVar.isAttachedToWindow()) {
                            an.i3(zcbVar.M, 16L);
                            break;
                        }
                    } else {
                        zcbVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = ycbVar.h;
                    zcb zcbVar2 = ycbVar.a;
                    if (!ycbVar.e && (i = ycbVar.c) != 0) {
                        if (ycbVar.l) {
                            zcbVar2.a();
                        } else {
                            int F = g19.F(((xcb) ycbVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                b = 9;
                                zcbVar2.a();
                                int i3 = ycbVar.f - 1;
                                ycbVar.f = i3;
                                z3 = z6;
                                c2 = c4;
                                if (i3 <= 0) {
                                    ycbVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 9;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (ycbVar.f / ycbVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(ycbVar.j * f) > 1.0E-4f || Math.abs(ycbVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = ycbVar.j * f;
                                    Objects.requireNonNull(zcbVar2);
                                    zcb.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    zcb.d(fArr2, fArr, fArr);
                                    zcb.b(0.0f, 1.0f, ycbVar.k * f * 0.96f, fArr2);
                                    zcb.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = ycbVar.i;
                                float[] fArr4 = zcbVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = kl4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                zcb.e(fArr5);
                                zcb.c(fArr5, fArr6, fArr7);
                                zcb.e(fArr7);
                                zcb.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i5 = ycbVar.f - 1;
                                ycbVar.f = i5;
                                z3 = z7;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(ycbVar.i, 0, zcbVar2.c, 0, 16);
                                    zcbVar2.d = 0.0f;
                                    zcbVar2.e = 0.0f;
                                    ycbVar.b();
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
                if (zcbVar.K == null ? z2 : z) {
                }
                if (!zcbVar.isAttachedToWindow()) {
                }
                break;
            case 3:
                ((adb) obj).invalidate();
                break;
            case 4:
                ((edb) obj).invalidateSelf();
                break;
            case 5:
                ceb cebVar = (ceb) obj;
                tcb tcbVar = cebVar.t0;
                vg0[] vg0VarArr = cebVar.d;
                if (!vg0VarArr[2 - cebVar.C0].getImageReceiver().B()) {
                    an.r(tcbVar);
                    an.i3(tcbVar, 150L);
                    break;
                } else {
                    idb idbVar = cebVar.f0;
                    if (idbVar != null && idbVar.b == 1 && cebVar.isAttachedToWindow()) {
                        an.r(tcbVar);
                        ValueAnimator valueAnimator = cebVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            cebVar.s0 = null;
                        }
                        int i6 = 1 - cebVar.C0;
                        cebVar.C0 = i6;
                        qj9 x = vg0VarArr[2 - i6].getImageReceiver().x();
                        qj9 x2 = vg0VarArr[cebVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        cebVar.h0.e();
                        int i7 = cebVar.C0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = cebVar.g0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) cebVar.j0.e();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        cebVar.e(i7, stargiftattributebackdrop);
                        cebVar.g(1, (TL_stars.starGiftAttributePattern) cebVar.i0.e(), true);
                        cebVar.a();
                        float f4 = cebVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        cebVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new zdb(cebVar, (byte) 2));
                        cebVar.s0.addListener(new beb(cebVar));
                        cebVar.s0.setDuration(320L);
                        cebVar.s0.setInterpolator(d93.h);
                        cebVar.s0.start();
                        break;
                    }
                }
                break;
            case 6:
                wib wibVar = (wib) obj;
                if (wibVar.Y != null && wibVar.e0 != -1) {
                    wibVar.w1("POSTED_ALIGN");
                    wibVar.Y.a();
                    break;
                }
                break;
            case 7:
                ((k25) obj).setPaused(true);
                break;
            case 8:
                ((mma[]) obj)[0].dismiss();
                break;
            case 9:
                g31.u(((lib) obj).getContext(), qo6.M0(2131744419, null));
                break;
            case 10:
                g31.u(((mib) obj).getContext(), qo6.M0(2131744419, null));
                break;
            case 11:
                elb elbVar = (elb) obj;
                elbVar.q0.a(elbVar.n0.i0, elbVar.o0.isAttachedToWindow());
                break;
            case 12:
                olb olbVar = (olb) obj;
                if (olbVar.isShowing()) {
                    olbVar.A0(true);
                    break;
                }
                break;
            case 13:
                ((q34) obj).q0(0);
                break;
            case 14:
                xlb xlbVar = (xlb) obj;
                if (!xlbVar.x) {
                    xlbVar.H = 0.0f;
                    break;
                }
                break;
            case 15:
                q57.e0(mfe.w0).d(2, null, ((smb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 16:
                ((lob) obj).b();
                break;
            case 17:
                rx3 rx3Var = (rx3) obj;
                rx3Var.c(rx3Var.b);
                rx3Var.c = false;
                break;
            case 18:
                ((btb) obj).run();
                break;
            case 19:
                zv9 zv9Var = (zv9) obj;
                zv9Var.c();
                zv9Var.a(true);
                break;
            case 20:
                ((rob) obj).a(null);
                break;
            case 21:
                ((zpb) obj).J();
                break;
            case 22:
                gqb gqbVar = (gqb) obj;
                ArrayList arrayList = gqbVar.c;
                if (arrayList != null) {
                    gqbVar.a.d1 = arrayList;
                }
                fn8 fn8Var = gqbVar.a;
                long j = gqbVar.b;
                if (fn8Var.f1 != j || fn8Var.d1 != null) {
                    fn8Var.f1 = j;
                    fn8Var.b1();
                    fn8Var.Z0();
                    fn8Var.W0(true);
                    TL_stories.PeerStories peerStories = fn8Var.n0.T0;
                    npb npbVar = fn8Var.w1;
                    if (peerStories != null) {
                        npbVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x3 = npbVar.x(j);
                        if (x3 == null) {
                            x3 = npbVar.y(j);
                        } else {
                            z4 = false;
                        }
                        npbVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 23:
                ((mj6) obj).e(true);
                break;
            case 24:
                ((mrb) obj).requestLayout();
                break;
            case 25:
                nsb nsbVar = (nsb) obj;
                ns5 ns5Var = nsbVar.c;
                if (ns5Var != null) {
                    ns5Var.f(true);
                    nsbVar.c = null;
                }
                nsbVar.b(false);
                break;
            case 26:
                lsb lsbVar = (lsb) obj;
                if (lsbVar.w) {
                    lsbVar.I = true;
                    lsbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    lsbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    lsbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    lsbVar.invalidate();
                    break;
                }
                break;
            case 27:
                z71 z71Var = (z71) obj;
                if (z71Var != null) {
                    z71Var.setLoading(false);
                    break;
                }
                break;
            case 28:
                ((mtb) ((fla) obj).n).fullScroll(e38.N1);
                break;
            default:
                kvb kvbVar = (kvb) obj;
                kvbVar.b0.onTouchEvent(an.S());
                kvbVar.a0.P(an.S());
                break;
        }
    }

    public /* synthetic */ tcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
