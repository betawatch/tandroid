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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jdc extends FrameLayout {
    public final mf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public idc e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final /* synthetic */ ldc s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdc(ldc ldcVar, Context context) {
        super(context);
        this.s = ldcVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, a73.h);
        setWillNotDraw(false);
        bdf.a(this);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, n6f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        idc idcVar = this.e;
        if (idcVar != null) {
            long j = idcVar.a;
            ldc ldcVar = this.s;
            if (j == 0 ? idcVar.b.equals(ldcVar.W) : j == ldcVar.V) {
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
        ldc ldcVar = this.s;
        TextPaint textPaint = ldcVar.l0;
        k0c k0cVar = ldcVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = p0c.u0(p0c.lk, k0cVar);
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, getWidth() - bm.M(3.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
        int f2 = fp2.f(f, p0c.u0(p0c.I5, k0cVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f3 = fp2.f(f, p0c.u0(p0c.A6, k0cVar), p0c.u0(p0c.ok, k0cVar));
        qm qmVar = this.h;
        if (qmVar != null && this.n != f3) {
            this.n = f3;
            qmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, bm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = bm.M(44.0f);
        } else {
            M = bm.M(15.0f) + bm.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
