// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fda extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ nda d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fda(nda ndaVar, Context context) {
        super(context);
        this.d = ndaVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = fqd.q1(0.15f, fqd.u0(fqd.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = ll9.T;
        ll9.h(rectF, an.P, path);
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
            nda ndaVar = this.d;
            if (i5 >= ndaVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, ndaVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, ndaVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
