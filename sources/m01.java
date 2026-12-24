// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m01 extends View implements e8c {
    public final /* synthetic */ o01 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m01(o01 o01Var, Context context) {
        super(context);
        this.a = o01Var;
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

    @Override // e8c
    public final void updateColors() {
        o01 o01Var = this.a;
        Paint paint = o01Var.d;
        try {
            a11 a11Var = o01Var.a;
            if (a11Var != null) {
                int e = a11Var.e(l8c.v0(null, l8c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cn.s3(o01Var, e, true, null);
                    cn.m3(o01Var, cn.B(e) >= 0.721f);
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
