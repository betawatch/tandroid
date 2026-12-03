// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class foa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ foa(uy3 uy3Var, int i) {
        this.a = (byte) 21;
        this.b = uy3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0305 A[ADDED_TO_REGION, LOOP:1: B:104:0x0305->B:105:0x0307, LOOP_START, PHI: r8
      0x0305: PHI (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:103:0x0303, B:105:0x0307] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0302  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        int i;
        switch (this.a) {
            case 0:
                ((goa) this.b).F();
                return;
            case 1:
                ((yoa) this.b).h();
                return;
            case 2:
                ys9 ys9Var = (ys9) this.b;
                synchronized (((ArrayDeque) ys9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) ys9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) ys9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 3:
                return;
            case 4:
                ((nua) this.b).e();
                return;
            case 5:
                ((ywa) this.b).onBackPressed();
                return;
            case 6:
                hwc hwcVar = (hwc) this.b;
                ezc ezcVar = hwcVar.c.p0;
                if (ezcVar != null) {
                    TL_wallet.nftItem nftitem = hwcVar.b;
                    if (ezcVar.B()) {
                        ezcVar.e0(ezcVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                iwc iwcVar = (iwc) this.b;
                ezc ezcVar2 = iwcVar.b.p0;
                if (ezcVar2 != null) {
                    ezcVar2.d0(iwcVar.a);
                    return;
                }
                return;
            case 8:
                pza pzaVar = (pza) this.b;
                pzaVar.i0 = false;
                pzaVar.k0 = false;
                pzaVar.a(pzaVar.a0, pzaVar.b0, pzaVar.c0, pzaVar.d0);
                return;
            case 9:
                ((gza) this.b).invalidateSelf();
                return;
            case 10:
                jza jzaVar = (jza) this.b;
                iza izaVar = jzaVar.I;
                if (izaVar != null) {
                    float[] fArr = izaVar.h;
                    jza jzaVar2 = izaVar.a;
                    if (!izaVar.e && (i = izaVar.c) != 0) {
                        if (izaVar.l) {
                            jzaVar2.a();
                        } else {
                            int F = op8.F(((hza) izaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                jzaVar2.a();
                                int i2 = izaVar.f - 1;
                                izaVar.f = i2;
                                if (i2 <= 0) {
                                    izaVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (izaVar.f / izaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(izaVar.j * f) > 1.0E-4f || Math.abs(izaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = izaVar.j * f;
                                    Objects.requireNonNull(jzaVar2);
                                    jza.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    jza.d(fArr2, fArr, fArr);
                                    jza.b(0.0f, 1.0f, izaVar.k * f * 0.96f, fArr2);
                                    jza.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = izaVar.i;
                                float[] fArr4 = jzaVar2.c;
                                int i3 = 0;
                                while (i3 < 16) {
                                    float f3 = fArr[i3];
                                    fArr4[i3] = jg4.A(fArr3[i3], f3, pow, f3);
                                    i3++;
                                    c4 = c4;
                                }
                                c2 = c4;
                                float f4 = fArr4[0];
                                float f5 = fArr4[c2];
                                float f6 = fArr4[2];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[c2] = f5;
                                fArr5[2] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[c2] = f8;
                                fArr6[2] = f9;
                                float[] fArr7 = new float[3];
                                jza.e(fArr5);
                                jza.c(fArr5, fArr6, fArr7);
                                jza.e(fArr7);
                                jza.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i4 = izaVar.f - 1;
                                izaVar.f = i4;
                                if (i4 <= 0) {
                                    System.arraycopy(izaVar.i, 0, jzaVar2.c, 0, 16);
                                    jzaVar2.d = 0.0f;
                                    jzaVar2.e = 0.0f;
                                    izaVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(jzaVar.d) <= 1.0E-4f && Math.abs(jzaVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((jzaVar.H == null ? c2 : c3) != 0) {
                            for (int i5 = 0; i5 < 6; i5++) {
                                Matrix.multiplyMV(jzaVar.n, 0, jzaVar.c, 0, jzaVar.h[i5], 0);
                                jzaVar.r[i5] = jzaVar.n[c];
                            }
                            Arrays.sort(jzaVar.s, new h01(jzaVar, (byte) 8));
                            jzaVar.invalidate();
                        }
                        if (jzaVar.isAttachedToWindow()) {
                            return;
                        }
                        ol.e3(jzaVar.J, 16L);
                        return;
                    }
                    jzaVar.a();
                }
                c3 = c2;
                if ((jzaVar.H == null ? c2 : c3) != 0) {
                }
                if (jzaVar.isAttachedToWindow()) {
                }
                break;
            case 11:
                ((kza) this.b).invalidate();
                return;
            case 12:
                ((oza) this.b).invalidateSelf();
                return;
            case 13:
                m0b m0bVar = (m0b) this.b;
                foa foaVar = m0bVar.p0;
                af0[] af0VarArr = m0bVar.d;
                if (!af0VarArr[2 - m0bVar.y0].getImageReceiver().C()) {
                    ol.r(foaVar);
                    ol.e3(foaVar, 150L);
                    return;
                }
                sza szaVar = m0bVar.b0;
                if (szaVar != null && szaVar.b == 1 && m0bVar.isAttachedToWindow()) {
                    ol.r(foaVar);
                    ValueAnimator valueAnimator = m0bVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        m0bVar.o0 = null;
                    }
                    int i6 = 1 - m0bVar.y0;
                    m0bVar.y0 = i6;
                    l79 y = af0VarArr[2 - i6].getImageReceiver().y();
                    l79 y2 = af0VarArr[m0bVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.O(false, y.o());
                    }
                    m0bVar.d0.b();
                    int i7 = m0bVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = m0bVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) m0bVar.f0.b();
                    stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                    m0bVar.e(i7, stargiftattributebackdrop);
                    m0bVar.g(1, (TL_stars.starGiftAttributePattern) m0bVar.e0.b(), true);
                    m0bVar.a();
                    float f10 = m0bVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    m0bVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new j0b(m0bVar, (byte) 2));
                    m0bVar.o0.addListener(new l0b(m0bVar));
                    m0bVar.o0.setDuration(320L);
                    m0bVar.o0.setInterpolator(j63.h);
                    m0bVar.o0.start();
                    return;
                }
                return;
            case 14:
                f5b f5bVar = (f5b) this.b;
                if (f5bVar.V == null || f5bVar.b0 == -1) {
                    return;
                }
                f5bVar.o1("POSTED_ALIGN");
                f5bVar.V.a();
                return;
            case 15:
                ((aw4) this.b).setPaused(true);
                return;
            case 16:
                ((s9a[]) this.b)[0].dismiss();
                return;
            case 17:
                k11.u(((v4b) this.b).getContext(), pf6.M0(2131744609, null));
                return;
            case 18:
                k11.u(((w4b) this.b).getContext(), pf6.M0(2131744609, null));
                return;
            case 19:
                p7b p7bVar = (p7b) this.b;
                p7bVar.n0.a(p7bVar.k0.f0, p7bVar.l0.isAttachedToWindow());
                return;
            case 20:
                z7b z7bVar = (z7b) this.b;
                if (z7bVar.isShowing()) {
                    z7bVar.z0(true);
                    return;
                }
                return;
            case 21:
                ((uy3) this.b).o0(0);
                return;
            case 22:
                j8b j8bVar = (j8b) this.b;
                if (j8bVar.x) {
                    return;
                }
                j8bVar.E = 0.0f;
                return;
            case 23:
                hw6.d0(ygc.t0).d(2, null, ((d9b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 24:
                ((wab) this.b).b();
                return;
            case 25:
                bt3 bt3Var = (bt3) this.b;
                bt3Var.c(bt3Var.b);
                bt3Var.c = false;
                return;
            case 26:
                ((dfb) this.b).run();
                return;
            case 27:
                ck9 ck9Var = (ck9) this.b;
                ck9Var.c();
                ck9Var.a(true);
                return;
            case 28:
                ((cbb) this.b).a(null);
                return;
            default:
                ((jcb) this.b).K();
                return;
        }
    }

    public /* synthetic */ foa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
