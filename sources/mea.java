// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mea extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ uea d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mea(uea ueaVar, Context context) {
        super(context);
        this.d = ueaVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = l8c.q1(0.15f, l8c.u0(l8c.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = qm9.T;
        qm9.h(rectF, cn.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            uea ueaVar = this.d;
            if (i5 >= ueaVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, ueaVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, ueaVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
