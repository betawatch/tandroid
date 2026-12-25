// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rha extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ z6c e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ xia h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rha(xia xiaVar, Context context, boolean z, boolean z2, z6c z6cVar, Integer num) {
        super(context);
        this.h = xiaVar;
        this.c = z;
        this.d = z2;
        this.e = z6cVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        xia xiaVar = this.h;
        if (!xiaVar.U0) {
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
            d7c.m(paint);
        }
        paint.setColor(d7c.u0(d7c.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + cn.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (xiaVar.l()) {
            rectF = cn.P;
            rectF.set((width - (xiaVar.e1 * width)) + getPaddingLeft(), pl4.z(1.0f, xiaVar.f1, height, getPaddingTop()), ((width2 - width) * xiaVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = cn.P;
            rectF.set((width - (xiaVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * xiaVar.e1) + getPaddingLeft() + width, (height * xiaVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
