// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fp4 extends ViewGroup {
    public final /* synthetic */ gp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp4(gp4 gp4Var, Activity activity) {
        super(activity);
        this.a = gp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gp4 gp4Var = this.a;
        boolean z = gp4Var.d;
        if (z && nwb.k3 != null) {
            int M = z ? bm.M(3.0f) : 0;
            nwb.k3.setAlpha(dv7.d4);
            nwb.k3.setBounds(M - bm.M(2.0f), M - bm.M(1.0f), bm.M(2.0f) + (gp4Var.A - M), bm.M(2.0f) + (gp4Var.B - M));
            nwb.k3.draw(canvas);
            Paint paint = nwb.S1;
            if (paint != null) {
                paint.setColor(nwb.x0(null, nwb.ra, false));
                canvas.drawCircle(gp4Var.A / 2.0f, gp4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - bm.M(0.5f), nwb.S1);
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
        gp4 gp4Var = this.a;
        int M = gp4Var.d ? bm.M(3.0f) : 0;
        gp4Var.k.layout(M, M, gp4Var.A - M, gp4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        gp4 gp4Var = this.a;
        int M = (gp4Var.d ? bm.M(3.0f) : 0) << 1;
        gp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(gp4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gp4Var.B - M, TLObject.FLAG_30));
    }
}
