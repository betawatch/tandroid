// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsc b;

    public /* synthetic */ gsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                vscVar.u0.b();
                break;
            case 1:
                vscVar.u0.b();
                break;
            case 2:
                vscVar.u0.b();
                break;
            case 3:
                dsc dscVar = vscVar.a0;
                dscVar.d0 = false;
                dscVar.invalidate();
                break;
            case 4:
                vscVar.u0.b();
                break;
            case 5:
                vscVar.q0 = vscVar.p0;
                vscVar.y();
                break;
            case 6:
                vscVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                vscVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                vscVar.e.getLocationOnScreen(iArr);
                vscVar.e.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.e.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.h.getLocationOnScreen(iArr);
                vscVar.h.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.h.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.f.getLocationOnScreen(iArr);
                vscVar.f.setTranslationX(am.M(42.0f) + (i - iArr[0]));
                vscVar.f.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.n.getLocationOnScreen(iArr);
                vscVar.n.setTranslationX((((vscVar.f0.getWidth() + i) - iArr[0]) - am.M(49.0f)) - am.M(60.0f));
                vscVar.n.setTranslationY(am.M(44.0f) + (i2 - iArr[1]));
                vscVar.n.setAlpha(1.0f);
                vscVar.e.setAlpha(1.0f);
                vscVar.h.setAlpha(1.0f);
                vscVar.f.setAlpha(1.0f);
                vscVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vscVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                vscVar.u0.b();
                break;
            case 9:
                int i3 = uma.a1;
                if (i3 < 2) {
                    uma.a1 = i3 + 1;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", uma.a1);
                    edit.apply();
                    vscVar.O0.setTranslationY(vscVar.O.getY() + am.M(36.0f));
                    vscVar.O0.w();
                    break;
                }
                break;
            case 10:
                vscVar.u0.b();
                break;
            case 11:
                vscVar.u0.setAlpha(1.0f);
                vscVar.u0.invalidate();
                ValueAnimator a = vscVar.a(true);
                vscVar.I.setAlpha(0.0f);
                vscVar.J.setAlpha(0.0f);
                vscVar.O.setAlpha(0.0f);
                vscVar.Y.setAlpha(0.0f);
                vscVar.j0.setAlpha(0.0f);
                vscVar.h0.setAlpha(0.0f);
                vscVar.i0.setAlpha(0.0f);
                vscVar.L.setAlpha(0.0f);
                vscVar.M0.setAlpha(0.0f);
                vscVar.Z.c0 = true;
                am.g3(new hjc(vscVar, a, (byte) 26), 32L);
                break;
            case 12:
                vscVar.R0 = false;
                fvc fvcVar = vscVar.N0;
                boolean z = fvcVar != null && fvcVar.W;
                if (vscVar.z0 && vscVar.x0 && !vscVar.C0 && !z) {
                    vscVar.K0 = System.currentTimeMillis();
                    vscVar.r(false);
                    vscVar.q0 = vscVar.p0;
                    vscVar.y();
                    break;
                }
                break;
            case 13:
                if (vscVar.p0 == 3) {
                    vscVar.E.b(true, false);
                    evc evcVar = vscVar.w;
                    if (!evcVar.S) {
                        evcVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!vscVar.G0 && !vscVar.E0) {
                    vscVar.g();
                    break;
                }
                break;
        }
    }
}
