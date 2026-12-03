// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r1a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ a2a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1a(a2a a2aVar, Context context) {
        super(context);
        this.d = a2aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = xtb.p1(0.15f, xtb.v0(xtb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = ga9.S;
        ga9.h(rectF, ol.P, path);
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
            a2a a2aVar = this.d;
            if (i5 >= a2aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, a2aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, a2aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
