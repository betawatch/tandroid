// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jqe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqe b;

    public /* synthetic */ jqe(yqe yqeVar, byte b) {
        this.a = b;
        this.b = yqeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yqe yqeVar = this.b;
        switch (b) {
            case 0:
                yqeVar.x0.b();
                break;
            case 1:
                yqeVar.x0.b();
                break;
            case 2:
                yqeVar.x0.b();
                break;
            case 3:
                gqe gqeVar = yqeVar.d0;
                gqeVar.g0 = false;
                gqeVar.invalidate();
                break;
            case 4:
                yqeVar.x0.b();
                break;
            case 5:
                yqeVar.t0 = yqeVar.s0;
                yqeVar.y();
                break;
            case 6:
                yqeVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                yqeVar.i0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                yqeVar.e.getLocationOnScreen(iArr);
                yqeVar.e.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                yqeVar.e.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                yqeVar.h.getLocationOnScreen(iArr);
                yqeVar.h.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                yqeVar.h.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                yqeVar.f.getLocationOnScreen(iArr);
                yqeVar.f.setTranslationX(an.M(42.0f) + (i - iArr[0]));
                yqeVar.f.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                yqeVar.n.getLocationOnScreen(iArr);
                yqeVar.n.setTranslationX((((yqeVar.i0.getWidth() + i) - iArr[0]) - an.M(49.0f)) - an.M(60.0f));
                yqeVar.n.setTranslationY(an.M(44.0f) + (i2 - iArr[1]));
                yqeVar.n.setAlpha(1.0f);
                yqeVar.e.setAlpha(1.0f);
                yqeVar.h.setAlpha(1.0f);
                yqeVar.f.setAlpha(1.0f);
                yqeVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yqeVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yqeVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                yqeVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                yqeVar.x0.b();
                break;
            case 9:
                int i3 = pxa.b1;
                if (i3 < 2) {
                    pxa.b1 = i3 + 1;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", pxa.b1);
                    edit.apply();
                    yqeVar.R0.setTranslationY(yqeVar.R.getY() + an.M(36.0f));
                    yqeVar.R0.y();
                    break;
                }
                break;
            case 10:
                yqeVar.x0.b();
                break;
            case 11:
                yqeVar.x0.setAlpha(1.0f);
                yqeVar.x0.invalidate();
                ValueAnimator a = yqeVar.a(true);
                yqeVar.L.setAlpha(0.0f);
                yqeVar.M.setAlpha(0.0f);
                yqeVar.R.setAlpha(0.0f);
                yqeVar.b0.setAlpha(0.0f);
                yqeVar.m0.setAlpha(0.0f);
                yqeVar.k0.setAlpha(0.0f);
                yqeVar.l0.setAlpha(0.0f);
                yqeVar.O.setAlpha(0.0f);
                yqeVar.P0.setAlpha(0.0f);
                yqeVar.c0.f0 = true;
                an.i3(new mge(yqeVar, a, (byte) 28), 32L);
                break;
            case 12:
                yqeVar.U0 = false;
                nte nteVar = yqeVar.Q0;
                boolean z = nteVar != null && nteVar.c0;
                if (yqeVar.C0 && yqeVar.A0 && !yqeVar.F0 && !z) {
                    yqeVar.N0 = System.currentTimeMillis();
                    yqeVar.r(false);
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    break;
                }
                break;
            case 13:
                if (yqeVar.s0 == 3) {
                    yqeVar.H.b(true, false);
                    mte mteVar = yqeVar.w;
                    if (!mteVar.V) {
                        mteVar.V = true;
                        break;
                    }
                }
                break;
            default:
                if (!yqeVar.J0 && !yqeVar.H0) {
                    yqeVar.g();
                    break;
                }
                break;
        }
    }
}
