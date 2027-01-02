// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u59 extends vf0 {
    public boolean K;
    public en L;
    public gn M;
    public boolean N;
    public final /* synthetic */ w59 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u59(w59 w59Var, Context context) {
        super(context);
        this.O = w59Var;
        getImageReceiver().R(3);
    }

    @Override // vf0, android.view.View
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

    @Override // vf0, android.view.View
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

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        en enVar = this.L;
        if (enVar != null) {
            enVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.L.setAlpha(jq7.d4);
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
            w59 w59Var = this.O;
            if (w59Var.a != 2 || w59Var.z) {
                getImageReceiver().x().J(0, false, false);
                getImageReceiver().x().start();
            } else {
                getImageReceiver().x().J(getImageReceiver().x().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
