// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qb9 extends gf0 {
    public boolean H;
    public jm I;
    public lm J;
    public boolean K;
    public final /* synthetic */ sb9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb9(sb9 sb9Var, Context context) {
        super(context);
        this.L = sb9Var;
        getImageReceiver().T(3);
    }

    @Override // gf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.b(this);
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.f(this);
        }
    }

    @Override // gf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.o(this);
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.d(this);
        }
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        jm jmVar = this.I;
        if (jmVar != null) {
            jmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(yt7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        lm lmVar = this.J;
        if (lmVar != null) {
            lmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            sb9 sb9Var = this.L;
            if (sb9Var.a != 2 || sb9Var.z) {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
