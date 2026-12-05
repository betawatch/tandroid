// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a7a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hvb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ g8a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7a(g8a g8aVar, Context context, boolean z, boolean z2, hvb hvbVar, Integer num) {
        super(context);
        this.h = g8aVar;
        this.c = z;
        this.d = z2;
        this.e = hvbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        g8a g8aVar = this.h;
        if (!g8aVar.R0) {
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
            lvb.m(paint);
        }
        paint.setColor(lvb.v0(lvb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + pl.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (g8aVar.m()) {
            rectF = pl.P;
            rectF.set((width - (g8aVar.b1 * width)) + getPaddingLeft(), tg4.A(1.0f, g8aVar.c1, height, getPaddingTop()), ((width2 - width) * g8aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = pl.P;
            rectF.set((width - (g8aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * g8aVar.b1) + getPaddingLeft() + width, (height * g8aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
