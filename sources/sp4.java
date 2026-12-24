// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sp4 extends ViewGroup {
    public final /* synthetic */ tp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp4(tp4 tp4Var, Activity activity) {
        super(activity);
        this.a = tp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tp4 tp4Var = this.a;
        boolean z = tp4Var.d;
        if (z && p0c.e3 != null) {
            int M = z ? bm.M(3.0f) : 0;
            p0c.e3.setAlpha(xw7.d4);
            p0c.e3.setBounds(M - bm.M(2.0f), M - bm.M(1.0f), bm.M(2.0f) + (tp4Var.A - M), bm.M(2.0f) + (tp4Var.B - M));
            p0c.e3.draw(canvas);
            Paint paint = p0c.Q1;
            if (paint != null) {
                paint.setColor(p0c.v0(null, p0c.la, false));
                canvas.drawCircle(tp4Var.A / 2.0f, tp4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - bm.M(0.5f), p0c.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.a.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(r0.A / r0.k.getWidth(), r0.B / r0.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tp4 tp4Var = this.a;
        int M = tp4Var.d ? bm.M(3.0f) : 0;
        tp4Var.k.layout(M, M, tp4Var.A - M, tp4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        tp4 tp4Var = this.a;
        int M = (tp4Var.d ? bm.M(3.0f) : 0) << 1;
        tp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(tp4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(tp4Var.B - M, TLObject.FLAG_30));
    }
}
