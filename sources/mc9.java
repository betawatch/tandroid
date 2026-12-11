// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mc9 extends lf0 {
    public boolean H;
    public pm I;
    public rm J;
    public boolean K;
    public final /* synthetic */ oc9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc9(oc9 oc9Var, Context context) {
        super(context);
        this.L = oc9Var;
        getImageReceiver().T(3);
    }

    @Override // lf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.b(this);
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.f(this);
        }
    }

    @Override // lf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.o(this);
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.d(this);
        }
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        pm pmVar = this.I;
        if (pmVar != null) {
            pmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(ru7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        rm rmVar = this.J;
        if (rmVar != null) {
            rmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            oc9 oc9Var = this.L;
            if (oc9Var.a != 2 || oc9Var.z) {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
