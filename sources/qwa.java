// default package

import android.animation.ValueAnimator;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qwa(o04 o04Var, int i) {
        this.a = (byte) 18;
        this.b = o04Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032f A[ADDED_TO_REGION, LOOP:1: B:126:0x032f->B:127:0x0331, LOOP_START, PHI: r7
      0x032f: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:125:0x032d, B:127:0x0331] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x032c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        int i;
        char c6;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uwa) obj).E();
                break;
            case 1:
                ((rya) obj).f();
                break;
            case 2:
                ((a1b) obj).onBackPressed();
                break;
            case 3:
                erf erfVar = (erf) obj;
                auf aufVar = erfVar.c.s0;
                if (aufVar != null) {
                    TL_wallet.nftItem nftitem = erfVar.b;
                    if (aufVar.B()) {
                        aufVar.e0(aufVar.w(nftitem));
                        break;
                    }
                }
                break;
            case 4:
                frf frfVar = (frf) obj;
                auf aufVar2 = frfVar.b.s0;
                if (aufVar2 != null) {
                    aufVar2.d0(frfVar.a);
                    break;
                }
                break;
            case 5:
                u3b u3bVar = (u3b) obj;
                u3bVar.m0 = false;
                u3bVar.o0 = false;
                u3bVar.b(u3bVar.d0, u3bVar.e0, u3bVar.f0, u3bVar.g0);
                break;
            case 6:
                ((l3b) obj).invalidateSelf();
                break;
            case 7:
                o3b o3bVar = (o3b) obj;
                n3b n3bVar = o3bVar.L;
                if (n3bVar == null) {
                    char c7 = 2;
                    char c8 = 1;
                    if (Math.abs(o3bVar.d) <= 1.0E-4f && Math.abs(o3bVar.e) <= 1.0E-4f) {
                        c = 0;
                        c3 = c7;
                        c2 = c8;
                        if ((o3bVar.K == null ? c2 : c) != 0) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(o3bVar.n, 0, o3bVar.c, 0, o3bVar.h[i2], 0);
                                o3bVar.r[i2] = o3bVar.n[c3];
                            }
                            Arrays.sort(o3bVar.s, new b11(o3bVar, (byte) 9));
                            o3bVar.invalidate();
                        }
                        if (!o3bVar.isAttachedToWindow()) {
                            nm.i3(o3bVar.M, 16L);
                            break;
                        }
                    } else {
                        o3bVar.a();
                        c5 = c7;
                        c4 = c8;
                    }
                } else {
                    float[] fArr = n3bVar.h;
                    o3b o3bVar2 = n3bVar.a;
                    if (!n3bVar.e && (i = n3bVar.c) != 0) {
                        if (n3bVar.l) {
                            o3bVar2.a();
                        } else {
                            int F = nu8.F(((m3b) n3bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c9 = 2;
                                char c10 = 1;
                                o3bVar2.a();
                                int i3 = n3bVar.f - 1;
                                n3bVar.f = i3;
                                c5 = c9;
                                c4 = c10;
                                if (i3 <= 0) {
                                    n3bVar.b();
                                    c5 = c9;
                                    c4 = c10;
                                }
                            } else if (F == 3) {
                                char c11 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (n3bVar.f / n3bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(n3bVar.j * f) > 1.0E-4f || Math.abs(n3bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    c6 = 2;
                                    float f2 = n3bVar.j * f;
                                    Objects.requireNonNull(o3bVar2);
                                    o3b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    o3b.d(fArr2, fArr, fArr);
                                    o3b.b(0.0f, 1.0f, n3bVar.k * f * 0.96f, fArr2);
                                    o3b.d(fArr2, fArr, fArr);
                                } else {
                                    c6 = 2;
                                }
                                float[] fArr3 = n3bVar.i;
                                float[] fArr4 = o3bVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = sh4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    c11 = c11 == true ? 1 : 0;
                                }
                                char c12 = c11;
                                float f4 = fArr4[0];
                                float f5 = fArr4[c12 == true ? 1 : 0];
                                float f6 = fArr4[c6 == true ? 1 : 0];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[c12 == true ? 1 : 0] = f5;
                                fArr5[c6 == true ? 1 : 0] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[c12 == true ? 1 : 0] = f8;
                                fArr6[c6 == true ? 1 : 0] = f9;
                                float[] fArr7 = new float[3];
                                o3b.e(fArr5);
                                o3b.c(fArr5, fArr6, fArr7);
                                o3b.e(fArr7);
                                o3b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c12 == true ? 1 : 0] = fArr5[c12 == true ? 1 : 0];
                                fArr4[c6 == true ? 1 : 0] = fArr5[c6 == true ? 1 : 0];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c12 == true ? 1 : 0];
                                fArr4[6] = fArr6[c6 == true ? 1 : 0];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c12 == true ? 1 : 0];
                                fArr4[10] = fArr7[c6 == true ? 1 : 0];
                                int i5 = n3bVar.f - 1;
                                n3bVar.f = i5;
                                c5 = c6;
                                c4 = c12;
                                if (i5 <= 0) {
                                    System.arraycopy(n3bVar.i, 0, o3bVar2.c, 0, 16);
                                    o3bVar2.d = 0.0f;
                                    o3bVar2.e = 0.0f;
                                    n3bVar.b();
                                    c5 = c6;
                                    c4 = c12;
                                }
                            }
                        }
                    }
                    c5 = 2;
                    c4 = 1;
                }
                c = c4 == true ? 1 : 0;
                c3 = c5;
                c2 = c4;
                if ((o3bVar.K == null ? c2 : c) != 0) {
                }
                if (!o3bVar.isAttachedToWindow()) {
                }
                break;
            case 8:
                ((p3b) obj).invalidate();
                break;
            case 9:
                ((t3b) obj).invalidateSelf();
                break;
            case 10:
                r4b r4bVar = (r4b) obj;
                qwa qwaVar = r4bVar.t0;
                cg0[] cg0VarArr = r4bVar.d;
                if (!cg0VarArr[2 - r4bVar.C0].getImageReceiver().B()) {
                    nm.r(qwaVar);
                    nm.i3(qwaVar, 150L);
                    break;
                } else {
                    x3b x3bVar = r4bVar.f0;
                    if (x3bVar != null && x3bVar.b == 1 && r4bVar.isAttachedToWindow()) {
                        nm.r(qwaVar);
                        ValueAnimator valueAnimator = r4bVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            r4bVar.s0 = null;
                        }
                        int i6 = 1 - r4bVar.C0;
                        r4bVar.C0 = i6;
                        ic9 x = cg0VarArr[2 - i6].getImageReceiver().x();
                        ic9 x2 = cg0VarArr[r4bVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        r4bVar.h0.e();
                        int i7 = r4bVar.C0 + 1;
                        jsc[] jscVarArr = r4bVar.g0;
                        jsc jscVar = (jsc) r4bVar.j0.e();
                        jscVarArr[i7] = jscVar;
                        r4bVar.e(i7, jscVar);
                        r4bVar.g(1, (psc) r4bVar.i0.e(), true);
                        r4bVar.a();
                        float f10 = r4bVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                        r4bVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new o4b(r4bVar, (byte) 2));
                        r4bVar.s0.addListener(new q4b(r4bVar));
                        r4bVar.s0.setDuration(320L);
                        r4bVar.s0.setInterpolator(i63.h);
                        r4bVar.s0.start();
                        break;
                    }
                }
                break;
            case 11:
                l9b l9bVar = (l9b) obj;
                if (l9bVar.Y != null && l9bVar.e0 != -1) {
                    l9bVar.w1("POSTED_ALIGN");
                    l9bVar.Y.a();
                    break;
                }
                break;
            case 12:
                ((ly4) obj).setPaused(true);
                break;
            case 13:
                ((eea[]) obj)[0].dismiss();
                break;
            case 14:
                f21.u(((a9b) obj).getContext(), fj6.M0(2131744386, null));
                break;
            case 15:
                f21.u(((b9b) obj).getContext(), fj6.M0(2131744386, null));
                break;
            case 16:
                sbb sbbVar = (sbb) obj;
                sbbVar.q0.a(sbbVar.n0.i0, sbbVar.o0.isAttachedToWindow());
                break;
            case 17:
                zbb zbbVar = (zbb) obj;
                if (zbbVar.isShowing()) {
                    zbbVar.A0(true);
                    break;
                }
                break;
            case 18:
                ((o04) obj).q0(0);
                break;
            case 19:
                icb icbVar = (icb) obj;
                if (!icbVar.x) {
                    icbVar.H = 0.0f;
                    break;
                }
                break;
            case 20:
                zz6.e0(t9f.w0).d(2, null, ((ddb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 21:
                ((veb) obj).b();
                break;
            case 22:
                qu3 qu3Var = (qu3) obj;
                qu3Var.c(qu3Var.b);
                qu3Var.c = false;
                break;
            case 23:
                ((jjb) obj).run();
                break;
            case 24:
                mo9 mo9Var = (mo9) obj;
                mo9Var.c();
                mo9Var.a(true);
                break;
            case 25:
                ((cfb) obj).a(null);
                break;
            case 26:
                ((pcb) obj).J();
                break;
            case 27:
                pgb pgbVar = (pgb) obj;
                ArrayList arrayList = pgbVar.c;
                if (arrayList != null) {
                    pgbVar.a.d1 = arrayList;
                }
                tg8 tg8Var = pgbVar.a;
                long j = pgbVar.b;
                if (tg8Var.f1 != j || tg8Var.d1 != null) {
                    tg8Var.f1 = j;
                    tg8Var.b1();
                    tg8Var.Z0();
                    tg8Var.W0(true);
                    flc flcVar = tg8Var.n0.T0;
                    xfb xfbVar = tg8Var.w1;
                    if (flcVar != null) {
                        xfbVar.U(flcVar, true);
                        break;
                    } else {
                        flc x3 = xfbVar.x(j);
                        if (x3 == null) {
                            x3 = xfbVar.y(j);
                            z = true;
                        }
                        xfbVar.U(x3, z);
                        break;
                    }
                }
                break;
            case 28:
                ((ld6) obj).e(true);
                break;
            default:
                ((xhb) obj).requestLayout();
                break;
        }
    }

    public /* synthetic */ qwa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
