// default package

import android.animation.ValueAnimator;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lqa(dx3 dx3Var, int i) {
        this.a = (byte) 19;
        this.b = dx3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0321 A[ADDED_TO_REGION, LOOP:1: B:123:0x0321->B:124:0x0323, LOOP_START, PHI: r7
      0x0321: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:122:0x031f, B:124:0x0323] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x031e  */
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
                ((rqa) obj).V();
                break;
            case 1:
                break;
            case 2:
                ((psa) obj).e();
                break;
            case 3:
                ((ava) obj).onBackPressed();
                break;
            case 4:
                iuc iucVar = (iuc) obj;
                dxc dxcVar = iucVar.c.p0;
                if (dxcVar != null) {
                    TL_wallet.nftItem nftitem = iucVar.b;
                    if (dxcVar.B()) {
                        dxcVar.e0(dxcVar.w(nftitem));
                        break;
                    }
                }
                break;
            case 5:
                juc jucVar = (juc) obj;
                dxc dxcVar2 = jucVar.b.p0;
                if (dxcVar2 != null) {
                    dxcVar2.d0(jucVar.a);
                    break;
                }
                break;
            case 6:
                rxa rxaVar = (rxa) obj;
                rxaVar.i0 = false;
                rxaVar.k0 = false;
                rxaVar.a(rxaVar.a0, rxaVar.b0, rxaVar.c0, rxaVar.d0);
                break;
            case 7:
                ((ixa) obj).invalidateSelf();
                break;
            case 8:
                lxa lxaVar = (lxa) obj;
                kxa kxaVar = lxaVar.I;
                if (kxaVar == null) {
                    char c3 = 2;
                    z = true;
                    if (Math.abs(lxaVar.d) <= 1.0E-4f && Math.abs(lxaVar.e) <= 1.0E-4f) {
                        z2 = false;
                        c = c3;
                        if (lxaVar.H == null ? z : z2) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(lxaVar.n, 0, lxaVar.c, 0, lxaVar.h[i2], 0);
                                lxaVar.r[i2] = lxaVar.n[c];
                            }
                            Arrays.sort(lxaVar.s, new kz0(lxaVar, (byte) 7));
                            lxaVar.invalidate();
                        }
                        if (!lxaVar.isAttachedToWindow()) {
                            hl.e3(lxaVar.J, 16L);
                            break;
                        }
                    } else {
                        lxaVar.a();
                        c2 = c3;
                    }
                } else {
                    float[] fArr = kxaVar.h;
                    lxa lxaVar2 = kxaVar.a;
                    if (!kxaVar.e && (i = kxaVar.c) != 0) {
                        if (kxaVar.l) {
                            lxaVar2.a();
                        } else {
                            int F = tn8.F(((jxa) kxaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c4 = 2;
                                z = true;
                                lxaVar2.a();
                                int i3 = kxaVar.f - 1;
                                kxaVar.f = i3;
                                c2 = c4;
                                if (i3 <= 0) {
                                    kxaVar.b();
                                    c2 = c4;
                                }
                            } else if (F == 3) {
                                char c5 = 2;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (kxaVar.f / kxaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(kxaVar.j * f) > 1.0E-4f || Math.abs(kxaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = kxaVar.j * f;
                                    Objects.requireNonNull(lxaVar2);
                                    lxa.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    lxa.d(fArr2, fArr, fArr);
                                    lxa.b(0.0f, 1.0f, kxaVar.k * f * 0.96f, fArr2);
                                    lxa.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = kxaVar.i;
                                float[] fArr4 = lxaVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = se4.A(fArr3[i4], f3, pow, f3);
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
                                lxa.e(fArr5);
                                lxa.c(fArr5, fArr6, fArr7);
                                lxa.e(fArr7);
                                lxa.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[z ? 1 : 0] = fArr5[z ? 1 : 0];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[z ? 1 : 0];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[z ? 1 : 0];
                                fArr4[10] = fArr7[2];
                                int i5 = kxaVar.f - 1;
                                kxaVar.f = i5;
                                c2 = c5;
                                if (i5 <= 0) {
                                    System.arraycopy(kxaVar.i, 0, lxaVar2.c, 0, 16);
                                    lxaVar2.d = 0.0f;
                                    lxaVar2.e = 0.0f;
                                    kxaVar.b();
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
                if (lxaVar.H == null ? z : z2) {
                }
                if (!lxaVar.isAttachedToWindow()) {
                }
                break;
            case 9:
                ((mxa) obj).invalidate();
                break;
            case 10:
                ((qxa) obj).invalidateSelf();
                break;
            case 11:
                oya oyaVar = (oya) obj;
                lqa lqaVar = oyaVar.p0;
                de0[] de0VarArr = oyaVar.d;
                if (!de0VarArr[2 - oyaVar.y0].getImageReceiver().C()) {
                    hl.r(lqaVar);
                    hl.e3(lqaVar, 150L);
                    break;
                } else {
                    uxa uxaVar = oyaVar.b0;
                    if (uxaVar != null && uxaVar.b == 1 && oyaVar.isAttachedToWindow()) {
                        hl.r(lqaVar);
                        ValueAnimator valueAnimator = oyaVar.o0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            oyaVar.o0 = null;
                        }
                        int i6 = 1 - oyaVar.y0;
                        oyaVar.y0 = i6;
                        p59 y = de0VarArr[2 - i6].getImageReceiver().y();
                        p59 y2 = de0VarArr[oyaVar.y0 + 1].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.O(false, y.o());
                        }
                        oyaVar.d0.b();
                        int i7 = oyaVar.y0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = oyaVar.c0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) oyaVar.f0.b();
                        stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                        oyaVar.e(i7, stargiftattributebackdrop);
                        oyaVar.g(1, (TL_stars.starGiftAttributePattern) oyaVar.e0.b(), true);
                        oyaVar.a();
                        float f10 = oyaVar.y0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                        oyaVar.o0 = ofFloat;
                        ofFloat.addUpdateListener(new lya(oyaVar, (byte) 2));
                        oyaVar.o0.addListener(new nya(oyaVar));
                        oyaVar.o0.setDuration(320L);
                        oyaVar.o0.setInterpolator(v43.h);
                        oyaVar.o0.start();
                        break;
                    }
                }
                break;
            case 12:
                h3b h3bVar = (h3b) obj;
                if (h3bVar.V != null && h3bVar.b0 != -1) {
                    h3bVar.n1("POSTED_ALIGN");
                    h3bVar.V.a();
                    break;
                }
                break;
            case 13:
                ((ku4) obj).setPaused(true);
                break;
            case 14:
                ((z7a[]) obj)[0].dismiss();
                break;
            case 15:
                n01.u(((x2b) obj).getContext(), xd6.M0(2131744615, null));
                break;
            case 16:
                n01.u(((y2b) obj).getContext(), xd6.M0(2131744615, null));
                break;
            case 17:
                q5b q5bVar = (q5b) obj;
                q5bVar.n0.a(q5bVar.k0.f0, q5bVar.l0.isAttachedToWindow());
                break;
            case 18:
                a6b a6bVar = (a6b) obj;
                if (a6bVar.isShowing()) {
                    a6bVar.F0(true);
                    break;
                }
                break;
            case 19:
                ((dx3) obj).o0(0);
                break;
            case 20:
                k6b k6bVar = (k6b) obj;
                if (!k6bVar.x) {
                    k6bVar.E = 0.0f;
                    break;
                }
                break;
            case 21:
                qu6.d0(wec.t0).d(2, null, ((e7b) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 22:
                ((y8b) obj).b();
                break;
            case 23:
                nr3 nr3Var = (nr3) obj;
                nr3Var.c(nr3Var.b);
                nr3Var.c = false;
                break;
            case 24:
                ((gdb) obj).run();
                break;
            case 25:
                ii9 ii9Var = (ii9) obj;
                ii9Var.c();
                ii9Var.a(true);
                break;
            case 26:
                ((e9b) obj).a(null);
                break;
            case 27:
                ((lab) obj).K();
                break;
            case 28:
                sab sabVar = (sab) obj;
                ArrayList arrayList = sabVar.c;
                if (arrayList != null) {
                    sabVar.a.p1 = arrayList;
                }
                t98 t98Var = sabVar.a;
                long j = sabVar.b;
                if (t98Var.r1 != j || t98Var.p1 != null) {
                    t98Var.r1 = j;
                    t98Var.h1();
                    t98Var.f1();
                    t98Var.c1(true);
                    TL_stories.PeerStories peerStories = t98Var.z0.Q0;
                    z9b z9bVar = t98Var.I1;
                    if (peerStories != null) {
                        z9bVar.U(peerStories, true);
                        break;
                    } else {
                        TL_stories.PeerStories x = z9bVar.x(j);
                        if (x == null) {
                            x = z9bVar.y(j);
                            z3 = true;
                        }
                        z9bVar.U(x, z3);
                        break;
                    }
                }
                break;
            default:
                ((s86) obj).e(true);
                break;
        }
    }

    public /* synthetic */ lqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
