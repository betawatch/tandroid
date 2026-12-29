// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ue9 extends cg0 {
    public boolean K;
    public cn L;
    public en M;
    public boolean N;
    public final /* synthetic */ we9 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue9(we9 we9Var, Context context) {
        super(context);
        this.O = we9Var;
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
            this.L.setAlpha(ex7.d4);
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
            we9 we9Var = this.O;
            if (we9Var.a != 2 || we9Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
