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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d8c extends FrameLayout {
    public final gf0 a;
    public final Paint b;
    public final RectF c;
    public final zm d;
    public c8c e;
    public String f;
    public jm h;
    public int n;
    public boolean r;
    public final /* synthetic */ f8c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8c(f8c f8cVar, Context context) {
        super(context);
        this.s = f8cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new zm(this, 0L, 260L, n63.h);
        setWillNotDraw(false);
        b7f.a(this);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        c8c c8cVar = this.e;
        if (c8cVar != null) {
            long j = c8cVar.a;
            f8c f8cVar = this.s;
            if (j == 0 ? c8cVar.b.equals(f8cVar.W) : j == f8cVar.V) {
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
        f8c f8cVar = this.s;
        TextPaint textPaint = f8cVar.l0;
        nvb nvbVar = f8cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int w0 = svb.w0(svb.rk, nvbVar);
        RectF rectF = this.c;
        rectF.set(ul.M(3.0f), (getHeight() - ul.M(28.0f)) / 2.0f, getWidth() - ul.M(3.0f), (ul.M(28.0f) + getHeight()) / 2.0f);
        int f = qo2.f(e, svb.w0(svb.O5, nvbVar), w0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), paint);
        int f2 = qo2.f(e, svb.w0(svb.G6, nvbVar), svb.w0(svb.uk, nvbVar));
        jm jmVar = this.h;
        if (jmVar != null && this.n != f2) {
            this.n = f2;
            jmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, ul.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = ul.M(44.0f);
        } else {
            M = ul.M(15.0f) + ul.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
