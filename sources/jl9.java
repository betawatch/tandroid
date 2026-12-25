// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jl9 extends yg0 {
    public boolean K;
    public rn L;
    public tn M;
    public boolean N;
    public final /* synthetic */ ll9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl9(ll9 ll9Var, Context context) {
        super(context);
        this.O = ll9Var;
        getImageReceiver().R(3);
    }

    @Override // yg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.b(this);
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.f(this);
        }
    }

    @Override // yg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.o(this);
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.d(this);
        }
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        rn rnVar = this.L;
        if (rnVar != null) {
            rnVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(v28.d4);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        tn tnVar = this.M;
        if (tnVar != null) {
            tnVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            ll9 ll9Var = this.O;
            if (ll9Var.a != 2 || ll9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
