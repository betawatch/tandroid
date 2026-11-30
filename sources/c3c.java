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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c3c extends FrameLayout {
    public final de0 a;
    public final Paint b;
    public final RectF c;
    public final lm d;
    public b3c e;
    public String f;
    public vl h;
    public int n;
    public boolean r;
    public final /* synthetic */ e3c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3c(e3c e3cVar, Context context) {
        super(context);
        this.s = e3cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new lm(this, 0L, 260L, t43.h);
        setWillNotDraw(false);
        g1f.a(this);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, que.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        b3c b3cVar = this.e;
        if (b3cVar != null) {
            long j = b3cVar.a;
            e3c e3cVar = this.s;
            if (j == 0 ? b3cVar.b.equals(e3cVar.W) : j == e3cVar.V) {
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
        e3c e3cVar = this.s;
        TextPaint textPaint = e3cVar.l0;
        kqb kqbVar = e3cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = pqb.v0(pqb.tk, kqbVar);
        RectF rectF = this.c;
        rectF.set(gl.M(3.0f), (getHeight() - gl.M(28.0f)) / 2.0f, getWidth() - gl.M(3.0f), (gl.M(28.0f) + getHeight()) / 2.0f);
        int f = en2.f(e, pqb.v0(pqb.O5, kqbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
        int f2 = en2.f(e, pqb.v0(pqb.G6, kqbVar), pqb.v0(pqb.wk, kqbVar));
        vl vlVar = this.h;
        if (vlVar != null && this.n != f2) {
            this.n = f2;
            vlVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, gl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = gl.M(44.0f);
        } else {
            M = gl.M(15.0f) + gl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
