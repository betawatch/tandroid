// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uy0 extends View implements kvb {
    public final /* synthetic */ wy0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy0(wy0 wy0Var, Context context) {
        super(context);
        this.a = wy0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.n);
        setTranslationY(ul.n);
    }

    @Override // kvb
    public final void updateColors() {
        wy0 wy0Var = this.a;
        Paint paint = wy0Var.d;
        try {
            hz0 hz0Var = wy0Var.a;
            if (hz0Var != null) {
                int e = hz0Var.e(svb.x0(null, svb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    ul.q3(wy0Var, e, true, null);
                    ul.k3(wy0Var, ul.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
