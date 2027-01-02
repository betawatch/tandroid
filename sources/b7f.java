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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b7f extends FrameLayout {
    public final vf0 a;
    public final Paint b;
    public final RectF c;
    public final un d;
    public a7f e;
    public String f;
    public en h;
    public int n;
    public boolean r;
    public final /* synthetic */ d7f s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7f(d7f d7fVar, Context context) {
        super(context);
        this.s = d7fVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new un(this, 0L, 260L, q33.h);
        setWillNotDraw(false);
        bai.a(this);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        addView(vf0Var, f2i.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        a7f a7fVar = this.e;
        if (a7fVar != null) {
            long j = a7fVar.a;
            d7f d7fVar = this.s;
            if (j == 0 ? a7fVar.b.equals(d7fVar.c0) : j == d7fVar.b0) {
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
        d7f d7fVar = this.s;
        TextPaint textPaint = d7fVar.o0;
        ave aveVar = d7fVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = eve.u0(eve.lk, aveVar);
        RectF rectF = this.c;
        rectF.set(pm.M(3.0f), (getHeight() - pm.M(28.0f)) / 2.0f, getWidth() - pm.M(3.0f), (pm.M(28.0f) + getHeight()) / 2.0f);
        int f2 = im2.f(f, eve.u0(eve.I5, aveVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
        int f3 = im2.f(f, eve.u0(eve.A6, aveVar), eve.u0(eve.ok, aveVar));
        en enVar = this.h;
        if (enVar != null && this.n != f3) {
            this.n = f3;
            enVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, pm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pm.M(44.0f);
        } else {
            M = pm.M(15.0f) + pm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
