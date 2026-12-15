// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yxb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ maa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(maa maaVar, Context context, boolean z, boolean z2, yxb yxbVar, Integer num) {
        super(context);
        this.h = maaVar;
        this.c = z;
        this.d = z2;
        this.e = yxbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        maa maaVar = this.h;
        if (!maaVar.R0) {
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
            cyb.m(paint);
        }
        paint.setColor(cyb.u0(cyb.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (maaVar.m()) {
            rectF = bm.P;
            rectF.set((width - (maaVar.b1 * width)) + getPaddingLeft(), io4.z(1.0f, maaVar.c1, height, getPaddingTop()), ((width2 - width) * maaVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (maaVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * maaVar.b1) + getPaddingLeft() + width, (height * maaVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
