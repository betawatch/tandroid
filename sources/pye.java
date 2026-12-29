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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pye extends FrameLayout {
    public final cg0 a;
    public final Paint b;
    public final RectF c;
    public final sn d;
    public oye e;
    public String f;
    public cn h;
    public int n;
    public boolean r;
    public final /* synthetic */ rye s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pye(rye ryeVar, Context context) {
        super(context);
        this.s = ryeVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new sn(this, 0L, 260L, i63.h);
        setWillNotDraw(false);
        u0i.a(this);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, euh.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        oye oyeVar = this.e;
        if (oyeVar != null) {
            long j = oyeVar.a;
            rye ryeVar = this.s;
            if (j == 0 ? oyeVar.b.equals(ryeVar.c0) : j == ryeVar.b0) {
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
        rye ryeVar = this.s;
        TextPaint textPaint = ryeVar.o0;
        ule uleVar = ryeVar.e;
        float f = this.d.f(false, this.r ? 1.0f : 0.0f);
        int u0 = yle.u0(yle.lk, uleVar);
        RectF rectF = this.c;
        rectF.set(nm.M(3.0f), (getHeight() - nm.M(28.0f)) / 2.0f, getWidth() - nm.M(3.0f), (nm.M(28.0f) + getHeight()) / 2.0f);
        int f2 = so2.f(f, yle.u0(yle.I5, uleVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
        int f3 = so2.f(f, yle.u0(yle.A6, uleVar), yle.u0(yle.ok, uleVar));
        cn cnVar = this.h;
        if (cnVar != null && this.n != f3) {
            this.n = f3;
            cnVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, nm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = nm.M(44.0f);
        } else {
            M = nm.M(15.0f) + nm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
