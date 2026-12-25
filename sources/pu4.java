// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pu4 extends ViewGroup {
    public final /* synthetic */ qu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu4(qu4 qu4Var, Activity activity) {
        super(activity);
        this.a = qu4Var;
    }

    public final int a() {
        if (this.a.d) {
            return cn.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qu4 qu4Var = this.a;
        if (qu4Var.e && d7c.e3 != null) {
            o5a s0 = qu4Var.b.s0();
            if (s0 != null) {
                int a = a();
                d7c.e3.setAlpha(v28.d4);
                float f = a;
                d7c.e3.a(canvas, s0.d(f, f, qu4Var.B - (a << 1), cn.M(2.0f)));
            }
        } else if (qu4Var.d && d7c.e3 != null) {
            int a2 = a();
            d7c.e3.setAlpha(v28.d4);
            d7c.e3.setBounds(a2 - cn.M(2.0f), a2 - cn.M(1.0f), cn.M(2.0f) + (qu4Var.B - a2), cn.M(2.0f) + (qu4Var.C - a2));
            d7c.e3.draw(canvas);
            Paint paint = d7c.Q1;
            if (paint != null) {
                paint.setColor(d7c.v0(null, d7c.la, false));
                canvas.drawCircle(qu4Var.B / 2.0f, qu4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - cn.M(0.5f), d7c.Q1);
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
        qu4 qu4Var = this.a;
        qu4Var.l.layout(a, a, qu4Var.B - a, qu4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        qu4 qu4Var = this.a;
        int i3 = a << 1;
        qu4Var.l.measure(View.MeasureSpec.makeMeasureSpec(qu4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qu4Var.C - i3, TLObject.FLAG_30));
    }
}
