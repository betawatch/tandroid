// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oo4 extends ViewGroup {
    public final /* synthetic */ po4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo4(po4 po4Var, Activity activity) {
        super(activity);
        this.a = po4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        po4 po4Var = this.a;
        boolean z = po4Var.d;
        if (z && wtb.k3 != null) {
            int M = z ? ol.M(3.0f) : 0;
            wtb.k3.setAlpha(ds7.d4);
            wtb.k3.setBounds(M - ol.M(2.0f), M - ol.M(1.0f), ol.M(2.0f) + (po4Var.A - M), ol.M(2.0f) + (po4Var.B - M));
            wtb.k3.draw(canvas);
            Paint paint = wtb.S1;
            if (paint != null) {
                paint.setColor(wtb.w0(null, wtb.ra, false));
                canvas.drawCircle(po4Var.A / 2.0f, po4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - ol.M(0.5f), wtb.S1);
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
        po4 po4Var = this.a;
        int M = po4Var.d ? ol.M(3.0f) : 0;
        po4Var.k.layout(M, M, po4Var.A - M, po4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        po4 po4Var = this.a;
        int M = (po4Var.d ? ol.M(3.0f) : 0) << 1;
        po4Var.k.measure(View.MeasureSpec.makeMeasureSpec(po4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(po4Var.B - M, TLObject.FLAG_30));
    }
}
