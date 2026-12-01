// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c5a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ atb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ i6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5a(i6a i6aVar, Context context, boolean z, boolean z2, atb atbVar, Integer num) {
        super(context);
        this.h = i6aVar;
        this.c = z;
        this.d = z2;
        this.e = atbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        i6a i6aVar = this.h;
        if (!i6aVar.R0) {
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
            etb.m(paint);
        }
        paint.setColor(etb.v0(etb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + gl.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (i6aVar.m()) {
            rectF = gl.P;
            rectF.set((width - (i6aVar.b1 * width)) + getPaddingLeft(), nf4.A(1.0f, i6aVar.c1, height, getPaddingTop()), ((width2 - width) * i6aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = gl.P;
            rectF.set((width - (i6aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * i6aVar.b1) + getPaddingLeft() + width, (height * i6aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
