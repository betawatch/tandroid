// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k4a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wue e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ q5a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4a(q5a q5aVar, Context context, boolean z, boolean z2, wue wueVar, Integer num) {
        super(context);
        this.h = q5aVar;
        this.c = z;
        this.d = z2;
        this.e = wueVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        q5a q5aVar = this.h;
        if (!q5aVar.U0) {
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
            ave.m(paint);
        }
        paint.setColor(ave.u0(ave.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + pm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (q5aVar.l()) {
            rectF = pm.P;
            rectF.set((width - (q5aVar.e1 * width)) + getPaddingLeft(), of4.A(1.0f, q5aVar.f1, height, getPaddingTop()), ((width2 - width) * q5aVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = pm.P;
            rectF.set((width - (q5aVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * q5aVar.e1) + getPaddingLeft() + width, (height * q5aVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
