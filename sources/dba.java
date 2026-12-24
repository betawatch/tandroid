// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dba extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ k0c e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ jca h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dba(jca jcaVar, Context context, boolean z, boolean z2, k0c k0cVar, Integer num) {
        super(context);
        this.h = jcaVar;
        this.c = z;
        this.d = z2;
        this.e = k0cVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        jca jcaVar = this.h;
        if (!jcaVar.R0) {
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
            p0c.m(paint);
        }
        paint.setColor(p0c.u0(p0c.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + bm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (jcaVar.l()) {
            rectF = bm.P;
            rectF.set((width - (jcaVar.b1 * width)) + getPaddingLeft(), ho4.z(1.0f, jcaVar.c1, height, getPaddingTop()), ((width2 - width) * jcaVar.b1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = bm.P;
            rectF.set((width - (jcaVar.b1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * jcaVar.b1) + getPaddingLeft() + width, (height * jcaVar.c1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
