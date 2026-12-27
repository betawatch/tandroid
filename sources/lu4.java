// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lu4 extends ViewGroup {
    public final /* synthetic */ mu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu4(mu4 mu4Var, Activity activity) {
        super(activity);
        this.a = mu4Var;
    }

    public final int a() {
        if (this.a.d) {
            return an.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mu4 mu4Var = this.a;
        if (mu4Var.e && ord.e3 != null) {
            g6a s0 = mu4Var.b.s0();
            if (s0 != null) {
                int a = a();
                ord.e3.setAlpha(e38.d4);
                float f = a;
                ord.e3.a(canvas, s0.d(f, f, mu4Var.B - (a << 1), an.M(2.0f)));
            }
        } else if (mu4Var.d && ord.e3 != null) {
            int a2 = a();
            ord.e3.setAlpha(e38.d4);
            ord.e3.setBounds(a2 - an.M(2.0f), a2 - an.M(1.0f), an.M(2.0f) + (mu4Var.B - a2), an.M(2.0f) + (mu4Var.C - a2));
            ord.e3.draw(canvas);
            Paint paint = ord.Q1;
            if (paint != null) {
                paint.setColor(ord.v0(null, ord.la, false));
                canvas.drawCircle(mu4Var.B / 2.0f, mu4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - an.M(0.5f), ord.Q1);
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
        mu4 mu4Var = this.a;
        mu4Var.l.layout(a, a, mu4Var.B - a, mu4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        mu4 mu4Var = this.a;
        int i3 = a << 1;
        mu4Var.l.measure(View.MeasureSpec.makeMeasureSpec(mu4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mu4Var.C - i3, TLObject.FLAG_30));
    }
}
