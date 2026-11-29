// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qy0 extends View implements tqb {
    public final /* synthetic */ sy0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy0(sy0 sy0Var, Context context) {
        super(context);
        this.a = sy0Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.n);
        setTranslationY(hm.n);
    }

    @Override // tqb
    public final void updateColors() {
        sy0 sy0Var = this.a;
        Paint paint = sy0Var.d;
        try {
            dz0 dz0Var = sy0Var.a;
            if (dz0Var != null) {
                int e = dz0Var.e(brb.w0(null, brb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    hm.o3(sy0Var, e, true, null);
                    hm.i3(sy0Var, hm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
