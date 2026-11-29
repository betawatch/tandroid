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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m3c extends FrameLayout {
    public final df0 a;
    public final Paint b;
    public final RectF c;
    public final mn d;
    public l3c e;
    public String f;
    public wm h;
    public int n;
    public boolean r;
    public final /* synthetic */ o3c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3c(o3c o3cVar, Context context) {
        super(context);
        this.s = o3cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new mn(this, 0L, 260L, r53.h);
        setWillNotDraw(false);
        s1f.a(this);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        l3c l3cVar = this.e;
        if (l3cVar != null) {
            long j = l3cVar.a;
            o3c o3cVar = this.s;
            if (j == 0 ? l3cVar.b.equals(o3cVar.W) : j == o3cVar.V) {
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
        o3c o3cVar = this.s;
        TextPaint textPaint = o3cVar.l0;
        wqb wqbVar = o3cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = brb.v0(brb.tk, wqbVar);
        RectF rectF = this.c;
        rectF.set(hm.L(3.0f), (getHeight() - hm.L(28.0f)) / 2.0f, getWidth() - hm.L(3.0f), (hm.L(28.0f) + getHeight()) / 2.0f);
        int f = co2.f(e, brb.v0(brb.O5, wqbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
        int f2 = co2.f(e, brb.v0(brb.G6, wqbVar), brb.v0(brb.wk, wqbVar));
        wm wmVar = this.h;
        if (wmVar != null && this.n != f2) {
            this.n = f2;
            wmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, hm.L(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int L;
        if (this.f == null) {
            L = hm.L(44.0f);
        } else {
            L = hm.L(15.0f) + hm.L(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30), i2);
    }
}
