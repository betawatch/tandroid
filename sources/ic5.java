// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ic5 extends xk8 {
    public final /* synthetic */ td5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic5(td5 td5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = td5Var;
    }

    @Override // xk8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        td5 td5Var = this.T;
        qb5 qb5Var = td5Var.h1;
        sb5 sb5Var = td5Var.o4;
        if (f > 0.0f) {
            float x = td5Var.b.getX() + sb5Var.getX();
            float y = td5Var.b.getY() + sb5Var.getY();
            RectF rectF = ul.P;
            rectF.set(x, y, qb5Var.getMeasuredWidth() + x, qb5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            sb5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // xk8
    public final void f() {
        qb5 qb5Var = this.T.h1;
        super.f();
        for (int i = 0; i < qb5Var.getChildCount(); i++) {
            qb5Var.getChildAt(i).invalidate();
        }
    }
}
