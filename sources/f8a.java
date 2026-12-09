// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f8a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ iwb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ m9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8a(m9a m9aVar, Context context, boolean z, boolean z2, iwb iwbVar, Integer num) {
        super(context);
        this.h = m9aVar;
        this.c = z;
        this.d = z2;
        this.e = iwbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        m9a m9aVar = this.h;
        if (!m9aVar.R0) {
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
            nwb.m(paint);
        }
        paint.setColor(nwb.w0(nwb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (m9aVar.m()) {
            rectF = bm.P;
            rectF.set((width - (m9aVar.b1 * width)) + getPaddingLeft(), bh4.A(1.0f, m9aVar.c1, height, getPaddingTop()), ((width2 - width) * m9aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (m9aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * m9aVar.b1) + getPaddingLeft() + width, (height * m9aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
