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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q8c extends FrameLayout {
    public final lf0 a;
    public final Paint b;
    public final RectF c;
    public final fn d;
    public p8c e;
    public String f;
    public pm h;
    public int n;
    public boolean r;
    public final /* synthetic */ s8c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8c(s8c s8cVar, Context context) {
        super(context);
        this.s = s8cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new fn(this, 0L, 260L, r63.h);
        setWillNotDraw(false);
        n7f.a(this);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        p8c p8cVar = this.e;
        if (p8cVar != null) {
            long j = p8cVar.a;
            s8c s8cVar = this.s;
            if (j == 0 ? p8cVar.b.equals(s8cVar.W) : j == s8cVar.V) {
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
        s8c s8cVar = this.s;
        TextPaint textPaint = s8cVar.l0;
        ewb ewbVar = s8cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int w0 = jwb.w0(jwb.rk, ewbVar);
        RectF rectF = this.c;
        rectF.set(am.M(3.0f), (getHeight() - am.M(28.0f)) / 2.0f, getWidth() - am.M(3.0f), (am.M(28.0f) + getHeight()) / 2.0f);
        int f = vo2.f(e, jwb.w0(jwb.O5, ewbVar), w0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), paint);
        int f2 = vo2.f(e, jwb.w0(jwb.G6, ewbVar), jwb.w0(jwb.uk, ewbVar));
        pm pmVar = this.h;
        if (pmVar != null && this.n != f2) {
            this.n = f2;
            pmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, am.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = am.M(44.0f);
        } else {
            M = am.M(15.0f) + am.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
