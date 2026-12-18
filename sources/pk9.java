// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pk9 extends xf0 {
    public boolean K;
    public rm L;
    public tm M;
    public boolean N;
    public final /* synthetic */ rk9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk9(rk9 rk9Var, Context context) {
        super(context);
        this.O = rk9Var;
        getImageReceiver().R(3);
    }

    @Override // xf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.b(this);
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.f(this);
        }
    }

    @Override // xf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.o(this);
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.d(this);
        }
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        rm rmVar = this.L;
        if (rmVar != null) {
            rmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(v18.d4);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        tm tmVar = this.M;
        if (tmVar != null) {
            tmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            rk9 rk9Var = this.O;
            if (rk9Var.a != 2 || rk9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
