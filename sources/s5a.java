// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ stb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ y6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5a(y6a y6aVar, Context context, boolean z, boolean z2, stb stbVar, Integer num) {
        super(context);
        this.h = y6aVar;
        this.c = z;
        this.d = z2;
        this.e = stbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        y6a y6aVar = this.h;
        if (!y6aVar.R0) {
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
            xtb.m(paint);
        }
        paint.setColor(xtb.v0(xtb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + ol.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (y6aVar.m()) {
            rectF = ol.P;
            rectF.set((width - (y6aVar.b1 * width)) + getPaddingLeft(), jg4.A(1.0f, y6aVar.c1, height, getPaddingTop()), ((width2 - width) * y6aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = ol.P;
            rectF.set((width - (y6aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * y6aVar.b1) + getPaddingLeft() + width, (height * y6aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
