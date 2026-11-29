// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class anc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnc b;

    public /* synthetic */ anc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pnc pncVar = this.b;
        switch (b) {
            case 0:
                pncVar.u0.b();
                break;
            case 1:
                pncVar.u0.b();
                break;
            case 2:
                pncVar.u0.b();
                break;
            case 3:
                wmc wmcVar = pncVar.a0;
                wmcVar.d0 = false;
                wmcVar.invalidate();
                break;
            case 4:
                pncVar.u0.b();
                break;
            case 5:
                pncVar.q0 = pncVar.p0;
                pncVar.y();
                break;
            case 6:
                pncVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                pncVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                pncVar.e.getLocationOnScreen(iArr);
                pncVar.e.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.e.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.h.getLocationOnScreen(iArr);
                pncVar.h.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.h.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.f.getLocationOnScreen(iArr);
                pncVar.f.setTranslationX(hm.L(42.0f) + (i - iArr[0]));
                pncVar.f.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.n.getLocationOnScreen(iArr);
                pncVar.n.setTranslationX((((pncVar.f0.getWidth() + i) - iArr[0]) - hm.L(49.0f)) - hm.L(60.0f));
                pncVar.n.setTranslationY(hm.L(44.0f) + (i2 - iArr[1]));
                pncVar.n.setAlpha(1.0f);
                pncVar.e.setAlpha(1.0f);
                pncVar.h.setAlpha(1.0f);
                pncVar.f.setAlpha(1.0f);
                pncVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                pncVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                pncVar.u0.b();
                break;
            case 9:
                int i3 = rha.b1;
                if (i3 < 2) {
                    rha.b1 = i3 + 1;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", rha.b1);
                    edit.apply();
                    pncVar.O0.setTranslationY(pncVar.O.getY() + hm.L(36.0f));
                    pncVar.O0.w();
                    break;
                }
                break;
            case 10:
                pncVar.u0.b();
                break;
            case 11:
                pncVar.u0.setAlpha(1.0f);
                pncVar.u0.invalidate();
                ValueAnimator a = pncVar.a(true);
                pncVar.I.setAlpha(0.0f);
                pncVar.J.setAlpha(0.0f);
                pncVar.O.setAlpha(0.0f);
                pncVar.Y.setAlpha(0.0f);
                pncVar.j0.setAlpha(0.0f);
                pncVar.h0.setAlpha(0.0f);
                pncVar.i0.setAlpha(0.0f);
                pncVar.L.setAlpha(0.0f);
                pncVar.M0.setAlpha(0.0f);
                pncVar.Z.c0 = true;
                hm.d3(new xmc(pncVar, a, r5), 32L);
                break;
            case 12:
                pncVar.R0 = false;
                aqc aqcVar = pncVar.N0;
                r5 = (aqcVar == null || !aqcVar.W) ? (byte) 0 : (byte) 1;
                if (pncVar.z0 && pncVar.x0 && !pncVar.C0 && r5 == 0) {
                    pncVar.K0 = System.currentTimeMillis();
                    pncVar.r(false);
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    break;
                }
                break;
            case 13:
                if (pncVar.p0 == 3) {
                    pncVar.E.b(true, false);
                    zpc zpcVar = pncVar.w;
                    if (!zpcVar.S) {
                        zpcVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!pncVar.G0 && !pncVar.E0) {
                    pncVar.g();
                    break;
                }
                break;
        }
    }
}
