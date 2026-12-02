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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q5c extends FrameLayout {
    public final ne0 a;
    public final Paint b;
    public final RectF c;
    public final lm d;
    public p5c e;
    public String f;
    public vl h;
    public int n;
    public boolean r;
    public final /* synthetic */ s5c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5c(s5c s5cVar, Context context) {
        super(context);
        this.s = s5cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new lm(this, 0L, 260L, q53.h);
        setWillNotDraw(false);
        g4f.a(this);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, vxe.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        p5c p5cVar = this.e;
        if (p5cVar != null) {
            long j = p5cVar.a;
            s5c s5cVar = this.s;
            if (j == 0 ? p5cVar.b.equals(s5cVar.W) : j == s5cVar.V) {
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
        s5c s5cVar = this.s;
        TextPaint textPaint = s5cVar.l0;
        atb atbVar = s5cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = etb.v0(etb.tk, atbVar);
        RectF rectF = this.c;
        rectF.set(gl.M(3.0f), (getHeight() - gl.M(28.0f)) / 2.0f, getWidth() - gl.M(3.0f), (gl.M(28.0f) + getHeight()) / 2.0f);
        int f = yn2.f(e, etb.v0(etb.O5, atbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
        int f2 = yn2.f(e, etb.v0(etb.G6, atbVar), etb.v0(etb.wk, atbVar));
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
