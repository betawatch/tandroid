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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sac extends FrameLayout {
    public final mf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public rac e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final /* synthetic */ uac s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sac(uac uacVar, Context context) {
        super(context);
        this.s = uacVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, f73.h);
        setWillNotDraw(false);
        t9f.a(this);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, j3f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        rac racVar = this.e;
        if (racVar != null) {
            long j = racVar.a;
            uac uacVar = this.s;
            if (j == 0 ? racVar.b.equals(uacVar.W) : j == uacVar.V) {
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
        uac uacVar = this.s;
        TextPaint textPaint = uacVar.l0;
        ayb aybVar = uacVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int u0 = eyb.u0(eyb.lk, aybVar);
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, getWidth() - bm.M(3.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
        int f = hp2.f(e, eyb.u0(eyb.I5, aybVar), u0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f2 = hp2.f(e, eyb.u0(eyb.A6, aybVar), eyb.u0(eyb.ok, aybVar));
        qm qmVar = this.h;
        if (qmVar != null && this.n != f2) {
            this.n = f2;
            qmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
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
