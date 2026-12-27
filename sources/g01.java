// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g01 extends View implements ypd {
    public final /* synthetic */ i01 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g01(i01 i01Var, Context context) {
        super(context);
        this.a = i01Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.n);
        setTranslationY(an.n);
    }

    @Override // ypd
    public final void updateColors() {
        i01 i01Var = this.a;
        Paint paint = i01Var.d;
        try {
            u01 u01Var = i01Var.a;
            if (u01Var != null) {
                int e = u01Var.e(fqd.v0(null, fqd.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    an.t3(i01Var, e, true, null);
                    an.n3(i01Var, an.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
