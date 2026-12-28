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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lve extends FrameLayout {
    public final cg0 a;
    public final Paint b;
    public final RectF c;
    public final sn d;
    public kve e;
    public String f;
    public cn h;
    public int n;
    public boolean r;
    public final /* synthetic */ nve s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lve(nve nveVar, Context context) {
        super(context);
        this.s = nveVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new sn(this, 0L, 260L, h63.h);
        setWillNotDraw(false);
        cxh.a(this);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, nqh.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        kve kveVar = this.e;
        if (kveVar != null) {
            long j = kveVar.a;
            nve nveVar = this.s;
            if (j == 0 ? kveVar.b.equals(nveVar.c0) : j == nveVar.b0) {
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
        nve nveVar = this.s;
        TextPaint textPaint = nveVar.o0;
        wie wieVar = nveVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = aje.u0(aje.lk, wieVar);
        RectF rectF = this.c;
        rectF.set(nm.M(3.0f), (getHeight() - nm.M(28.0f)) / 2.0f, getWidth() - nm.M(3.0f), (nm.M(28.0f) + getHeight()) / 2.0f);
        int f2 = ro2.f(f, aje.u0(aje.I5, wieVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
        int f3 = ro2.f(f, aje.u0(aje.A6, wieVar), aje.u0(aje.ok, wieVar));
        cn cnVar = this.h;
        if (cnVar != null && this.n != f3) {
            this.n = f3;
            cnVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, nm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = nm.M(44.0f);
        } else {
            M = nm.M(15.0f) + nm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
