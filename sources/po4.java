// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class po4 extends ViewGroup {
    public final /* synthetic */ qo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po4(qo4 qo4Var, Activity activity) {
        super(activity);
        this.a = qo4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qo4 qo4Var = this.a;
        boolean z = qo4Var.d;
        if (z && xtb.k3 != null) {
            int M = z ? ol.M(3.0f) : 0;
            xtb.k3.setAlpha(es7.d4);
            xtb.k3.setBounds(M - ol.M(2.0f), M - ol.M(1.0f), ol.M(2.0f) + (qo4Var.A - M), ol.M(2.0f) + (qo4Var.B - M));
            xtb.k3.draw(canvas);
            Paint paint = xtb.S1;
            if (paint != null) {
                paint.setColor(xtb.w0(null, xtb.ra, false));
                canvas.drawCircle(qo4Var.A / 2.0f, qo4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - ol.M(0.5f), xtb.S1);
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
        qo4 qo4Var = this.a;
        int M = qo4Var.d ? ol.M(3.0f) : 0;
        qo4Var.k.layout(M, M, qo4Var.A - M, qo4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        qo4 qo4Var = this.a;
        int M = (qo4Var.d ? ol.M(3.0f) : 0) << 1;
        qo4Var.k.measure(View.MeasureSpec.makeMeasureSpec(qo4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qo4Var.B - M, TLObject.FLAG_30));
    }
}
