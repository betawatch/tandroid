// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rxb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ jaa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9a(jaa jaaVar, Context context, boolean z, boolean z2, rxb rxbVar, Integer num) {
        super(context);
        this.h = jaaVar;
        this.c = z;
        this.d = z2;
        this.e = rxbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        jaa jaaVar = this.h;
        if (!jaaVar.R0) {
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
            vxb.m(paint);
        }
        paint.setColor(vxb.u0(vxb.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (jaaVar.m()) {
            rectF = bm.P;
            rectF.set((width - (jaaVar.b1 * width)) + getPaddingLeft(), go4.z(1.0f, jaaVar.c1, height, getPaddingTop()), ((width2 - width) * jaaVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (jaaVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * jaaVar.b1) + getPaddingLeft() + width, (height * jaaVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
