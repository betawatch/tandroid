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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qac extends FrameLayout {
    public final mf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public pac e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final /* synthetic */ sac s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qac(sac sacVar, Context context) {
        super(context);
        this.s = sacVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, f73.h);
        setWillNotDraw(false);
        r9f.a(this);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, h3f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        pac pacVar = this.e;
        if (pacVar != null) {
            long j = pacVar.a;
            sac sacVar = this.s;
            if (j == 0 ? pacVar.b.equals(sacVar.W) : j == sacVar.V) {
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
        sac sacVar = this.s;
        TextPaint textPaint = sacVar.l0;
        yxb yxbVar = sacVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int u0 = cyb.u0(cyb.lk, yxbVar);
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, getWidth() - bm.M(3.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
        int f = hp2.f(e, cyb.u0(cyb.I5, yxbVar), u0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f2 = hp2.f(e, cyb.u0(cyb.A6, yxbVar), cyb.u0(cyb.ok, yxbVar));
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
