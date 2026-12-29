// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oq4 extends ViewGroup {
    public final /* synthetic */ pq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq4(pq4 pq4Var, Activity activity) {
        super(activity);
        this.a = pq4Var;
    }

    public final int a() {
        if (this.a.d) {
            return nm.M(3.0f);
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pq4 pq4Var = this.a;
        if (pq4Var.e && yle.e3 != null) {
            sy9 b0 = pq4Var.b.b0();
            if (b0 != null) {
                int a = a();
                yle.e3.setAlpha(ex7.d4);
                float f = a;
                yle.e3.a(canvas, b0.d(f, f, pq4Var.B - (a << 1), nm.M(2.0f)));
            }
        } else if (pq4Var.d && yle.e3 != null) {
            int a2 = a();
            yle.e3.setAlpha(ex7.d4);
            yle.e3.setBounds(a2 - nm.M(2.0f), a2 - nm.M(1.0f), nm.M(2.0f) + (pq4Var.B - a2), nm.M(2.0f) + (pq4Var.C - a2));
            yle.e3.draw(canvas);
            Paint paint = yle.Q1;
            if (paint != null) {
                paint.setColor(yle.v0(null, yle.la, false));
                canvas.drawCircle(pq4Var.B / 2.0f, pq4Var.C / 2.0f, ((r2 - (a2 << 1)) / 2.0f) - nm.M(0.5f), yle.Q1);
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
        pq4 pq4Var = this.a;
        pq4Var.l.layout(a, a, pq4Var.B - a, pq4Var.C - a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        pq4 pq4Var = this.a;
        int i3 = a << 1;
        pq4Var.l.measure(View.MeasureSpec.makeMeasureSpec(pq4Var.B - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pq4Var.C - i3, TLObject.FLAG_30));
    }
}
