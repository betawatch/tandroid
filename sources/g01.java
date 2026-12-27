// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g01 extends View implements hrd {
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

    @Override // hrd
    public final void updateColors() {
        i01 i01Var = this.a;
        Paint paint = i01Var.d;
        try {
            u01 u01Var = i01Var.a;
            if (u01Var != null) {
                int e = u01Var.e(ord.v0(null, ord.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    an.t3(i01Var, e, true, null);
                    an.n3(i01Var, an.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
