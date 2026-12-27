// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uoe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpe b;

    public /* synthetic */ uoe(jpe jpeVar, byte b) {
        this.a = b;
        this.b = jpeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jpe jpeVar = this.b;
        switch (b) {
            case 0:
                jpeVar.x0.b();
                break;
            case 1:
                jpeVar.x0.b();
                break;
            case 2:
                jpeVar.x0.b();
                break;
            case 3:
                roe roeVar = jpeVar.d0;
                roeVar.g0 = false;
                roeVar.invalidate();
                break;
            case 4:
                jpeVar.x0.b();
                break;
            case 5:
                jpeVar.t0 = jpeVar.s0;
                jpeVar.y();
                break;
            case 6:
                jpeVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                jpeVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                jpeVar.e.getLocationOnScreen(iArr);
                jpeVar.e.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                jpeVar.e.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                jpeVar.h.getLocationOnScreen(iArr);
                jpeVar.h.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                jpeVar.h.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                jpeVar.f.getLocationOnScreen(iArr);
                jpeVar.f.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                jpeVar.f.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                jpeVar.n.getLocationOnScreen(iArr);
                jpeVar.n.setTranslationX((((jpeVar.i0.getWidth() + i) - iArr[0]) - an.M(49.0f)) - an.M(60.0f));
                jpeVar.n.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                jpeVar.n.setAlpha(1.0f);
                jpeVar.e.setAlpha(1.0f);
                jpeVar.h.setAlpha(1.0f);
                jpeVar.f.setAlpha(1.0f);
                jpeVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jpeVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jpeVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                jpeVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                jpeVar.x0.b();
                break;
            case 9:
                int i3 = pwa.b1;
                if (i3 < 2) {
                    pwa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", pwa.b1);
                    edit.apply();
                    jpeVar.R0.setTranslationY(jpeVar.R.getY() + an.M(36.0f));
                    jpeVar.R0.y();
                    break;
                }
                break;
            case 10:
                jpeVar.x0.b();
                break;
            case 11:
                jpeVar.x0.setAlpha(1.0f);
                jpeVar.x0.invalidate();
                ValueAnimator a = jpeVar.a(true);
                jpeVar.L.setAlpha(0.0f);
                jpeVar.M.setAlpha(0.0f);
                jpeVar.R.setAlpha(0.0f);
                jpeVar.b0.setAlpha(0.0f);
                jpeVar.m0.setAlpha(0.0f);
                jpeVar.k0.setAlpha(0.0f);
                jpeVar.l0.setAlpha(0.0f);
                jpeVar.O.setAlpha(0.0f);
                jpeVar.P0.setAlpha(0.0f);
                jpeVar.c0.f0 = true;
                an.i3(new hfe((Object) jpeVar, (Object) a, (byte) 25), 32L);
                break;
            case 12:
                jpeVar.U0 = false;
                yre yreVar = jpeVar.Q0;
                boolean z = yreVar != null && yreVar.c0;
                if (jpeVar.C0 && jpeVar.A0 && !jpeVar.F0 && !z) {
                    jpeVar.N0 = System.currentTimeMillis();
                    jpeVar.r(false);
                    jpeVar.t0 = jpeVar.s0;
                    jpeVar.y();
                    break;
                }
                break;
            case 13:
                if (jpeVar.s0 == 3) {
                    jpeVar.H.b(true, false);
                    xre xreVar = jpeVar.w;
                    if (!xreVar.V) {
                        xreVar.V = true;
                        break;
                    }
                }
                break;
            default:
                if (!jpeVar.J0 && !jpeVar.H0) {
                    jpeVar.g();
                    break;
                }
                break;
        }
    }
}
