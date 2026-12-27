// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ku4 extends ViewGroup {
    public final /* synthetic */ lu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku4(lu4 lu4Var, Activity activity) {
        super(activity);
        this.a = lu4Var;
    }

    public final int a() {
        if (this.a.d) {
            return an.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lu4 lu4Var = this.a;
        if (lu4Var.e && fqd.e3 != null) {
            h5a r0 = lu4Var.b.r0();
            if (r0 != null) {
                int a = a();
                fqd.e3.setAlpha(q28.d4);
                float f = a;
                fqd.e3.a(canvas, r0.d(f, f, lu4Var.B - (a << 1), an.M(2.0f)));
            }
        } else if (lu4Var.d && fqd.e3 != null) {
            int a2 = a();
            fqd.e3.setAlpha(q28.d4);
            fqd.e3.setBounds(a2 - an.M(2.0f), a2 - an.M(1.0f), an.M(2.0f) + (lu4Var.B - a2), an.M(2.0f) + (lu4Var.C - a2));
            fqd.e3.draw(canvas);
            Paint paint = fqd.Q1;
            if (paint != null) {
                paint.setColor(fqd.v0(null, fqd.la, false));
                canvas.drawCircle(lu4Var.B / 2.0f, lu4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - an.M(0.5f), fqd.Q1);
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
        lu4 lu4Var = this.a;
        lu4Var.l.layout(a, a, lu4Var.B - a, lu4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        lu4 lu4Var = this.a;
        int i3 = a << 1;
        lu4Var.l.measure(View.MeasureSpec.makeMeasureSpec(lu4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(lu4Var.C - i3, TLObject.FLAG_30));
    }
}
