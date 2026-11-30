// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s2a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kqb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ y3a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2a(y3a y3aVar, Context context, boolean z, boolean z2, kqb kqbVar, Integer num) {
        super(context);
        this.h = y3aVar;
        this.c = z;
        this.d = z2;
        this.e = kqbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        y3a y3aVar = this.h;
        if (!y3aVar.R0) {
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
            pqb.m(paint);
        }
        paint.setColor(pqb.v0(pqb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + gl.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (y3aVar.m()) {
            rectF = gl.P;
            rectF.set((width - (y3aVar.b1 * width)) + getPaddingLeft(), me4.A(1.0f, y3aVar.c1, height, getPaddingTop()), ((width2 - width) * y3aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = gl.P;
            rectF.set((width - (y3aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * y3aVar.b1) + getPaddingLeft() + width, (height * y3aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
