// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class huc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wuc b;

    public /* synthetic */ huc(wuc wucVar, byte b) {
        this.a = b;
        this.b = wucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                wucVar.u0.b();
                break;
            case 1:
                wucVar.u0.b();
                break;
            case 2:
                wucVar.u0.b();
                break;
            case 3:
                euc eucVar = wucVar.a0;
                eucVar.d0 = false;
                eucVar.invalidate();
                break;
            case 4:
                wucVar.u0.b();
                break;
            case 5:
                wucVar.q0 = wucVar.p0;
                wucVar.y();
                break;
            case 6:
                wucVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                wucVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                wucVar.e.getLocationOnScreen(iArr);
                wucVar.e.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                wucVar.e.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                wucVar.h.getLocationOnScreen(iArr);
                wucVar.h.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                wucVar.h.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                wucVar.f.getLocationOnScreen(iArr);
                wucVar.f.setTranslationX(bm.M(42.0f) + (i - iArr[0]));
                wucVar.f.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                wucVar.n.getLocationOnScreen(iArr);
                wucVar.n.setTranslationX((((wucVar.f0.getWidth() + i) - iArr[0]) - bm.M(49.0f)) - bm.M(60.0f));
                wucVar.n.setTranslationY(bm.M(44.0f) + (i2 - iArr[1]));
                wucVar.n.setAlpha(1.0f);
                wucVar.e.setAlpha(1.0f);
                wucVar.h.setAlpha(1.0f);
                wucVar.f.setAlpha(1.0f);
                wucVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                wucVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                wucVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                wucVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                wucVar.u0.b();
                break;
            case 9:
                int i3 = goa.b1;
                if (i3 < 2) {
                    goa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", goa.b1);
                    edit.apply();
                    wucVar.O0.setTranslationY(wucVar.O.getY() + bm.M(36.0f));
                    wucVar.O0.w();
                    break;
                }
                break;
            case 10:
                wucVar.u0.b();
                break;
            case 11:
                wucVar.u0.setAlpha(1.0f);
                wucVar.u0.invalidate();
                ValueAnimator a = wucVar.a(true);
                wucVar.I.setAlpha(0.0f);
                wucVar.J.setAlpha(0.0f);
                wucVar.O.setAlpha(0.0f);
                wucVar.Y.setAlpha(0.0f);
                wucVar.j0.setAlpha(0.0f);
                wucVar.h0.setAlpha(0.0f);
                wucVar.i0.setAlpha(0.0f);
                wucVar.L.setAlpha(0.0f);
                wucVar.M0.setAlpha(0.0f);
                wucVar.Z.c0 = true;
                bm.g3(new hlc(wucVar, a, (byte) 26), 32L);
                break;
            case 12:
                wucVar.R0 = false;
                hxc hxcVar = wucVar.N0;
                boolean z = hxcVar != null && hxcVar.W;
                if (wucVar.z0 && wucVar.x0 && !wucVar.C0 && !z) {
                    wucVar.K0 = System.currentTimeMillis();
                    wucVar.r(false);
                    wucVar.q0 = wucVar.p0;
                    wucVar.y();
                    break;
                }
                break;
            case 13:
                if (wucVar.p0 == 3) {
                    wucVar.E.b(true, false);
                    gxc gxcVar = wucVar.w;
                    if (!gxcVar.S) {
                        gxcVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!wucVar.G0 && !wucVar.E0) {
                    wucVar.g();
                    break;
                }
                break;
        }
    }
}
