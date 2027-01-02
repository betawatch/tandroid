// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qy0 extends View implements xue {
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.n);
        setTranslationY(pm.n);
    }

    @Override // xue
    public final void updateColors() {
        sy0 sy0Var = this.a;
        Paint paint = sy0Var.d;
        try {
            ez0 ez0Var = sy0Var.a;
            if (ez0Var != null) {
                int e = ez0Var.e(eve.v0(null, eve.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    pm.t3(sy0Var, e, true, null);
                    pm.n3(sy0Var, pm.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
