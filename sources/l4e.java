// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class l4e extends FrameLayout {
    public final vg0 a;
    public final Paint b;
    public final RectF c;
    public final go d;
    public k4e e;
    public String f;
    public pn h;
    public int n;
    public boolean r;
    public final /* synthetic */ n4e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4e(n4e n4eVar, Context context) {
        super(context);
        this.s = n4eVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new go(this, 0L, 260L, d93.h);
        setWillNotDraw(false);
        m6h.a(this);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        k4e k4eVar = this.e;
        if (k4eVar != null) {
            long j = k4eVar.a;
            n4e n4eVar = this.s;
            if (j == 0 ? k4eVar.b.equals(n4eVar.c0) : j == n4eVar.b0) {
                z2 = true;
                this.r = z2;
                if (!z) {
                    this.d.f(true, z2 ? 1.0f : 0.0f);
                }
                invalidate();
            }
        }
        z2 = false;
        this.r = z2;
        if (!z) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        n4e n4eVar = this.s;
        TextPaint textPaint = n4eVar.o0;
        krd krdVar = n4eVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = ord.u0(ord.lk, krdVar);
        RectF rectF = this.c;
        rectF.set(an.M(3.0f), (getHeight() - an.M(28.0f)) / 2.0f, getWidth() - an.M(3.0f), (an.M(28.0f) + getHeight()) / 2.0f);
        int f2 = gr2.f(f, ord.u0(ord.I5, krdVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
        int f3 = gr2.f(f, ord.u0(ord.A6, krdVar), ord.u0(ord.ok, krdVar));
        pn pnVar = this.h;
        if (pnVar != null && this.n != f3) {
            this.n = f3;
            pnVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, an.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = an.M(44.0f);
        } else {
            M = an.M(15.0f) + an.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
