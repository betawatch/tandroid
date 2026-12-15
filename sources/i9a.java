// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ cyb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ paa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9a(paa paaVar, Context context, boolean z, boolean z2, cyb cybVar, Integer num) {
        super(context);
        this.h = paaVar;
        this.c = z;
        this.d = z2;
        this.e = cybVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        paa paaVar = this.h;
        if (!paaVar.R0) {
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
            gyb.m(paint);
        }
        paint.setColor(gyb.u0(gyb.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (paaVar.m()) {
            rectF = bm.P;
            rectF.set((width - (paaVar.b1 * width)) + getPaddingLeft(), jo4.z(1.0f, paaVar.c1, height, getPaddingTop()), ((width2 - width) * paaVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (paaVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * paaVar.b1) + getPaddingLeft() + width, (height * paaVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
