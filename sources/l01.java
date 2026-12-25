// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l01 extends View implements w6c {
    public final /* synthetic */ n01 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l01(n01 n01Var, Context context) {
        super(context);
        this.a = n01Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.n);
        setTranslationY(cn.n);
    }

    @Override // w6c
    public final void updateColors() {
        n01 n01Var = this.a;
        Paint paint = n01Var.d;
        try {
            z01 z01Var = n01Var.a;
            if (z01Var != null) {
                int e = z01Var.e(d7c.v0(null, d7c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cn.s3(n01Var, e, true, null);
                    cn.m3(n01Var, cn.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
