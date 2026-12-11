// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v3a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ d4a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3a(d4a d4aVar, Context context) {
        super(context);
        this.d = d4aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int r1 = jwb.r1(0.15f, jwb.w0(jwb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(r1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = tc9.S;
        tc9.h(rectF, am.P, path);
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
            d4a d4aVar = this.d;
            if (i5 >= d4aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, d4aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, d4aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
