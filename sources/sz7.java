// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz7 b;
    public final /* synthetic */ mfa c;

    public /* synthetic */ sz7(wz7 wz7Var, mfa mfaVar, byte b) {
        this.a = b;
        this.b = wz7Var;
        this.c = mfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mfa mfaVar = this.c;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.c = mfaVar;
                RectF rectF = wz7Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    wz7Var.h = rectF;
                }
                wz7Var.c.a(rectF);
                dr8 dr8Var = wz7Var.a;
                if (dr8Var != null) {
                    dr8Var.a0();
                    break;
                }
                break;
            default:
                if (mfaVar != null && wz7Var.q == 0) {
                    wz7Var.q = zpb.b(wz7Var.g);
                }
                byte b2 = 0;
                if (wz7Var.H == (mfaVar != null)) {
                    if (mfaVar != wz7Var.d) {
                        wz7Var.d = mfaVar;
                        dr8 dr8Var2 = wz7Var.a;
                        if (dr8Var2 != null) {
                            dr8Var2.a0();
                            break;
                        }
                    }
                } else {
                    wz7Var.H = mfaVar != null;
                    ValueAnimator valueAnimator = wz7Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        wz7Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wz7Var.I, wz7Var.H ? 1.0f : 0.0f);
                    wz7Var.K = ofFloat;
                    ofFloat.addUpdateListener(new rz7(wz7Var, b2));
                    wz7Var.K.addListener(new vz7(wz7Var, b2));
                    wz7Var.K.setInterpolator(r53.h);
                    wz7Var.K.start();
                    wz7Var.d = mfaVar;
                    dr8 dr8Var3 = wz7Var.a;
                    if (dr8Var3 != null) {
                        dr8Var3.a0();
                    }
                    if (wz7Var.H) {
                        xx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
