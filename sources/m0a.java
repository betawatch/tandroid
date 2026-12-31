// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m0a extends View {
    public l0a a;
    public final un b;
    public final cn0 c;
    public p99 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ n0a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0a(n0a n0aVar, Context context) {
        super(context);
        this.s = n0aVar;
        this.b = new un(this, 0L, 260L, t43.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        u8i.a(this);
        en0 en0Var = n0aVar.w;
        if (en0Var != null) {
            cn0 c = en0Var.c(this, null, false);
            c.q(n0aVar.x);
            c.v(pm.M(5.0f));
            c.s = false;
            an0 an0Var = c.k0;
            if (an0Var != null) {
                an0Var.g(false);
            }
            qp8.s(c, pm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        l0a l0aVar = this.a;
        if (l0aVar != null) {
            l0aVar.o = z;
            un unVar = this.b;
            if (z2) {
                l0aVar.h = l0aVar.M;
                l0aVar.f = l0aVar.N;
                l0aVar.g = l0aVar.O;
                unVar.f(true, 0.0f);
            } else {
                unVar.f(true, 1.0f);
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
        l0a l0aVar = this.a;
        if (l0aVar != null) {
            l0aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            l0a l0aVar = this.a;
            if (l0aVar != null) {
                l0aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        n0a n0aVar = this.s;
        Paint paint = n0aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        l0a l0aVar = this.a;
        int i = l0aVar.A;
        int i2 = (height - i) / 2;
        cn0 cn0Var = this.c;
        if (cn0Var != null) {
            Rect rect = pm.Q;
            rect.set(width, i2, l0aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                q99.h(rectF2, rectF, this.f);
            }
            rect.inset(-pm.M(4.0f), -pm.M(4.0f));
            rect.right = pm.M(1.0f) + rect.right;
            cn0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            cn0Var.draw(canvas);
            wue wueVar = n0aVar.c;
            paint.setColor((wueVar == null ? !ave.I.o() : !wueVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pm.M(8.67f);
        l0a l0aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (l0aVar != null ? l0aVar.z : pm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
