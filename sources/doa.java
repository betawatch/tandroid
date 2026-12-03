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
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class doa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ doa(vy3 vy3Var, int i) {
        this.a = (byte) 22;
        this.b = vy3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02fd A[ADDED_TO_REGION, LOOP:1: B:102:0x02fd->B:103:0x02ff, LOOP_START, PHI: r8
      0x02fd: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:101:0x02fb, B:103:0x02ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02fa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        int i;
        int i2 = 0;
        switch (this.a) {
            case 0:
                foa foaVar = (foa) this.b;
                ArrayList arrayList = foaVar.f;
                if (foaVar.h) {
                    foaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((wy9) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((wy9) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    xy9 F1 = foaVar.y.y1.getMessagesController().F1();
                    ArrayList d = xy9.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (ygc.h(i3).p() ? ah7.s1(i3).n4.s2.f() : ah7.s1(i3).n4.r2.f()) || xy9.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 1:
                ((goa) this.b).F();
                return;
            case 2:
                ((yoa) this.b).h();
                return;
            case 3:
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
            case 4:
                return;
            case 5:
                ((nua) this.b).e();
                return;
            case 6:
                ((ywa) this.b).onBackPressed();
                return;
            case 7:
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
            case 8:
                iwc iwcVar = (iwc) this.b;
                ezc ezcVar2 = iwcVar.b.p0;
                if (ezcVar2 != null) {
                    ezcVar2.d0(iwcVar.a);
                    return;
                }
                return;
            case 9:
                pza pzaVar = (pza) this.b;
                pzaVar.i0 = false;
                pzaVar.k0 = false;
                pzaVar.a(pzaVar.a0, pzaVar.b0, pzaVar.c0, pzaVar.d0);
                return;
            case 10:
                ((gza) this.b).invalidateSelf();
                return;
            case 11:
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
                                int i4 = izaVar.f - 1;
                                izaVar.f = i4;
                                if (i4 <= 0) {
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
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = en4.z(fArr3[i5], f3, pow, f3);
                                    i5++;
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
                                int i6 = izaVar.f - 1;
                                izaVar.f = i6;
                                if (i6 <= 0) {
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
                            while (i2 < 6) {
                                Matrix.multiplyMV(jzaVar.n, 0, jzaVar.c, 0, jzaVar.h[i2], 0);
                                jzaVar.r[i2] = jzaVar.n[c];
                                i2++;
                            }
                            Arrays.sort(jzaVar.s, new i01(jzaVar, (byte) 8));
                            jzaVar.invalidate();
                        }
                        if (jzaVar.isAttachedToWindow()) {
                            return;
                        }
                        pl.f3(jzaVar.J, 16L);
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
            case 12:
                ((kza) this.b).invalidate();
                return;
            case 13:
                ((oza) this.b).invalidateSelf();
                return;
            case 14:
                m0b m0bVar = (m0b) this.b;
                doa doaVar = m0bVar.p0;
                bf0[] bf0VarArr = m0bVar.d;
                if (!bf0VarArr[2 - m0bVar.y0].getImageReceiver().C()) {
                    pl.r(doaVar);
                    pl.f3(doaVar, 150L);
                    return;
                }
                sza szaVar = m0bVar.b0;
                if (szaVar != null && szaVar.b == 1 && m0bVar.isAttachedToWindow()) {
                    pl.r(doaVar);
                    ValueAnimator valueAnimator = m0bVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        m0bVar.o0 = null;
                    }
                    int i7 = 1 - m0bVar.y0;
                    m0bVar.y0 = i7;
                    l79 y = bf0VarArr[2 - i7].getImageReceiver().y();
                    l79 y2 = bf0VarArr[m0bVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    m0bVar.d0.b();
                    int i8 = m0bVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = m0bVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) m0bVar.f0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    m0bVar.e(i8, stargiftattributebackdrop);
                    m0bVar.g(1, (TL_stars.starGiftAttributePattern) m0bVar.e0.b(), true);
                    m0bVar.a();
                    float f10 = m0bVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    m0bVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new j0b(m0bVar, (byte) 2));
                    m0bVar.o0.addListener(new l0b(m0bVar));
                    m0bVar.o0.setDuration(320L);
                    m0bVar.o0.setInterpolator(k63.h);
                    m0bVar.o0.start();
                    return;
                }
                return;
            case 15:
                f5b f5bVar = (f5b) this.b;
                if (f5bVar.V == null || f5bVar.b0 == -1) {
                    return;
                }
                f5bVar.o1("POSTED_ALIGN");
                f5bVar.V.a();
                return;
            case 16:
                ((bw4) this.b).setPaused(true);
                return;
            case 17:
                ((s9a[]) this.b)[0].dismiss();
                return;
            case 18:
                l11.u(((v4b) this.b).getContext(), qf6.M0(2131744607, null));
                return;
            case 19:
                l11.u(((w4b) this.b).getContext(), qf6.M0(2131744607, null));
                return;
            case 20:
                p7b p7bVar = (p7b) this.b;
                p7bVar.n0.a(p7bVar.k0.f0, p7bVar.l0.isAttachedToWindow());
                return;
            case 21:
                z7b z7bVar = (z7b) this.b;
                if (z7bVar.isShowing()) {
                    z7bVar.z0(true);
                    return;
                }
                return;
            case 22:
                ((vy3) this.b).o0(0);
                return;
            case 23:
                j8b j8bVar = (j8b) this.b;
                if (j8bVar.x) {
                    return;
                }
                j8bVar.E = 0.0f;
                return;
            case 24:
                iw6.d0(ygc.t0).d(2, null, ((d9b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 25:
                ((wab) this.b).b();
                return;
            case 26:
                ct3 ct3Var = (ct3) this.b;
                ct3Var.c(ct3Var.b);
                ct3Var.c = false;
                return;
            case 27:
                ((dfb) this.b).run();
                return;
            case 28:
                ck9 ck9Var = (ck9) this.b;
                ck9Var.c();
                ck9Var.a(true);
                return;
            default:
                ((cbb) this.b).a(null);
                return;
        }
    }

    public /* synthetic */ doa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
