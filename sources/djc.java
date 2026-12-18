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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class djc extends FrameLayout {
    public final xf0 a;
    public final Paint b;
    public final RectF c;
    public final hn d;
    public cjc e;
    public String f;
    public rm h;
    public int n;
    public boolean r;
    public final /* synthetic */ fjc s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djc(fjc fjcVar, Context context) {
        super(context);
        this.s = fjcVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new hn(this, 0L, 260L, i83.h);
        setWillNotDraw(false);
        nkf.a(this);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        cjc cjcVar = this.e;
        if (cjcVar != null) {
            long j = cjcVar.a;
            fjc fjcVar = this.s;
            if (j == 0 ? cjcVar.b.equals(fjcVar.c0) : j == fjcVar.b0) {
                z2 = true;
                this.r = z2;
                if (!z) {
                    this.d.e(true, z2 ? 1.0f : 0.0f);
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
        fjc fjcVar = this.s;
        TextPaint textPaint = fjcVar.o0;
        f6c f6cVar = fjcVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int u0 = j6c.u0(j6c.lk, f6cVar);
        RectF rectF = this.c;
        rectF.set(cm.M(3.0f), (getHeight() - cm.M(28.0f)) / 2.0f, getWidth() - cm.M(3.0f), (cm.M(28.0f) + getHeight()) / 2.0f);
        int f = lq2.f(e, j6c.u0(j6c.I5, f6cVar), u0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
        int f2 = lq2.f(e, j6c.u0(j6c.A6, f6cVar), j6c.u0(j6c.ok, f6cVar));
        rm rmVar = this.h;
        if (rmVar != null && this.n != f2) {
            this.n = f2;
            rmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, cm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = cm.M(44.0f);
        } else {
            M = cm.M(15.0f) + cm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
