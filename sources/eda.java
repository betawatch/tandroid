// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eda extends View {
    public dda a;
    public final hn b;
    public final hn0 c;
    public vk9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ fda s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eda(fda fdaVar, Context context) {
        super(context);
        this.s = fdaVar;
        this.b = new hn(this, 0L, 260L, i83.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        nkf.a(this);
        jn0 jn0Var = fdaVar.w;
        if (jn0Var != null) {
            hn0 c = jn0Var.c(this, null, false);
            c.q(fdaVar.x);
            c.v(cm.M(5.0f));
            c.s = false;
            fn0 fn0Var = c.m0;
            if (fn0Var != null) {
                fn0Var.g(false);
            }
            wz8.s(c, cm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        dda ddaVar = this.a;
        if (ddaVar != null) {
            ddaVar.o = z;
            hn hnVar = this.b;
            if (z2) {
                ddaVar.h = ddaVar.M;
                ddaVar.f = ddaVar.N;
                ddaVar.g = ddaVar.O;
                hnVar.e(true, 0.0f);
            } else {
                hnVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r) {
            return;
        }
        dda ddaVar = this.a;
        if (ddaVar != null) {
            ddaVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            dda ddaVar = this.a;
            if (ddaVar != null) {
                ddaVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fda fdaVar = this.s;
        Paint paint = fdaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        dda ddaVar = this.a;
        int i = ddaVar.A;
        int i2 = (height - i) / 2;
        hn0 hn0Var = this.c;
        if (hn0Var != null) {
            Rect rect = cm.Q;
            rect.set(width, i2, ddaVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                wk9.h(rectF2, rectF, this.f);
            }
            rect.inset(-cm.M(4.0f), -cm.M(4.0f));
            rect.right = cm.M(1.0f) + rect.right;
            hn0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            hn0Var.draw(canvas);
            f6c f6cVar = fdaVar.c;
            paint.setColor((f6cVar == null ? !j6c.I.o() : !f6cVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = cm.M(8.67f);
        dda ddaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (ddaVar != null ? ddaVar.z : cm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
