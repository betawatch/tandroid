// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cha extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ f6c e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ iia h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cha(iia iiaVar, Context context, boolean z, boolean z2, f6c f6cVar, Integer num) {
        super(context);
        this.h = iiaVar;
        this.c = z;
        this.d = z2;
        this.e = f6cVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        iia iiaVar = this.h;
        if (!iiaVar.U0) {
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
            j6c.m(paint);
        }
        paint.setColor(j6c.u0(j6c.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + cm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (iiaVar.l()) {
            rectF = cm.P;
            rectF.set((width - (iiaVar.e1 * width)) + getPaddingLeft(), nk4.z(1.0f, iiaVar.f1, height, getPaddingTop()), ((width2 - width) * iiaVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = cm.P;
            rectF.set((width - (iiaVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * iiaVar.e1) + getPaddingLeft() + width, (height * iiaVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
