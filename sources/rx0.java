// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rx0 extends View implements qrb {
    public final /* synthetic */ tx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(tx0 tx0Var, Context context) {
        super(context);
        this.a = tx0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.n);
        setTranslationY(hl.n);
    }

    @Override // qrb
    public final void updateColors() {
        tx0 tx0Var = this.a;
        Paint paint = tx0Var.d;
        try {
            ey0 ey0Var = tx0Var.a;
            if (ey0Var != null) {
                int e = ey0Var.e(xrb.w0(null, xrb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    hl.p3(tx0Var, e, true, null);
                    hl.j3(tx0Var, hl.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
