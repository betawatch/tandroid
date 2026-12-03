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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eoa(uy3 uy3Var, int i) {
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
                ((foa) this.b).F();
                return;
            case 1:
                ((xoa) this.b).h();
                return;
            case 2:
                xs9 xs9Var = (xs9) this.b;
                synchronized (((ArrayDeque) xs9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) xs9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) xs9Var.c).iterator();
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
                ((mua) this.b).e();
                return;
            case 5:
                ((xwa) this.b).onBackPressed();
                return;
            case 6:
                gwc gwcVar = (gwc) this.b;
                dzc dzcVar = gwcVar.c.p0;
                if (dzcVar != null) {
                    TL_wallet.nftItem nftitem = gwcVar.b;
                    if (dzcVar.B()) {
                        dzcVar.e0(dzcVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                hwc hwcVar = (hwc) this.b;
                dzc dzcVar2 = hwcVar.b.p0;
                if (dzcVar2 != null) {
                    dzcVar2.d0(hwcVar.a);
                    return;
                }
                return;
            case 8:
                oza ozaVar = (oza) this.b;
                ozaVar.i0 = false;
                ozaVar.k0 = false;
                ozaVar.a(ozaVar.a0, ozaVar.b0, ozaVar.c0, ozaVar.d0);
                return;
            case 9:
                ((fza) this.b).invalidateSelf();
                return;
            case 10:
                iza izaVar = (iza) this.b;
                hza hzaVar = izaVar.I;
                if (hzaVar != null) {
                    float[] fArr = hzaVar.h;
                    iza izaVar2 = hzaVar.a;
                    if (!hzaVar.e && (i = hzaVar.c) != 0) {
                        if (hzaVar.l) {
                            izaVar2.a();
                        } else {
                            int F = np8.F(((gza) hzaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                izaVar2.a();
                                int i2 = hzaVar.f - 1;
                                hzaVar.f = i2;
                                if (i2 <= 0) {
                                    hzaVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (hzaVar.f / hzaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(hzaVar.j * f) > 1.0E-4f || Math.abs(hzaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = hzaVar.j * f;
                                    Objects.requireNonNull(izaVar2);
                                    iza.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    iza.d(fArr2, fArr, fArr);
                                    iza.b(0.0f, 1.0f, hzaVar.k * f * 0.96f, fArr2);
                                    iza.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = hzaVar.i;
                                float[] fArr4 = izaVar2.c;
                                int i3 = 0;
                                while (i3 < 16) {
                                    float f3 = fArr[i3];
                                    fArr4[i3] = ig4.A(fArr3[i3], f3, pow, f3);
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
                                iza.e(fArr5);
                                iza.c(fArr5, fArr6, fArr7);
                                iza.e(fArr7);
                                iza.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i4 = hzaVar.f - 1;
                                hzaVar.f = i4;
                                if (i4 <= 0) {
                                    System.arraycopy(hzaVar.i, 0, izaVar2.c, 0, 16);
                                    izaVar2.d = 0.0f;
                                    izaVar2.e = 0.0f;
                                    hzaVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(izaVar.d) <= 1.0E-4f && Math.abs(izaVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((izaVar.H == null ? c2 : c3) != 0) {
                            for (int i5 = 0; i5 < 6; i5++) {
                                Matrix.multiplyMV(izaVar.n, 0, izaVar.c, 0, izaVar.h[i5], 0);
                                izaVar.r[i5] = izaVar.n[c];
                            }
                            Arrays.sort(izaVar.s, new h01(izaVar, (byte) 8));
                            izaVar.invalidate();
                        }
                        if (izaVar.isAttachedToWindow()) {
                            return;
                        }
                        ol.e3(izaVar.J, 16L);
                        return;
                    }
                    izaVar.a();
                }
                c3 = c2;
                if ((izaVar.H == null ? c2 : c3) != 0) {
                }
                if (izaVar.isAttachedToWindow()) {
                }
                break;
            case 11:
                ((jza) this.b).invalidate();
                return;
            case 12:
                ((nza) this.b).invalidateSelf();
                return;
            case 13:
                l0b l0bVar = (l0b) this.b;
                eoa eoaVar = l0bVar.p0;
                af0[] af0VarArr = l0bVar.d;
                if (!af0VarArr[2 - l0bVar.y0].getImageReceiver().C()) {
                    ol.r(eoaVar);
                    ol.e3(eoaVar, 150L);
                    return;
                }
                rza rzaVar = l0bVar.b0;
                if (rzaVar != null && rzaVar.b == 1 && l0bVar.isAttachedToWindow()) {
                    ol.r(eoaVar);
                    ValueAnimator valueAnimator = l0bVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l0bVar.o0 = null;
                    }
                    int i6 = 1 - l0bVar.y0;
                    l0bVar.y0 = i6;
                    k79 y = af0VarArr[2 - i6].getImageReceiver().y();
                    k79 y2 = af0VarArr[l0bVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    l0bVar.d0.b();
                    int i7 = l0bVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = l0bVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) l0bVar.f0.b();
                    stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                    l0bVar.e(i7, stargiftattributebackdrop);
                    l0bVar.g(1, (TL_stars.starGiftAttributePattern) l0bVar.e0.b(), true);
                    l0bVar.a();
                    float f10 = l0bVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    l0bVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new i0b(l0bVar, (byte) 2));
                    l0bVar.o0.addListener(new k0b(l0bVar));
                    l0bVar.o0.setDuration(320L);
                    l0bVar.o0.setInterpolator(j63.h);
                    l0bVar.o0.start();
                    return;
                }
                return;
            case 14:
                e5b e5bVar = (e5b) this.b;
                if (e5bVar.V == null || e5bVar.b0 == -1) {
                    return;
                }
                e5bVar.o1("POSTED_ALIGN");
                e5bVar.V.a();
                return;
            case 15:
                ((zv4) this.b).setPaused(true);
                return;
            case 16:
                ((r9a[]) this.b)[0].dismiss();
                return;
            case 17:
                k11.u(((u4b) this.b).getContext(), of6.M0(2131744609, null));
                return;
            case 18:
                k11.u(((v4b) this.b).getContext(), of6.M0(2131744609, null));
                return;
            case 19:
                o7b o7bVar = (o7b) this.b;
                o7bVar.n0.a(o7bVar.k0.f0, o7bVar.l0.isAttachedToWindow());
                return;
            case 20:
                y7b y7bVar = (y7b) this.b;
                if (y7bVar.isShowing()) {
                    y7bVar.z0(true);
                    return;
                }
                return;
            case 21:
                ((uy3) this.b).o0(0);
                return;
            case 22:
                i8b i8bVar = (i8b) this.b;
                if (i8bVar.x) {
                    return;
                }
                i8bVar.E = 0.0f;
                return;
            case 23:
                gw6.d0(xgc.t0).d(2, null, ((c9b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 24:
                ((vab) this.b).b();
                return;
            case 25:
                bt3 bt3Var = (bt3) this.b;
                bt3Var.c(bt3Var.b);
                bt3Var.c = false;
                return;
            case 26:
                ((cfb) this.b).run();
                return;
            case 27:
                bk9 bk9Var = (bk9) this.b;
                bk9Var.c();
                bk9Var.a(true);
                return;
            case 28:
                ((bbb) this.b).a(null);
                return;
            default:
                ((icb) this.b).K();
                return;
        }
    }

    public /* synthetic */ eoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
