// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a1a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ j1a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1a(j1a j1aVar, Context context) {
        super(context);
        this.d = j1aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = ctb.p1(0.15f, ctb.v0(ctb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = n99.S;
        n99.h(rectF, gl.P, path);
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
            j1a j1aVar = this.d;
            if (i5 >= j1aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, j1aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, j1aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
