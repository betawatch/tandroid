// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mma(xx3 xx3Var, int i) {
        this.a = (byte) 20;
        this.b = xx3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0344 A[ADDED_TO_REGION, LOOP:1: B:122:0x0344->B:123:0x0346, LOOP_START, PHI: r8
      0x0344: PHI (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:121:0x0342, B:123:0x0346] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0341  */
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
        boolean z3 = true;
        switch (this.a) {
            case 0:
                gq9 gq9Var = (gq9) this.b;
                synchronized (((ArrayDeque) gq9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) gq9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) gq9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 1:
                ((rpa) this.b).V();
                return;
            case 2:
                return;
            case 3:
                ((qra) this.b).e();
                return;
            case 4:
                ((bua) this.b).onBackPressed();
                return;
            case 5:
                htc htcVar = (htc) this.b;
                cwc cwcVar = htcVar.c.k0;
                if (cwcVar != null) {
                    TL_wallet.nftItem nftitem = htcVar.b;
                    if (cwcVar.B()) {
                        cwcVar.e0(cwcVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 6:
                itc itcVar = (itc) this.b;
                cwc cwcVar2 = itcVar.b.k0;
                if (cwcVar2 != null) {
                    cwcVar2.d0(itcVar.a);
                    return;
                }
                return;
            case 7:
                rwa rwaVar = (rwa) this.b;
                rwaVar.i0 = false;
                rwaVar.k0 = false;
                rwaVar.a(rwaVar.a0, rwaVar.b0, rwaVar.c0, rwaVar.d0);
                return;
            case 8:
                ((iwa) this.b).invalidateSelf();
                return;
            case 9:
                lwa lwaVar = (lwa) this.b;
                kwa kwaVar = lwaVar.I;
                if (kwaVar != null) {
                    float[] fArr = kwaVar.h;
                    lwa lwaVar2 = kwaVar.a;
                    if (!kwaVar.e && (i = kwaVar.c) != 0) {
                        if (kwaVar.l) {
                            lwaVar2.a();
                        } else {
                            int F = um8.F(((jwa) kwaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c3 = 2;
                                z = true;
                                lwaVar2.a();
                                int i2 = kwaVar.f - 1;
                                kwaVar.f = i2;
                                c2 = c3;
                                if (i2 <= 0) {
                                    kwaVar.b();
                                    c2 = c3;
                                }
                            } else if (F == 3) {
                                char c4 = 2;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (kwaVar.f / kwaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(kwaVar.j * f) > 1.0E-4f || Math.abs(kwaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = kwaVar.j * f;
                                    Objects.requireNonNull(lwaVar2);
                                    lwa.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    lwa.d(fArr2, fArr, fArr);
                                    lwa.b(0.0f, 1.0f, kwaVar.k * f * 0.96f, fArr2);
                                    lwa.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = kwaVar.i;
                                float[] fArr4 = lwaVar2.c;
                                int i3 = 0;
                                while (i3 < 16) {
                                    float f3 = fArr[i3];
                                    fArr4[i3] = te4.A(fArr3[i3], f3, pow, f3);
                                    i3++;
                                    z3 = z3;
                                }
                                z = z3;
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
                                lwa.e(fArr5);
                                lwa.c(fArr5, fArr6, fArr7);
                                lwa.e(fArr7);
                                lwa.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[z ? 1 : 0] = fArr5[z ? 1 : 0];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[z ? 1 : 0];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[z ? 1 : 0];
                                fArr4[10] = fArr7[2];
                                int i4 = kwaVar.f - 1;
                                kwaVar.f = i4;
                                c2 = c4;
                                if (i4 <= 0) {
                                    System.arraycopy(kwaVar.i, 0, lwaVar2.c, 0, 16);
                                    lwaVar2.d = 0.0f;
                                    lwaVar2.e = 0.0f;
                                    kwaVar.b();
                                    c2 = c4;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z = true;
                } else {
                    char c5 = 2;
                    z = true;
                    if (Math.abs(lwaVar.d) <= 1.0E-4f && Math.abs(lwaVar.e) <= 1.0E-4f) {
                        z2 = false;
                        c = c5;
                        if (lwaVar.H == null ? z : z2) {
                            for (int i5 = 0; i5 < 6; i5++) {
                                Matrix.multiplyMV(lwaVar.n, 0, lwaVar.c, 0, lwaVar.h[i5], 0);
                                lwaVar.r[i5] = lwaVar.n[c];
                            }
                            Arrays.sort(lwaVar.s, new j01(lwaVar, (byte) 7));
                            lwaVar.invalidate();
                        }
                        if (lwaVar.isAttachedToWindow()) {
                            return;
                        }
                        hm.d3(lwaVar.J, 16L);
                        return;
                    }
                    lwaVar.a();
                    c2 = c5;
                }
                z2 = z ? 1 : 0;
                c = c2;
                if (lwaVar.H == null ? z : z2) {
                }
                if (lwaVar.isAttachedToWindow()) {
                }
                break;
            case 10:
                ((mwa) this.b).invalidate();
                return;
            case 11:
                ((qwa) this.b).invalidateSelf();
                return;
            case 12:
                oxa oxaVar = (oxa) this.b;
                mma mmaVar = oxaVar.p0;
                df0[] df0VarArr = oxaVar.d;
                if (!df0VarArr[2 - oxaVar.y0].getImageReceiver().C()) {
                    hm.r(mmaVar);
                    hm.d3(mmaVar, 150L);
                    return;
                }
                uwa uwaVar = oxaVar.b0;
                if (uwaVar != null && uwaVar.b == 1 && oxaVar.isAttachedToWindow()) {
                    hm.r(mmaVar);
                    ValueAnimator valueAnimator = oxaVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        oxaVar.o0 = null;
                    }
                    int i6 = 1 - oxaVar.y0;
                    oxaVar.y0 = i6;
                    q49 y = df0VarArr[2 - i6].getImageReceiver().y();
                    q49 y2 = df0VarArr[oxaVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.O(false, y.o());
                    }
                    oxaVar.d0.b();
                    int i7 = oxaVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = oxaVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) oxaVar.f0.b();
                    stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                    oxaVar.e(i7, stargiftattributebackdrop);
                    oxaVar.g(1, (TL_stars.starGiftAttributePattern) oxaVar.e0.b(), true);
                    oxaVar.a();
                    float f10 = oxaVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    oxaVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new lxa(oxaVar, (byte) 2));
                    oxaVar.o0.addListener(new nxa(oxaVar));
                    oxaVar.o0.setDuration(320L);
                    oxaVar.o0.setInterpolator(r53.h);
                    oxaVar.o0.start();
                    return;
                }
                return;
            case 13:
                h2b h2bVar = (h2b) this.b;
                if (h2bVar.V == null || h2bVar.b0 == -1) {
                    return;
                }
                h2bVar.o1("POSTED_ALIGN");
                h2bVar.V.a();
                return;
            case 14:
                ((ku4) this.b).setPaused(true);
                return;
            case 15:
                ((z6a[]) this.b)[0].dismiss();
                return;
            case 16:
                m11.u(((x1b) this.b).getContext(), nd6.M0(2131744591, null));
                return;
            case 17:
                m11.u(((y1b) this.b).getContext(), nd6.M0(2131744591, null));
                return;
            case 18:
                q4b q4bVar = (q4b) this.b;
                q4bVar.n0.a(q4bVar.k0.f0, q4bVar.l0.isAttachedToWindow());
                return;
            case 19:
                a5b a5bVar = (a5b) this.b;
                if (a5bVar.isShowing()) {
                    a5bVar.F0(true);
                    return;
                }
                return;
            case 20:
                ((xx3) this.b).n0(0);
                return;
            case 21:
                l5b l5bVar = (l5b) this.b;
                if (l5bVar.x) {
                    return;
                }
                l5bVar.E = 0.0f;
                return;
            case 22:
                iu6.d0(aec.t0).d(2, null, ((f6b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 23:
                ((y7b) this.b).b();
                return;
            case 24:
                hs3 hs3Var = (hs3) this.b;
                hs3Var.c(hs3Var.b);
                hs3Var.c = false;
                return;
            case 25:
                ((hcb) this.b).run();
                return;
            case 26:
                d9b d9bVar = (d9b) this.b;
                d9bVar.c();
                d9bVar.a(true);
                return;
            case 27:
                ((e8b) this.b).a(null);
                return;
            case 28:
                ((m9b) this.b).K();
                return;
            default:
                t9b t9bVar = (t9b) this.b;
                ArrayList arrayList = t9bVar.c;
                if (arrayList != null) {
                    t9bVar.a.p1 = arrayList;
                }
                x88 x88Var = t9bVar.a;
                long j = t9bVar.b;
                if (x88Var.r1 == j && x88Var.p1 == null) {
                    return;
                }
                x88Var.r1 = j;
                x88Var.h1();
                x88Var.f1();
                x88Var.c1(true);
                TL_stories.PeerStories peerStories = x88Var.z0.Q0;
                z8b z8bVar = x88Var.I1;
                if (peerStories != null) {
                    z8bVar.U(peerStories, true);
                    return;
                }
                TL_stories.PeerStories x = z8bVar.x(j);
                if (x == null) {
                    x = z8bVar.y(j);
                } else {
                    z3 = false;
                }
                z8bVar.U(x, z3);
                return;
        }
    }

    public /* synthetic */ mma(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
