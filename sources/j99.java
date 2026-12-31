// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j99 extends wf0 {
    public boolean K;
    public en L;
    public gn M;
    public boolean N;
    public final /* synthetic */ l99 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j99(l99 l99Var, Context context) {
        super(context);
        this.O = l99Var;
        getImageReceiver().R(3);
    }

    @Override // wf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        en enVar = this.L;
        if (enVar != null) {
            enVar.b(this);
        }
        gn gnVar = this.M;
        if (gnVar != null) {
            gnVar.f(this);
        }
    }

    @Override // wf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = false;
        en enVar = this.L;
        if (enVar != null) {
            enVar.o(this);
        }
        gn gnVar = this.M;
        if (gnVar != null) {
            gnVar.d(this);
        }
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        en enVar = this.L;
        if (enVar != null) {
            enVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(ws7.d4);
            this.L.draw(canvas);
            this.K = true;
            return;
        }
        gn gnVar = this.M;
        if (gnVar != null) {
            gnVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.M.b(canvas);
            this.K = true;
            return;
        }
        if (getImageReceiver().x() != null && getImageReceiver().x().m0) {
            this.K = true;
        }
        if (!this.K && getImageReceiver().x() != null && !getImageReceiver().x().m0) {
            l99 l99Var = this.O;
            if (l99Var.a != 2 || l99Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
