// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qo4 extends ViewGroup {
    public final /* synthetic */ ro4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo4(ro4 ro4Var, Activity activity) {
        super(activity);
        this.a = ro4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ro4 ro4Var = this.a;
        boolean z = ro4Var.d;
        if (z && wtb.k3 != null) {
            int M = z ? pl.M(3.0f) : 0;
            wtb.k3.setAlpha(es7.d4);
            wtb.k3.setBounds(M - pl.M(2.0f), M - pl.M(1.0f), pl.M(2.0f) + (ro4Var.A - M), pl.M(2.0f) + (ro4Var.B - M));
            wtb.k3.draw(canvas);
            Paint paint = wtb.S1;
            if (paint != null) {
                paint.setColor(wtb.w0(null, wtb.ra, false));
                canvas.drawCircle(ro4Var.A / 2.0f, ro4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - pl.M(0.5f), wtb.S1);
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
        ro4 ro4Var = this.a;
        int M = ro4Var.d ? pl.M(3.0f) : 0;
        ro4Var.k.layout(M, M, ro4Var.A - M, ro4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ro4 ro4Var = this.a;
        int M = (ro4Var.d ? pl.M(3.0f) : 0) << 1;
        ro4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ro4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ro4Var.B - M, TLObject.FLAG_30));
    }
}
