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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j4c extends FrameLayout {
    public final de0 a;
    public final Paint b;
    public final RectF c;
    public final mm d;
    public i4c e;
    public String f;
    public wl h;
    public int n;
    public boolean r;
    public final /* synthetic */ l4c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4c(l4c l4cVar, Context context) {
        super(context);
        this.s = l4cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new mm(this, 0L, 260L, v43.h);
        setWillNotDraw(false);
        c3f.a(this);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        i4c i4cVar = this.e;
        if (i4cVar != null) {
            long j = i4cVar.a;
            l4c l4cVar = this.s;
            if (j == 0 ? i4cVar.b.equals(l4cVar.W) : j == l4cVar.V) {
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
        l4c l4cVar = this.s;
        TextPaint textPaint = l4cVar.l0;
        trb trbVar = l4cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = xrb.v0(xrb.tk, trbVar);
        RectF rectF = this.c;
        rectF.set(hl.M(3.0f), (getHeight() - hl.M(28.0f)) / 2.0f, getWidth() - hl.M(3.0f), (hl.M(28.0f) + getHeight()) / 2.0f);
        int f = fn2.f(e, xrb.v0(xrb.O5, trbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), paint);
        int f2 = fn2.f(e, xrb.v0(xrb.G6, trbVar), xrb.v0(xrb.wk, trbVar));
        wl wlVar = this.h;
        if (wlVar != null && this.n != f2) {
            this.n = f2;
            wlVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, hl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = hl.M(44.0f);
        } else {
            M = hl.M(15.0f) + hl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
