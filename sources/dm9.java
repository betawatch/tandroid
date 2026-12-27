// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dm9 extends vg0 {
    public boolean K;
    public pn L;
    public rn M;
    public boolean N;
    public final /* synthetic */ fm9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm9(fm9 fm9Var, Context context) {
        super(context);
        this.O = fm9Var;
        getImageReceiver().R(3);
    }

    @Override // vg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.b(this);
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.f(this);
        }
    }

    @Override // vg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.o(this);
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.d(this);
        }
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        pn pnVar = this.L;
        if (pnVar != null) {
            pnVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(e38.d4);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        rn rnVar = this.M;
        if (rnVar != null) {
            rnVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            fm9 fm9Var = this.O;
            if (fm9Var.a != 2 || fm9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
