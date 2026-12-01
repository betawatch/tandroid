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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hoa(by3 by3Var, int i) {
        this.a = (byte) 21;
        this.b = by3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0303 A[ADDED_TO_REGION, LOOP:1: B:104:0x0303->B:105:0x0305, LOOP_START, PHI: r8
      0x0303: PHI (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:103:0x0301, B:105:0x0305] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0300  */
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
                ((ioa) this.b).h();
                return;
            case 1:
                gs9 gs9Var = (gs9) this.b;
                synchronized (((ArrayDeque) gs9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) gs9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) gs9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 2:
                ((vra) this.b).V();
                return;
            case 3:
                return;
            case 4:
                ((tta) this.b).e();
                return;
            case 5:
                ((ewa) this.b).onBackPressed();
                return;
            case 6:
                lvc lvcVar = (lvc) this.b;
                hyc hycVar = lvcVar.c.p0;
                if (hycVar != null) {
                    TL_wallet.nftItem nftitem = lvcVar.b;
                    if (hycVar.B()) {
                        hycVar.e0(hycVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                mvc mvcVar = (mvc) this.b;
                hyc hycVar2 = mvcVar.b.p0;
                if (hycVar2 != null) {
                    hycVar2.d0(mvcVar.a);
                    return;
                }
                return;
            case 8:
                vya vyaVar = (vya) this.b;
                vyaVar.i0 = false;
                vyaVar.k0 = false;
                vyaVar.a(vyaVar.a0, vyaVar.b0, vyaVar.c0, vyaVar.d0);
                return;
            case 9:
                ((mya) this.b).invalidateSelf();
                return;
            case 10:
                pya pyaVar = (pya) this.b;
                oya oyaVar = pyaVar.I;
                if (oyaVar != null) {
                    float[] fArr = oyaVar.h;
                    pya pyaVar2 = oyaVar.a;
                    if (!oyaVar.e && (i = oyaVar.c) != 0) {
                        if (oyaVar.l) {
                            pyaVar2.a();
                        } else {
                            int F = yo8.F(((nya) oyaVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c3 = 2;
                                z = true;
                                pyaVar2.a();
                                int i2 = oyaVar.f - 1;
                                oyaVar.f = i2;
                                c2 = c3;
                                if (i2 <= 0) {
                                    oyaVar.b();
                                    c2 = c3;
                                }
                            } else if (F == 3) {
                                char c4 = 2;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (oyaVar.f / oyaVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(oyaVar.j * f) > 1.0E-4f || Math.abs(oyaVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = oyaVar.j * f;
                                    Objects.requireNonNull(pyaVar2);
                                    pya.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    pya.d(fArr2, fArr, fArr);
                                    pya.b(0.0f, 1.0f, oyaVar.k * f * 0.96f, fArr2);
                                    pya.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = oyaVar.i;
                                float[] fArr4 = pyaVar2.c;
                                int i3 = 0;
                                while (i3 < 16) {
                                    float f3 = fArr[i3];
                                    fArr4[i3] = of4.A(fArr3[i3], f3, pow, f3);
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
                                pya.e(fArr5);
                                pya.c(fArr5, fArr6, fArr7);
                                pya.e(fArr7);
                                pya.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[z ? 1 : 0] = fArr5[z ? 1 : 0];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[z ? 1 : 0];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[z ? 1 : 0];
                                fArr4[10] = fArr7[2];
                                int i4 = oyaVar.f - 1;
                                oyaVar.f = i4;
                                c2 = c4;
                                if (i4 <= 0) {
                                    System.arraycopy(oyaVar.i, 0, pyaVar2.c, 0, 16);
                                    pyaVar2.d = 0.0f;
                                    pyaVar2.e = 0.0f;
                                    oyaVar.b();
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
                    if (Math.abs(pyaVar.d) <= 1.0E-4f && Math.abs(pyaVar.e) <= 1.0E-4f) {
                        z2 = false;
                        c = c5;
                        if (pyaVar.H == null ? z : z2) {
                            for (int i5 = 0; i5 < 6; i5++) {
                                Matrix.multiplyMV(pyaVar.n, 0, pyaVar.c, 0, pyaVar.h[i5], 0);
                                pyaVar.r[i5] = pyaVar.n[c];
                            }
                            Arrays.sort(pyaVar.s, new vz0(pyaVar, (byte) 7));
                            pyaVar.invalidate();
                        }
                        if (pyaVar.isAttachedToWindow()) {
                            return;
                        }
                        gl.e3(pyaVar.J, 16L);
                        return;
                    }
                    pyaVar.a();
                    c2 = c5;
                }
                z2 = z ? 1 : 0;
                c = c2;
                if (pyaVar.H == null ? z : z2) {
                }
                if (pyaVar.isAttachedToWindow()) {
                }
                break;
            case 11:
                ((qya) this.b).invalidate();
                return;
            case 12:
                ((uya) this.b).invalidateSelf();
                return;
            case 13:
                sza szaVar = (sza) this.b;
                hoa hoaVar = szaVar.p0;
                ne0[] ne0VarArr = szaVar.d;
                if (!ne0VarArr[2 - szaVar.y0].getImageReceiver().C()) {
                    gl.r(hoaVar);
                    gl.e3(hoaVar, 150L);
                    return;
                }
                yya yyaVar = szaVar.b0;
                if (yyaVar != null && yyaVar.b == 1 && szaVar.isAttachedToWindow()) {
                    gl.r(hoaVar);
                    ValueAnimator valueAnimator = szaVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        szaVar.o0 = null;
                    }
                    int i6 = 1 - szaVar.y0;
                    szaVar.y0 = i6;
                    r69 y = ne0VarArr[2 - i6].getImageReceiver().y();
                    r69 y2 = ne0VarArr[szaVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.O(false, y.o());
                    }
                    szaVar.d0.b();
                    int i7 = szaVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = szaVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) szaVar.f0.b();
                    stargiftattributebackdropArr[i7] = stargiftattributebackdrop;
                    szaVar.e(i7, stargiftattributebackdrop);
                    szaVar.g(1, (TL_stars.starGiftAttributePattern) szaVar.e0.b(), true);
                    szaVar.a();
                    float f10 = szaVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    szaVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new pza(szaVar, (byte) 2));
                    szaVar.o0.addListener(new rza(szaVar));
                    szaVar.o0.setDuration(320L);
                    szaVar.o0.setInterpolator(q53.h);
                    szaVar.o0.start();
                    return;
                }
                return;
            case 14:
                l4b l4bVar = (l4b) this.b;
                if (l4bVar.V == null || l4bVar.b0 == -1) {
                    return;
                }
                l4bVar.n1("POSTED_ALIGN");
                l4bVar.V.a();
                return;
            case 15:
                ((hv4) this.b).setPaused(true);
                return;
            case 16:
                ((c9a[]) this.b)[0].dismiss();
                return;
            case 17:
                y01.u(((b4b) this.b).getContext(), ve6.M0(2131744615, null));
                return;
            case 18:
                y01.u(((c4b) this.b).getContext(), ve6.M0(2131744615, null));
                return;
            case 19:
                v6b v6bVar = (v6b) this.b;
                v6bVar.n0.a(v6bVar.k0.f0, v6bVar.l0.isAttachedToWindow());
                return;
            case 20:
                f7b f7bVar = (f7b) this.b;
                if (f7bVar.isShowing()) {
                    f7bVar.z0(true);
                    return;
                }
                return;
            case 21:
                ((by3) this.b).o0(0);
                return;
            case 22:
                p7b p7bVar = (p7b) this.b;
                if (p7bVar.x) {
                    return;
                }
                p7bVar.E = 0.0f;
                return;
            case 23:
                ov6.d0(bgc.t0).d(2, null, ((j8b) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 24:
                ((cab) this.b).b();
                return;
            case 25:
                is3 is3Var = (is3) this.b;
                is3Var.c(is3Var.b);
                is3Var.c = false;
                return;
            case 26:
                ((jeb) this.b).run();
                return;
            case 27:
                mj9 mj9Var = (mj9) this.b;
                mj9Var.c();
                mj9Var.a(true);
                return;
            case 28:
                ((iab) this.b).a(null);
                return;
            default:
                ((pbb) this.b).K();
                return;
        }
    }

    public /* synthetic */ hoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
