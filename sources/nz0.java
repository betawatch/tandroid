// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nz0 extends View implements c6c {
    public final /* synthetic */ pz0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(pz0 pz0Var, Context context) {
        super(context);
        this.a = pz0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.n);
        setTranslationY(cm.n);
    }

    @Override // c6c
    public final void updateColors() {
        pz0 pz0Var = this.a;
        Paint paint = pz0Var.d;
        try {
            a01 a01Var = pz0Var.a;
            if (a01Var != null) {
                int e = a01Var.e(j6c.v0(null, j6c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cm.r3(pz0Var, e, true, null);
                    cm.l3(pz0Var, cm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
