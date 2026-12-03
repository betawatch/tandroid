// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rtb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ x6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5a(x6a x6aVar, Context context, boolean z, boolean z2, rtb rtbVar, Integer num) {
        super(context);
        this.h = x6aVar;
        this.c = z;
        this.d = z2;
        this.e = rtbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        x6a x6aVar = this.h;
        if (!x6aVar.R0) {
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
            wtb.m(paint);
        }
        paint.setColor(wtb.v0(wtb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + ol.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (x6aVar.m()) {
            rectF = ol.P;
            rectF.set((width - (x6aVar.b1 * width)) + getPaddingLeft(), ig4.A(1.0f, x6aVar.c1, height, getPaddingTop()), ((width2 - width) * x6aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = ol.P;
            rectF.set((width - (x6aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * x6aVar.b1) + getPaddingLeft() + width, (height * x6aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
