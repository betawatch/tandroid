// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cd9 extends cg0 {
    public boolean K;
    public cn L;
    public en M;
    public boolean N;
    public final /* synthetic */ ed9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd9(ed9 ed9Var, Context context) {
        super(context);
        this.O = ed9Var;
        getImageReceiver().R(3);
    }

    @Override // cg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        cn cnVar = this.L;
        if (cnVar != null) {
            cnVar.b(this);
        }
        en enVar = this.M;
        if (enVar != null) {
            enVar.f(this);
        }
    }

    @Override // cg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        cn cnVar = this.L;
        if (cnVar != null) {
            cnVar.o(this);
        }
        en enVar = this.M;
        if (enVar != null) {
            enVar.d(this);
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        cn cnVar = this.L;
        if (cnVar != null) {
            cnVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(yv7.d4);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        en enVar = this.M;
        if (enVar != null) {
            enVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            ed9 ed9Var = this.O;
            if (ed9Var.a != 2 || ed9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
