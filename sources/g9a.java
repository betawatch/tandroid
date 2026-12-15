// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g9a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ayb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ naa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9a(naa naaVar, Context context, boolean z, boolean z2, ayb aybVar, Integer num) {
        super(context);
        this.h = naaVar;
        this.c = z;
        this.d = z2;
        this.e = aybVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        naa naaVar = this.h;
        if (!naaVar.R0) {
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
            eyb.m(paint);
        }
        paint.setColor(eyb.u0(eyb.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (naaVar.m()) {
            rectF = bm.P;
            rectF.set((width - (naaVar.b1 * width)) + getPaddingLeft(), jo4.z(1.0f, naaVar.c1, height, getPaddingTop()), ((width2 - width) * naaVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (naaVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * naaVar.b1) + getPaddingLeft() + width, (height * naaVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
