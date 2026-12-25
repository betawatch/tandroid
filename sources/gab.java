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
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gab(t34 t34Var, int i) {
        this.a = (byte) 15;
        this.b = t34Var;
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
                gcd gcdVar = (gcd) obj;
                dfd dfdVar = gcdVar.c.s0;
                if (dfdVar != null) {
                    TL_wallet.nftItem nftitem = gcdVar.b;
                    if (dfdVar.B()) {
                        dfdVar.e0(dfdVar.w(nftitem));
                        break;
                    }
                }
                break;
            case 1:
                hcd hcdVar = (hcd) obj;
                dfd dfdVar2 = hcdVar.b.s0;
                if (dfdVar2 != null) {
                    dfdVar2.d0(hcdVar.a);
                    break;
                }
                break;
            case 2:
                mcb mcbVar = (mcb) obj;
                mcbVar.m0 = false;
                mcbVar.o0 = false;
                mcbVar.b(mcbVar.d0, mcbVar.e0, mcbVar.f0, mcbVar.g0);
                break;
            case 3:
                ((dcb) obj).invalidateSelf();
                break;
            case 4:
                gcb gcbVar = (gcb) obj;
                fcb fcbVar = gcbVar.L;
                if (fcbVar == null) {
                    char c3 = 2;
                    boolean z5 = true;
                    b = 9;
                    if (Math.abs(gcbVar.d) <= 1.0E-4f && Math.abs(gcbVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c3;
                        if (gcbVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(gcbVar.n, 0, gcbVar.c, 0, gcbVar.h[i2], 0);
                                gcbVar.r[i2] = gcbVar.n[c];
                            }
                            Arrays.sort(gcbVar.s, new g21(gcbVar, b));
                            gcbVar.invalidate();
                        }
                        if (!gcbVar.isAttachedToWindow()) {
                            cn.h3(gcbVar.M, 16L);
                            break;
                        }
                    } else {
                        gcbVar.a();
                        z3 = z5;
                        c2 = c3;
                    }
                } else {
                    float[] fArr = fcbVar.h;
                    gcb gcbVar2 = fcbVar.a;
                    if (!fcbVar.e && (i = fcbVar.c) != 0) {
                        if (fcbVar.l) {
                            gcbVar2.a();
                        } else {
                            int F = k09.F(((ecb) fcbVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                boolean z6 = true;
                                b = 9;
                                gcbVar2.a();
                                int i3 = fcbVar.f - 1;
                                fcbVar.f = i3;
                                z3 = z6;
                                c2 = c4;
                                if (i3 <= 0) {
                                    fcbVar.b();
                                    z3 = z6;
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 9;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (fcbVar.f / fcbVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(fcbVar.j * f) > 1.0E-4f || Math.abs(fcbVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = fcbVar.j * f;
                                    Objects.requireNonNull(gcbVar2);
                                    gcb.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    gcb.d(fArr2, fArr, fArr);
                                    gcb.b(0.0f, 1.0f, fcbVar.k * f * 0.96f, fArr2);
                                    gcb.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = fcbVar.i;
                                float[] fArr4 = gcbVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = pl4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8;
                                }
                                boolean z9 = z8;
                                float[] fArr5 = {fArr4[0], fArr4[1], fArr4[2]};
                                float[] fArr6 = {fArr4[z9 ? 1 : 0], fArr4[5], fArr4[6]};
                                float[] fArr7 = new float[3];
                                gcb.e(fArr5);
                                gcb.c(fArr5, fArr6, fArr7);
                                gcb.e(fArr7);
                                gcb.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[2] = fArr5[2];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[2];
                                int i5 = fcbVar.f - 1;
                                fcbVar.f = i5;
                                z3 = z7;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(fcbVar.i, 0, gcbVar2.c, 0, 16);
                                    gcbVar2.d = 0.0f;
                                    gcbVar2.e = 0.0f;
                                    fcbVar.b();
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
                if (gcbVar.K == null ? z2 : z) {
                }
                if (!gcbVar.isAttachedToWindow()) {
                }
                break;
            case 5:
                ((hcb) obj).invalidate();
                break;
            case 6:
                ((lcb) obj).invalidateSelf();
                break;
            case 7:
                jdb jdbVar = (jdb) obj;
                gab gabVar = jdbVar.t0;
                yg0[] yg0VarArr = jdbVar.d;
                if (!yg0VarArr[2 - jdbVar.C0].getImageReceiver().B()) {
                    cn.r(gabVar);
                    cn.h3(gabVar, 150L);
                    break;
                } else {
                    pcb pcbVar = jdbVar.f0;
                    if (pcbVar != null && pcbVar.b == 1 && jdbVar.isAttachedToWindow()) {
                        cn.r(gabVar);
                        ValueAnimator valueAnimator = jdbVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            jdbVar.s0 = null;
                        }
                        int i6 = 1 - jdbVar.C0;
                        jdbVar.C0 = i6;
                        vi9 x = yg0VarArr[2 - i6].getImageReceiver().x();
                        vi9 x2 = yg0VarArr[jdbVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        jdbVar.h0.e();
                        int i7 = jdbVar.C0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = jdbVar.g0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) jdbVar.j0.e();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        jdbVar.e(i7, stargiftattributebackdrop);
                        jdbVar.g(1, (TL_stars.starGiftAttributePattern) jdbVar.i0.e(), true);
                        jdbVar.a();
                        float f4 = jdbVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f4, f4);
                        jdbVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new gdb(jdbVar, (byte) 2));
                        jdbVar.s0.addListener(new idb(jdbVar));
                        jdbVar.s0.setDuration(320L);
                        jdbVar.s0.setInterpolator(k93.h);
                        jdbVar.s0.start();
                        break;
                    }
                }
                break;
            case 8:
                eib eibVar = (eib) obj;
                if (eibVar.Y != null && eibVar.e0 != -1) {
                    eibVar.w1("POSTED_ALIGN");
                    eibVar.Y.a();
                    break;
                }
                break;
            case 9:
                ((o25) obj).setPaused(true);
                break;
            case 10:
                ((ula[]) obj)[0].dismiss();
                break;
            case 11:
                k31.u(((thb) obj).getContext(), uo6.M0(2131744419, null));
                break;
            case 12:
                k31.u(((uhb) obj).getContext(), uo6.M0(2131744419, null));
                break;
            case 13:
                mkb mkbVar = (mkb) obj;
                mkbVar.q0.a(mkbVar.n0.i0, mkbVar.o0.isAttachedToWindow());
                break;
            case 14:
                wkb wkbVar = (wkb) obj;
                if (wkbVar.isShowing()) {
                    wkbVar.A0(true);
                    break;
                }
                break;
            case 15:
                ((t34) obj).q0(0);
                break;
            case 16:
                flb flbVar = (flb) obj;
                if (!flbVar.x) {
                    flbVar.H = 0.0f;
                    break;
                }
                break;
            case 17:
                i57.e0(yuc.w0).d(2, null, ((amb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 18:
                ((tnb) obj).b();
                break;
            case 19:
                vx3 vx3Var = (vx3) obj;
                vx3Var.c(vx3Var.b);
                vx3Var.c = false;
                break;
            case 20:
                ((jsb) obj).run();
                break;
            case 21:
                ev9 ev9Var = (ev9) obj;
                ev9Var.c();
                ev9Var.a(true);
                break;
            case 22:
                ((znb) obj).a(null);
                break;
            case 23:
                ((hpb) obj).J();
                break;
            case 24:
                opb opbVar = (opb) obj;
                ArrayList arrayList = opbVar.c;
                if (arrayList != null) {
                    opbVar.a.d1 = arrayList;
                }
                jm8 jm8Var = opbVar.a;
                long j = opbVar.b;
                if (jm8Var.f1 != j || jm8Var.d1 != null) {
                    jm8Var.f1 = j;
                    jm8Var.b1();
                    jm8Var.Z0();
                    jm8Var.W0(true);
                    TL_stories.PeerStories peerStories = jm8Var.n0.T0;
                    uob uobVar = jm8Var.w1;
                    if (peerStories != null) {
                        uobVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x3 = uobVar.x(j);
                        if (x3 == null) {
                            x3 = uobVar.y(j);
                        } else {
                            z4 = false;
                        }
                        uobVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 25:
                ((qj6) obj).e(true);
                break;
            case 26:
                ((uqb) obj).requestLayout();
                break;
            case 27:
                vrb vrbVar = (vrb) obj;
                ss5 ss5Var = vrbVar.c;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    vrbVar.c = null;
                }
                vrbVar.b(false);
                break;
            case 28:
                trb trbVar = (trb) obj;
                if (trbVar.w) {
                    trbVar.I = true;
                    trbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    trbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    trbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    trbVar.invalidate();
                    break;
                }
                break;
            default:
                d81 d81Var = (d81) obj;
                if (d81Var != null) {
                    d81Var.setLoading(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
