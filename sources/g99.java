// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g99 extends ne0 {
    public boolean H;
    public vl I;
    public xl J;
    public boolean K;
    public final /* synthetic */ i99 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g99(i99 i99Var, Context context) {
        super(context);
        this.L = i99Var;
        getImageReceiver().T(3);
    }

    @Override // ne0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        vl vlVar = this.I;
        if (vlVar != null) {
            vlVar.b(this);
        }
        xl xlVar = this.J;
        if (xlVar != null) {
            xlVar.f(this);
        }
    }

    @Override // ne0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        vl vlVar = this.I;
        if (vlVar != null) {
            vlVar.o(this);
        }
        xl xlVar = this.J;
        if (xlVar != null) {
            xlVar.d(this);
        }
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        vl vlVar = this.I;
        if (vlVar != null) {
            vlVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(nr7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        xl xlVar = this.J;
        if (xlVar != null) {
            xlVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            i99 i99Var = this.L;
            if (i99Var.a != 2 || i99Var.z) {
                getImageReceiver().y().I(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().I(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
