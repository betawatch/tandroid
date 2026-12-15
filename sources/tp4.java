// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tp4 extends ViewGroup {
    public final /* synthetic */ up4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp4(up4 up4Var, Activity activity) {
        super(activity);
        this.a = up4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        up4 up4Var = this.a;
        boolean z = up4Var.d;
        if (z && gyb.e3 != null) {
            int M = z ? bm.M(3.0f) : 0;
            gyb.e3.setAlpha(uv7.d4);
            gyb.e3.setBounds(M - bm.M(2.0f), M - bm.M(1.0f), bm.M(2.0f) + (up4Var.A - M), bm.M(2.0f) + (up4Var.B - M));
            gyb.e3.draw(canvas);
            Paint paint = gyb.Q1;
            if (paint != null) {
                paint.setColor(gyb.v0(null, gyb.la, false));
                canvas.drawCircle(up4Var.A / 2.0f, up4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - bm.M(0.5f), gyb.Q1);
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
        up4 up4Var = this.a;
        int M = up4Var.d ? bm.M(3.0f) : 0;
        up4Var.k.layout(M, M, up4Var.A - M, up4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        up4 up4Var = this.a;
        int M = (up4Var.d ? bm.M(3.0f) : 0) << 1;
        up4Var.k.measure(View.MeasureSpec.makeMeasureSpec(up4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(up4Var.B - M, TLObject.FLAG_30));
    }
}
