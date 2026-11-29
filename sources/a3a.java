// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a3a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wqb e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ g4a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(g4a g4aVar, Context context, boolean z, boolean z2, wqb wqbVar, Integer num) {
        super(context);
        this.h = g4aVar;
        this.c = z;
        this.d = z2;
        this.e = wqbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        g4a g4aVar = this.h;
        if (!g4aVar.R0) {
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
            brb.m(paint);
        }
        paint.setColor(brb.v0(brb.G8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + hm.L(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (g4aVar.m()) {
            rectF = hm.P;
            rectF.set((width - (g4aVar.b1 * width)) + getPaddingLeft(), te4.A(1.0f, g4aVar.c1, height, getPaddingTop()), ((width2 - width) * g4aVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = hm.P;
            rectF.set((width - (g4aVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * g4aVar.b1) + getPaddingLeft() + width, (height * g4aVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
