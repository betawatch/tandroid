// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class aa9 extends bf0 {
    public boolean H;
    public em I;
    public gm J;
    public boolean K;
    public final /* synthetic */ ca9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa9(ca9 ca9Var, Context context) {
        super(context);
        this.L = ca9Var;
        getImageReceiver().T(3);
    }

    @Override // bf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        em emVar = this.I;
        if (emVar != null) {
            emVar.b(this);
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.f(this);
        }
    }

    @Override // bf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        em emVar = this.I;
        if (emVar != null) {
            emVar.o(this);
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.d(this);
        }
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        em emVar = this.I;
        if (emVar != null) {
            emVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(es7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        gm gmVar = this.J;
        if (gmVar != null) {
            gmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            ca9 ca9Var = this.L;
            if (ca9Var.a != 2 || ca9Var.z) {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
