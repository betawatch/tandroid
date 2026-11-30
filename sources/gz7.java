// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz7 b;
    public final /* synthetic */ gfa c;

    public /* synthetic */ gz7(kz7 kz7Var, gfa gfaVar, byte b) {
        this.a = b;
        this.b = kz7Var;
        this.c = gfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfa gfaVar = this.c;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.c = gfaVar;
                RectF rectF = kz7Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    kz7Var.h = rectF;
                }
                kz7Var.c.a(rectF);
                ui4 ui4Var = kz7Var.a;
                if (ui4Var != null) {
                    ui4Var.v();
                    break;
                }
                break;
            default:
                if (gfaVar != null && kz7Var.q == 0) {
                    kz7Var.q = opb.b(kz7Var.g);
                }
                byte b2 = 0;
                if (kz7Var.H == (gfaVar != null)) {
                    if (gfaVar != kz7Var.d) {
                        kz7Var.d = gfaVar;
                        ui4 ui4Var2 = kz7Var.a;
                        if (ui4Var2 != null) {
                            ui4Var2.v();
                            break;
                        }
                    }
                } else {
                    kz7Var.H = gfaVar != null;
                    ValueAnimator valueAnimator = kz7Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        kz7Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(kz7Var.I, kz7Var.H ? 1.0f : 0.0f);
                    kz7Var.K = ofFloat;
                    ofFloat.addUpdateListener(new fz7(kz7Var, b2));
                    kz7Var.K.addListener(new jz7(kz7Var, b2));
                    kz7Var.K.setInterpolator(t43.h);
                    kz7Var.K.start();
                    kz7Var.d = gfaVar;
                    ui4 ui4Var3 = kz7Var.a;
                    if (ui4Var3 != null) {
                        ui4Var3.v();
                    }
                    if (kz7Var.H) {
                        yw0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
