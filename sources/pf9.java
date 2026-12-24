// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pf9 extends mf0 {
    public boolean H;
    public qm I;
    public sm J;
    public boolean K;
    public final /* synthetic */ rf9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf9(rf9 rf9Var, Context context) {
        super(context);
        this.L = rf9Var;
        getImageReceiver().R(3);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.b(this);
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.f(this);
        }
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.o(this);
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.d(this);
        }
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        qm qmVar = this.I;
        if (qmVar != null) {
            qmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(xw7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        sm smVar = this.J;
        if (smVar != null) {
            smVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().j0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().x() != null && !getImageReceiver().x().j0) {
            rf9 rf9Var = this.L;
            if (rf9Var.a != 2 || rf9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
