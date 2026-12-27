// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kha extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bqd e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ pia h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kha(pia piaVar, Context context, boolean z, boolean z2, bqd bqdVar, Integer num) {
        super(context);
        this.h = piaVar;
        this.c = z;
        this.d = z2;
        this.e = bqdVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        pia piaVar = this.h;
        if (!piaVar.U0) {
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
            fqd.m(paint);
        }
        paint.setColor(fqd.u0(fqd.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + an.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (piaVar.l()) {
            rectF = an.P;
            rectF.set((width - (piaVar.e1 * width)) + getPaddingLeft(), jl4.z(1.0f, piaVar.f1, height, getPaddingTop()), ((width2 - width) * piaVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = an.P;
            rectF.set((width - (piaVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * piaVar.e1) + getPaddingLeft() + width, (height * piaVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
