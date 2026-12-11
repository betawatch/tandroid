// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dp4 extends ViewGroup {
    public final /* synthetic */ ep4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp4(ep4 ep4Var, Activity activity) {
        super(activity);
        this.a = ep4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ep4 ep4Var = this.a;
        boolean z = ep4Var.d;
        if (z && jwb.k3 != null) {
            int M = z ? am.M(3.0f) : 0;
            jwb.k3.setAlpha(ru7.d4);
            jwb.k3.setBounds(M - am.M(2.0f), M - am.M(1.0f), am.M(2.0f) + (ep4Var.A - M), am.M(2.0f) + (ep4Var.B - M));
            jwb.k3.draw(canvas);
            Paint paint = jwb.S1;
            if (paint != null) {
                paint.setColor(jwb.x0(null, jwb.ra, false));
                canvas.drawCircle(ep4Var.A / 2.0f, ep4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - am.M(0.5f), jwb.S1);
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
        ep4 ep4Var = this.a;
        int M = ep4Var.d ? am.M(3.0f) : 0;
        ep4Var.k.layout(M, M, ep4Var.A - M, ep4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ep4 ep4Var = this.a;
        int M = (ep4Var.d ? am.M(3.0f) : 0) << 1;
        ep4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ep4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ep4Var.B - M, TLObject.FLAG_30));
    }
}
