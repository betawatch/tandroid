// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mda extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ uda d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mda(uda udaVar, Context context) {
        super(context);
        this.d = udaVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = d7c.q1(0.15f, d7c.u0(d7c.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = ql9.T;
        ql9.h(rectF, cn.P, path);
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
            uda udaVar = this.d;
            if (i5 >= udaVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, udaVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, udaVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
