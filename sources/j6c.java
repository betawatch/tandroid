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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j6c extends FrameLayout {
    public final bf0 a;
    public final Paint b;
    public final RectF c;
    public final um d;
    public i6c e;
    public String f;
    public em h;
    public int n;
    public boolean r;
    public final /* synthetic */ l6c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6c(l6c l6cVar, Context context) {
        super(context);
        this.s = l6cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new um(this, 0L, 260L, k63.h);
        setWillNotDraw(false);
        d5f.a(this);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, sye.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        i6c i6cVar = this.e;
        if (i6cVar != null) {
            long j = i6cVar.a;
            l6c l6cVar = this.s;
            if (j == 0 ? i6cVar.b.equals(l6cVar.W) : j == l6cVar.V) {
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
        l6c l6cVar = this.s;
        TextPaint textPaint = l6cVar.l0;
        stb stbVar = l6cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = wtb.v0(wtb.tk, stbVar);
        RectF rectF = this.c;
        rectF.set(pl.M(3.0f), (getHeight() - pl.M(28.0f)) / 2.0f, getWidth() - pl.M(3.0f), (pl.M(28.0f) + getHeight()) / 2.0f);
        int f = mo2.f(e, wtb.v0(wtb.O5, stbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
        int f2 = mo2.f(e, wtb.v0(wtb.G6, stbVar), wtb.v0(wtb.wk, stbVar));
        em emVar = this.h;
        if (emVar != null && this.n != f2) {
            this.n = f2;
            emVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, pl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pl.M(44.0f);
        } else {
            M = pl.M(15.0f) + pl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
