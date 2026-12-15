// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qp4 extends ViewGroup {
    public final /* synthetic */ rp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp4(rp4 rp4Var, Activity activity) {
        super(activity);
        this.a = rp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rp4 rp4Var = this.a;
        boolean z = rp4Var.d;
        if (z && vxb.e3 != null) {
            int M = z ? bm.M(3.0f) : 0;
            vxb.e3.setAlpha(ov7.d4);
            vxb.e3.setBounds(M - bm.M(2.0f), M - bm.M(1.0f), bm.M(2.0f) + (rp4Var.A - M), bm.M(2.0f) + (rp4Var.B - M));
            vxb.e3.draw(canvas);
            Paint paint = vxb.Q1;
            if (paint != null) {
                paint.setColor(vxb.v0(null, vxb.la, false));
                canvas.drawCircle(rp4Var.A / 2.0f, rp4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - bm.M(0.5f), vxb.Q1);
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
        rp4 rp4Var = this.a;
        int M = rp4Var.d ? bm.M(3.0f) : 0;
        rp4Var.k.layout(M, M, rp4Var.A - M, rp4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        rp4 rp4Var = this.a;
        int M = (rp4Var.d ? bm.M(3.0f) : 0) << 1;
        rp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(rp4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rp4Var.B - M, TLObject.FLAG_30));
    }
}
