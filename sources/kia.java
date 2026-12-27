// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kia extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ krd e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ pja h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kia(pja pjaVar, Context context, boolean z, boolean z2, krd krdVar, Integer num) {
        super(context);
        this.h = pjaVar;
        this.c = z;
        this.d = z2;
        this.e = krdVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        pja pjaVar = this.h;
        if (!pjaVar.U0) {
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
            ord.m(paint);
        }
        paint.setColor(ord.u0(ord.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + an.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (pjaVar.l()) {
            rectF = an.P;
            rectF.set((width - (pjaVar.e1 * width)) + getPaddingLeft(), kl4.z(1.0f, pjaVar.f1, height, getPaddingTop()), ((width2 - width) * pjaVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = an.P;
            rectF.set((width - (pjaVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * pjaVar.e1) + getPaddingLeft() + width, (height * pjaVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, an.M(12.0f), an.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
