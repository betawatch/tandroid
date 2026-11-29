// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f79 extends df0 {
    public boolean H;
    public wm I;
    public ym J;
    public boolean K;
    public final /* synthetic */ h79 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f79(h79 h79Var, Context context) {
        super(context);
        this.L = h79Var;
        getImageReceiver().T(3);
    }

    @Override // df0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.b(this);
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.f(this);
        }
    }

    @Override // df0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.o(this);
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.d(this);
        }
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        wm wmVar = this.I;
        if (wmVar != null) {
            wmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(op7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        ym ymVar = this.J;
        if (ymVar != null) {
            ymVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            h79 h79Var = this.L;
            if (h79Var.a != 2 || h79Var.z) {
                getImageReceiver().y().I(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().I(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
