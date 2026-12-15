// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        if (z && cyb.e3 != null) {
            int M = z ? bm.M(3.0f) : 0;
            cyb.e3.setAlpha(rv7.d4);
            cyb.e3.setBounds(M - bm.M(2.0f), M - bm.M(1.0f), bm.M(2.0f) + (tp4Var.A - M), bm.M(2.0f) + (tp4Var.B - M));
            cyb.e3.draw(canvas);
            Paint paint = cyb.Q1;
            if (paint != null) {
                paint.setColor(cyb.v0(null, cyb.la, false));
                canvas.drawCircle(tp4Var.A / 2.0f, tp4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - bm.M(0.5f), cyb.Q1);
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
