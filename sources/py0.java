// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class py0 extends View implements ptb {
    public final /* synthetic */ ry0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py0(ry0 ry0Var, Context context) {
        super(context);
        this.a = ry0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.n);
        setTranslationY(pl.n);
    }

    @Override // ptb
    public final void updateColors() {
        ry0 ry0Var = this.a;
        Paint paint = ry0Var.d;
        try {
            cz0 cz0Var = ry0Var.a;
            if (cz0Var != null) {
                int e = cz0Var.e(wtb.w0(null, wtb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    pl.q3(ry0Var, e, true, null);
                    pl.k3(ry0Var, pl.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
