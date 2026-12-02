// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqc b;

    public /* synthetic */ aqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                qqcVar.u0.b();
                break;
            case 1:
                qqcVar.u0.b();
                break;
            case 2:
                qqcVar.u0.b();
                break;
            case 3:
                xpc xpcVar = qqcVar.a0;
                xpcVar.d0 = false;
                xpcVar.invalidate();
                break;
            case 4:
                qqcVar.u0.b();
                break;
            case 5:
                qqcVar.q0 = qqcVar.p0;
                qqcVar.y();
                break;
            case 6:
                qqcVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                qqcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                qqcVar.e.getLocationOnScreen(iArr);
                qqcVar.e.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                qqcVar.e.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                qqcVar.h.getLocationOnScreen(iArr);
                qqcVar.h.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                qqcVar.h.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                qqcVar.f.getLocationOnScreen(iArr);
                qqcVar.f.setTranslationX(ol.M(42.0f) + (i - iArr[0]));
                qqcVar.f.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                qqcVar.n.getLocationOnScreen(iArr);
                qqcVar.n.setTranslationX((((qqcVar.f0.getWidth() + i) - iArr[0]) - ol.M(49.0f)) - ol.M(60.0f));
                qqcVar.n.setTranslationY(ol.M(44.0f) + (i2 - iArr[1]));
                qqcVar.n.setAlpha(1.0f);
                qqcVar.e.setAlpha(1.0f);
                qqcVar.h.setAlpha(1.0f);
                qqcVar.f.setAlpha(1.0f);
                qqcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                qqcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                qqcVar.u0.b();
                break;
            case 9:
                int i3 = mka.a1;
                if (i3 < 2) {
                    mka.a1 = i3 + 1;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", mka.a1);
                    edit.apply();
                    qqcVar.O0.setTranslationY(qqcVar.O.getY() + ol.M(36.0f));
                    qqcVar.O0.w();
                    break;
                }
                break;
            case 10:
                qqcVar.u0.b();
                break;
            case 11:
                qqcVar.u0.setAlpha(1.0f);
                qqcVar.u0.invalidate();
                ValueAnimator a = qqcVar.a(true);
                qqcVar.I.setAlpha(0.0f);
                qqcVar.J.setAlpha(0.0f);
                qqcVar.O.setAlpha(0.0f);
                qqcVar.Y.setAlpha(0.0f);
                qqcVar.j0.setAlpha(0.0f);
                qqcVar.h0.setAlpha(0.0f);
                qqcVar.i0.setAlpha(0.0f);
                qqcVar.L.setAlpha(0.0f);
                qqcVar.M0.setAlpha(0.0f);
                qqcVar.Z.c0 = true;
                ol.e3(new jmc(qqcVar, a, (byte) 5), 32L);
                break;
            case 12:
                qqcVar.R0 = false;
                atc atcVar = qqcVar.N0;
                boolean z = atcVar != null && atcVar.W;
                if (qqcVar.z0 && qqcVar.x0 && !qqcVar.C0 && !z) {
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.r(false);
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    break;
                }
                break;
            case 13:
                if (qqcVar.p0 == 3) {
                    qqcVar.E.b(true, false);
                    zsc zscVar = qqcVar.w;
                    if (!zscVar.S) {
                        zscVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!qqcVar.G0 && !qqcVar.E0) {
                    qqcVar.g();
                    break;
                }
                break;
        }
    }
}
