// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ fpc(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.u0.b();
                break;
            case 1:
                vpcVar.u0.b();
                break;
            case 2:
                vpcVar.u0.b();
                break;
            case 3:
                cpc cpcVar = vpcVar.a0;
                cpcVar.d0 = false;
                cpcVar.invalidate();
                break;
            case 4:
                vpcVar.u0.b();
                break;
            case 5:
                vpcVar.q0 = vpcVar.p0;
                vpcVar.y();
                break;
            case 6:
                vpcVar.s();
                break;
            case 7:
                int[] iArr = new int[2];
                vpcVar.f0.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                vpcVar.e.getLocationOnScreen(iArr);
                vpcVar.e.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                vpcVar.e.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                vpcVar.h.getLocationOnScreen(iArr);
                vpcVar.h.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                vpcVar.h.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                vpcVar.f.getLocationOnScreen(iArr);
                vpcVar.f.setTranslationX(gl.M(42.0f) + (i - iArr[0]));
                vpcVar.f.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                vpcVar.n.getLocationOnScreen(iArr);
                vpcVar.n.setTranslationX((((vpcVar.f0.getWidth() + i) - iArr[0]) - gl.M(49.0f)) - gl.M(60.0f));
                vpcVar.n.setTranslationY(gl.M(44.0f) + (i2 - iArr[1]));
                vpcVar.n.setAlpha(1.0f);
                vpcVar.e.setAlpha(1.0f);
                vpcVar.h.setAlpha(1.0f);
                vpcVar.f.setAlpha(1.0f);
                vpcVar.n.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vpcVar.e.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vpcVar.h.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                vpcVar.f.animate().setStartDelay(0L).translationY(0.0f).setInterpolator(new LinearInterpolator()).translationX(0.0f).setDuration(200L).start();
                break;
            case 8:
                vpcVar.u0.b();
                break;
            case 9:
                int i3 = wja.b1;
                if (i3 < 2) {
                    wja.b1 = i3 + 1;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", wja.b1);
                    edit.apply();
                    vpcVar.O0.setTranslationY(vpcVar.O.getY() + gl.M(36.0f));
                    vpcVar.O0.w();
                    break;
                }
                break;
            case 10:
                vpcVar.u0.b();
                break;
            case 11:
                vpcVar.u0.setAlpha(1.0f);
                vpcVar.u0.invalidate();
                ValueAnimator a = vpcVar.a(true);
                vpcVar.I.setAlpha(0.0f);
                vpcVar.J.setAlpha(0.0f);
                vpcVar.O.setAlpha(0.0f);
                vpcVar.Y.setAlpha(0.0f);
                vpcVar.j0.setAlpha(0.0f);
                vpcVar.h0.setAlpha(0.0f);
                vpcVar.i0.setAlpha(0.0f);
                vpcVar.L.setAlpha(0.0f);
                vpcVar.M0.setAlpha(0.0f);
                vpcVar.Z.c0 = true;
                gl.e3(new olc(vpcVar, a, (byte) 5), 32L);
                break;
            case 12:
                vpcVar.R0 = false;
                fsc fscVar = vpcVar.N0;
                boolean z = fscVar != null && fscVar.W;
                if (vpcVar.z0 && vpcVar.x0 && !vpcVar.C0 && !z) {
                    vpcVar.K0 = System.currentTimeMillis();
                    vpcVar.r(false);
                    vpcVar.q0 = vpcVar.p0;
                    vpcVar.y();
                    break;
                }
                break;
            case 13:
                if (vpcVar.p0 == 3) {
                    vpcVar.E.b(true, false);
                    esc escVar = vpcVar.w;
                    if (!escVar.S) {
                        escVar.S = true;
                        break;
                    }
                }
                break;
            default:
                if (!vpcVar.G0 && !vpcVar.E0) {
                    vpcVar.g();
                    break;
                }
                break;
        }
    }
}
