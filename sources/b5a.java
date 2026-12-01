// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ysb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ h6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5a(h6a h6aVar, Context context, boolean z, boolean z2, ysb ysbVar, Integer num) {
        super(context);
        this.h = h6aVar;
        this.c = z;
        this.d = z2;
        this.e = ysbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        h6a h6aVar = this.h;
        if (!h6aVar.R0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (!this.c) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        boolean z = this.d;
        Paint paint = this.b;
        if (z) {
            ctb.m(paint);
        }
        paint.setColor(ctb.v0(ctb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + gl.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (h6aVar.m()) {
            rectF = gl.P;
            rectF.set((width - (h6aVar.b1 * width)) + getPaddingLeft(), of4.A(1.0f, h6aVar.c1, height, getPaddingTop()), ((width2 - width) * h6aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = gl.P;
            rectF.set((width - (h6aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * h6aVar.b1) + getPaddingLeft() + width, (height * h6aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
