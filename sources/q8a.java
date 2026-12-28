// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q8a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wie e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ v9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8a(v9a v9aVar, Context context, boolean z, boolean z2, wie wieVar, Integer num) {
        super(context);
        this.h = v9aVar;
        this.c = z;
        this.d = z2;
        this.e = wieVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        v9a v9aVar = this.h;
        if (!v9aVar.U0) {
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
            aje.m(paint);
        }
        paint.setColor(aje.u0(aje.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + nm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (v9aVar.l()) {
            rectF = nm.P;
            rectF.set((width - (v9aVar.e1 * width)) + getPaddingLeft(), rh4.z(1.0f, v9aVar.f1, height, getPaddingTop()), ((width2 - width) * v9aVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = nm.P;
            rectF.set((width - (v9aVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * v9aVar.e1) + getPaddingLeft() + width, (height * v9aVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
