// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f6a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ m6a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6a(m6a m6aVar, Context context) {
        super(context);
        this.d = m6aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = yle.q1(0.15f, yle.u0(yle.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = bf9.T;
        bf9.h(rectF, nm.P, path);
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
            m6a m6aVar = this.d;
            if (i5 >= m6aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, m6aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, m6aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
