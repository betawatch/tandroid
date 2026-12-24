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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class adb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ adb(v34 v34Var, int i) {
        this.a = (byte) 13;
        this.b = v34Var;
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
                ldb ldbVar = (ldb) obj;
                ldbVar.m0 = false;
                ldbVar.o0 = false;
                ldbVar.b(ldbVar.d0, ldbVar.e0, ldbVar.f0, ldbVar.g0);
                break;
            case 1:
                ((cdb) obj).invalidateSelf();
                break;
            case 2:
                fdb fdbVar = (fdb) obj;
                edb edbVar = fdbVar.L;
                if (edbVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    b = 8;
                    if (Math.abs(fdbVar.d) <= 1.0E-4f && Math.abs(fdbVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (fdbVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(fdbVar.n, 0, fdbVar.c, 0, fdbVar.h[i2], 0);
                                fdbVar.r[i2] = fdbVar.n[c];
                            }
                            Arrays.sort(fdbVar.s, new i21(fdbVar, b));
                            fdbVar.invalidate();
                        }
                        if (!fdbVar.isAttachedToWindow()) {
                            cn.h3(fdbVar.M, 16L);
                            break;
                        }
                    } else {
                        fdbVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = edbVar.h;
                    fdb fdbVar2 = edbVar.a;
                    if (!edbVar.e && (i = edbVar.c) != 0) {
                        if (edbVar.l) {
                            fdbVar2.a();
                        } else {
                            int F = j19.F(((ddb) edbVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                b = 8;
                                fdbVar2.a();
                                int i3 = edbVar.f - 1;
                                edbVar.f = i3;
                                z3 = z6;
                                c2 = c4;
                                if (i3 <= 0) {
                                    edbVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 8;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (edbVar.f / edbVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(edbVar.j * f) > 1.0E-4f || Math.abs(edbVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = edbVar.j * f;
                                    Objects.requireNonNull(fdbVar2);
                                    fdb.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    fdb.d(fArr2, fArr, fArr);
                                    fdb.b(0.0f, 1.0f, edbVar.k * f * 0.96f, fArr2);
                                    fdb.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = edbVar.i;
                                float[] fArr4 = fdbVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = rl4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                fdb.e(fArr5);
                                fdb.c(fArr5, fArr6, fArr7);
                                fdb.e(fArr7);
                                fdb.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i5 = edbVar.f - 1;
                                edbVar.f = i5;
                                z3 = z7;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(edbVar.i, 0, fdbVar2.c, 0, 16);
                                    fdbVar2.d = 0.0f;
                                    fdbVar2.e = 0.0f;
                                    edbVar.b();
                                    z3 = z7;
                                    c2 = c5;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z3 = true;
                    b = 8;
                }
                z = z3;
                z2 = z3;
                c = c2;
                if (fdbVar.K == null ? z2 : z) {
                }
                if (!fdbVar.isAttachedToWindow()) {
                }
                break;
            case 3:
                ((gdb) obj).invalidate();
                break;
            case 4:
                ((kdb) obj).invalidateSelf();
                break;
            case 5:
                ieb iebVar = (ieb) obj;
                adb adbVar = iebVar.t0;
                yg0[] yg0VarArr = iebVar.d;
                if (!yg0VarArr[2 - iebVar.C0].getImageReceiver().B()) {
                    cn.r(adbVar);
                    cn.h3(adbVar, 150L);
                    break;
                } else {
                    odb odbVar = iebVar.f0;
                    if (odbVar != null && odbVar.b == 1 && iebVar.isAttachedToWindow()) {
                        cn.r(adbVar);
                        ValueAnimator valueAnimator = iebVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            iebVar.s0 = null;
                        }
                        int i6 = 1 - iebVar.C0;
                        iebVar.C0 = i6;
                        vj9 x = yg0VarArr[2 - i6].getImageReceiver().x();
                        vj9 x2 = yg0VarArr[iebVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        iebVar.h0.e();
                        int i7 = iebVar.C0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = iebVar.g0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) iebVar.j0.e();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        iebVar.e(i7, stargiftattributebackdrop);
                        iebVar.g(1, (TL_stars.starGiftAttributePattern) iebVar.i0.e(), true);
                        iebVar.a();
                        float f4 = iebVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        iebVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new feb(iebVar, (byte) 2));
                        iebVar.s0.addListener(new heb(iebVar));
                        iebVar.s0.setDuration(320L);
                        iebVar.s0.setInterpolator(m93.h);
                        iebVar.s0.start();
                        break;
                    }
                }
                break;
            case 6:
                djb djbVar = (djb) obj;
                if (djbVar.Y != null && djbVar.e0 != -1) {
                    djbVar.w1("POSTED_ALIGN");
                    djbVar.Y.a();
                    break;
                }
                break;
            case 7:
                ((q25) obj).setPaused(true);
                break;
            case 8:
                ((uma[]) obj)[0].dismiss();
                break;
            case 9:
                m31.u(((sib) obj).getContext(), xo6.M0(2131744416, null));
                break;
            case 10:
                m31.u(((tib) obj).getContext(), xo6.M0(2131744416, null));
                break;
            case 11:
                llb llbVar = (llb) obj;
                llbVar.q0.a(llbVar.n0.i0, llbVar.o0.isAttachedToWindow());
                break;
            case 12:
                vlb vlbVar = (vlb) obj;
                if (vlbVar.isShowing()) {
                    vlbVar.A0(true);
                    break;
                }
                break;
            case 13:
                ((v34) obj).q0(0);
                break;
            case 14:
                emb embVar = (emb) obj;
                if (!embVar.x) {
                    embVar.H = 0.0f;
                    break;
                }
                break;
            case 15:
                x57.e0(hwc.w0).d(2, null, ((zmb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 16:
                ((sob) obj).b();
                break;
            case 17:
                xx3 xx3Var = (xx3) obj;
                xx3Var.c(xx3Var.b);
                xx3Var.c = false;
                break;
            case 18:
                ((itb) obj).run();
                break;
            case 19:
                ew9 ew9Var = (ew9) obj;
                ew9Var.c();
                ew9Var.a(true);
                break;
            case 20:
                ((yob) obj).a(null);
                break;
            case 21:
                ((gqb) obj).J();
                break;
            case 22:
                nqb nqbVar = (nqb) obj;
                ArrayList arrayList = nqbVar.c;
                if (arrayList != null) {
                    nqbVar.a.d1 = arrayList;
                }
                jn8 jn8Var = nqbVar.a;
                long j = nqbVar.b;
                if (jn8Var.f1 != j || jn8Var.d1 != null) {
                    jn8Var.f1 = j;
                    jn8Var.b1();
                    jn8Var.Z0();
                    jn8Var.W0(true);
                    TL_stories.PeerStories peerStories = jn8Var.n0.T0;
                    upb upbVar = jn8Var.w1;
                    if (peerStories != null) {
                        upbVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x3 = upbVar.x(j);
                        if (x3 == null) {
                            x3 = upbVar.y(j);
                        } else {
                            z4 = false;
                        }
                        upbVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 23:
                ((sj6) obj).e(true);
                break;
            case 24:
                ((trb) obj).requestLayout();
                break;
            case 25:
                tsb tsbVar = (tsb) obj;
                ws5 ws5Var = tsbVar.c;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    tsbVar.c = null;
                }
                tsbVar.b(false);
                break;
            case 26:
                rsb rsbVar = (rsb) obj;
                if (rsbVar.w) {
                    rsbVar.I = true;
                    rsbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    rsbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    rsbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    rsbVar.invalidate();
                    break;
                }
                break;
            case 27:
                f81 f81Var = (f81) obj;
                if (f81Var != null) {
                    f81Var.setLoading(false);
                    break;
                }
                break;
            case 28:
                ((ttb) ((nla) obj).n).fullScroll(j38.N1);
                break;
            default:
                rvb rvbVar = (rvb) obj;
                rvbVar.b0.onTouchEvent(cn.S());
                rvbVar.a0.u(cn.S());
                break;
        }
    }

    public /* synthetic */ adb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
