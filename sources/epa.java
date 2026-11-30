// default package

import android.animation.ValueAnimator;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class epa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ epa(ax3 ax3Var, int i) {
        this.a = (byte) 18;
        this.b = ax3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0327 A[ADDED_TO_REGION, LOOP:1: B:125:0x0327->B:126:0x0329, LOOP_START, PHI: r7
      0x0327: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:124:0x0325, B:126:0x0329] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0324  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        char c;
        char c2;
        int i;
        byte b = this.a;
        boolean z3 = false;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jpa) obj).V();
                break;
            case 1:
                ((hra) obj).e();
                break;
            case 2:
                ((sta) obj).onBackPressed();
                break;
            case 3:
                xsc xscVar = (xsc) obj;
                tvc tvcVar = xscVar.c.k0;
                if (tvcVar != null) {
                    TL_wallet.nftItem nftitem = xscVar.b;
                    if (tvcVar.B()) {
                        tvcVar.e0(tvcVar.w(nftitem));
                        break;
                    }
                }
                break;
            case 4:
                ysc yscVar = (ysc) obj;
                tvc tvcVar2 = yscVar.b.k0;
                if (tvcVar2 != null) {
                    tvcVar2.d0(yscVar.a);
                    break;
                }
                break;
            case 5:
                jwa jwaVar = (jwa) obj;
                jwaVar.i0 = false;
                jwaVar.k0 = false;
                jwaVar.a(jwaVar.a0, jwaVar.b0, jwaVar.c0, jwaVar.d0);
                break;
            case 6:
                ((awa) obj).invalidateSelf();
                break;
            case 7:
                dwa dwaVar = (dwa) obj;
                cwa cwaVar = dwaVar.I;
                if (cwaVar == null) {
                    char c3 = 2;
                    z = true;
                    if (Math.abs(dwaVar.d) <= 1.0E-4f && Math.abs(dwaVar.e) <= 1.0E-4f) {
                        z2 = false;
                        c = c3;
                        if (dwaVar.H == null ? z : z2) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(dwaVar.n, 0, dwaVar.c, 0, dwaVar.h[i2], 0);
                                dwaVar.r[i2] = dwaVar.n[c];
                            }
                            Arrays.sort(dwaVar.s, new kz0(dwaVar, (byte) 6));
                            dwaVar.invalidate();
                        }
                        if (!dwaVar.isAttachedToWindow()) {
                            gl.e3(dwaVar.J, 16L);
                            break;
                        }
                    } else {
                        dwaVar.a();
                        c2 = c3;
                    }
                } else {
                    float[] fArr = cwaVar.h;
                    dwa dwaVar2 = cwaVar.a;
                    if (!cwaVar.e && (i = cwaVar.c) != 0) {
                        if (cwaVar.l) {
                            dwaVar2.a();
                        } else {
                            int F = km8.F(((bwa) cwaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                z = true;
                                dwaVar2.a();
                                int i3 = cwaVar.f - 1;
                                cwaVar.f = i3;
                                c2 = c4;
                                if (i3 <= 0) {
                                    cwaVar.b();
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (cwaVar.f / cwaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(cwaVar.j * f) > 1.0E-4f || Math.abs(cwaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = cwaVar.j * f;
                                    Objects.requireNonNull(dwaVar2);
                                    dwa.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    dwa.d(fArr2, fArr, fArr);
                                    dwa.b(0.0f, 1.0f, cwaVar.k * f * 0.96f, fArr2);
                                    dwa.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = cwaVar.i;
                                float[] fArr4 = dwaVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = me4.A(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z4 = z4;
                                }
                                z = z4;
                                float f4 = fArr4[0];
                                float f5 = fArr4[z ? 1 : 0];
                                float f6 = fArr4[2];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[z ? 1 : 0] = f5;
                                fArr5[2] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[z ? 1 : 0] = f8;
                                fArr6[2] = f9;
                                float[] fArr7 = new float[3];
                                dwa.e(fArr5);
                                dwa.c(fArr5, fArr6, fArr7);
                                dwa.e(fArr7);
                                dwa.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[z ? 1 : 0] = fArr5[z ? 1 : 0];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[z ? 1 : 0];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[z ? 1 : 0];
                                fArr4[10] = fArr7[2];
                                int i5 = cwaVar.f - 1;
                                cwaVar.f = i5;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(cwaVar.i, 0, dwaVar2.c, 0, 16);
                                    dwaVar2.d = 0.0f;
                                    dwaVar2.e = 0.0f;
                                    cwaVar.b();
                                    c2 = c5;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z = true;
                }
                z2 = z ? 1 : 0;
                c = c2;
                if (dwaVar.H == null ? z : z2) {
                }
                if (!dwaVar.isAttachedToWindow()) {
                }
                break;
            case 8:
                ((ewa) obj).invalidate();
                break;
            case 9:
                ((iwa) obj).invalidateSelf();
                break;
            case 10:
                gxa gxaVar = (gxa) obj;
                epa epaVar = gxaVar.p0;
                de0[] de0VarArr = gxaVar.d;
                if (!de0VarArr[2 - gxaVar.y0].getImageReceiver().C()) {
                    gl.r(epaVar);
                    gl.e3(epaVar, 150L);
                    break;
                } else {
                    mwa mwaVar = gxaVar.b0;
                    if (mwaVar != null && mwaVar.b == 1 && gxaVar.isAttachedToWindow()) {
                        gl.r(epaVar);
                        ValueAnimator valueAnimator = gxaVar.o0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            gxaVar.o0 = null;
                        }
                        int i6 = 1 - gxaVar.y0;
                        gxaVar.y0 = i6;
                        j49 y = de0VarArr[2 - i6].getImageReceiver().y();
                        j49 y2 = de0VarArr[gxaVar.y0 + 1].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.O(false, y.o());
                        }
                        gxaVar.d0.b();
                        int i7 = gxaVar.y0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = gxaVar.c0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) gxaVar.f0.b();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        gxaVar.e(i7, stargiftattributebackdrop);
                        gxaVar.g(1, (TL_stars.starGiftAttributePattern) gxaVar.e0.b(), true);
                        gxaVar.a();
                        float f10 = gxaVar.y0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                        gxaVar.o0 = ofFloat;
                        ofFloat.addUpdateListener(new dxa(gxaVar, (byte) 2));
                        gxaVar.o0.addListener(new fxa(gxaVar));
                        gxaVar.o0.setDuration(320L);
                        gxaVar.o0.setInterpolator(t43.h);
                        gxaVar.o0.start();
                        break;
                    }
                }
                break;
            case 11:
                b2b b2bVar = (b2b) obj;
                if (b2bVar.V != null && b2bVar.b0 != -1) {
                    b2bVar.n1("POSTED_ALIGN");
                    b2bVar.V.a();
                    break;
                }
                break;
            case 12:
                ((fu4) obj).setPaused(true);
                break;
            case 13:
                ((s6a[]) obj)[0].dismiss();
                break;
            case 14:
                n01.u(((r1b) obj).getContext(), sc6.M0(2131744615, null));
                break;
            case 15:
                n01.u(((s1b) obj).getContext(), sc6.M0(2131744615, null));
                break;
            case 16:
                k4b k4bVar = (k4b) obj;
                k4bVar.n0.a(k4bVar.k0.f0, k4bVar.l0.isAttachedToWindow());
                break;
            case 17:
                u4b u4bVar = (u4b) obj;
                if (u4bVar.isShowing()) {
                    u4bVar.F0(true);
                    break;
                }
                break;
            case 18:
                ((ax3) obj).o0(0);
                break;
            case 19:
                e5b e5bVar = (e5b) obj;
                if (!e5bVar.x) {
                    e5bVar.E = 0.0f;
                    break;
                }
                break;
            case 20:
                ot6.d0(pdc.t0).d(2, null, ((y5b) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 21:
                ((r7b) obj).b();
                break;
            case 22:
                kr3 kr3Var = (kr3) obj;
                kr3Var.c(kr3Var.b);
                kr3Var.c = false;
                break;
            case 23:
                ((acb) obj).run();
                break;
            case 24:
                bh9 bh9Var = (bh9) obj;
                bh9Var.c();
                bh9Var.a(true);
                break;
            case 25:
                ((x7b) obj).a(null);
                break;
            case 26:
                ((e9b) obj).K();
                break;
            case 27:
                l9b l9bVar = (l9b) obj;
                ArrayList arrayList = l9bVar.c;
                if (arrayList != null) {
                    l9bVar.a.j1 = arrayList;
                }
                m88 m88Var = l9bVar.a;
                long j = l9bVar.b;
                if (m88Var.l1 != j || m88Var.j1 != null) {
                    m88Var.l1 = j;
                    m88Var.h1();
                    m88Var.f1();
                    m88Var.c1(true);
                    TL_stories.PeerStories peerStories = m88Var.t0.Q0;
                    s8b s8bVar = m88Var.C1;
                    if (peerStories != null) {
                        s8bVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x = s8bVar.x(j);
                        if (x == null) {
                            x = s8bVar.y(j);
                            z3 = true;
                        }
                        s8bVar.U(x, z3);
                        break;
                    }
                }
                break;
            case 28:
                ((p76) obj).e(true);
                break;
            default:
                ((jab) obj).requestLayout();
                break;
        }
    }

    public /* synthetic */ epa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
