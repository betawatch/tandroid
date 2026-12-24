// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ru4 extends ViewGroup {
    public final /* synthetic */ su4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru4(su4 su4Var, Activity activity) {
        super(activity);
        this.a = su4Var;
    }

    public final int a() {
        if (this.a.d) {
            return cn.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        su4 su4Var = this.a;
        if (su4Var.e && l8c.e3 != null) {
            p6a s0 = su4Var.b.s0();
            if (s0 != null) {
                int a = a();
                l8c.e3.setAlpha(j38.d4);
                float f = a;
                l8c.e3.a(canvas, s0.d(f, f, su4Var.B - (a << 1), cn.M(2.0f)));
            }
        } else if (su4Var.d && l8c.e3 != null) {
            int a2 = a();
            l8c.e3.setAlpha(j38.d4);
            l8c.e3.setBounds(a2 - cn.M(2.0f), a2 - cn.M(1.0f), cn.M(2.0f) + (su4Var.B - a2), cn.M(2.0f) + (su4Var.C - a2));
            l8c.e3.draw(canvas);
            Paint paint = l8c.Q1;
            if (paint != null) {
                paint.setColor(l8c.v0(null, l8c.la, false));
                canvas.drawCircle(su4Var.B / 2.0f, su4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - cn.M(0.5f), l8c.Q1);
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
        canvas.scale(r0.B / r0.l.getWidth(), r0.C / r0.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        su4 su4Var = this.a;
        su4Var.l.layout(a, a, su4Var.B - a, su4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        su4 su4Var = this.a;
        int i3 = a << 1;
        su4Var.l.measure(View.MeasureSpec.makeMeasureSpec(su4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(su4Var.C - i3, TLObject.FLAG_30));
    }
}
