// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lea extends View {
    public kea a;
    public final go b;
    public final eo0 c;
    public jm9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ mea s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lea(mea meaVar, Context context) {
        super(context);
        this.s = meaVar;
        this.b = new go(this, 0L, 260L, d93.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        m6h.a(this);
        go0 go0Var = meaVar.w;
        if (go0Var != null) {
            eo0 c = go0Var.c(this, null, false);
            c.q(meaVar.x);
            c.v(an.M(5.0f));
            c.s = false;
            co0 co0Var = c.k0;
            if (co0Var != null) {
                co0Var.g(false);
            }
            g19.s(c, an.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        kea keaVar = this.a;
        if (keaVar != null) {
            keaVar.o = z;
            go goVar = this.b;
            if (z2) {
                keaVar.h = keaVar.M;
                keaVar.f = keaVar.N;
                keaVar.g = keaVar.O;
                goVar.f(true, 0.0f);
            } else {
                goVar.f(true, 1.0f);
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
        kea keaVar = this.a;
        if (keaVar != null) {
            keaVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            kea keaVar = this.a;
            if (keaVar != null) {
                keaVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mea meaVar = this.s;
        Paint paint = meaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        kea keaVar = this.a;
        int i = keaVar.A;
        int i2 = (height - i) / 2;
        eo0 eo0Var = this.c;
        if (eo0Var != null) {
            Rect rect = an.Q;
            rect.set(width, i2, keaVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                km9.h(rectF2, rectF, this.f);
            }
            rect.inset(-an.M(4.0f), -an.M(4.0f));
            rect.right = an.M(1.0f) + rect.right;
            eo0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            eo0Var.draw(canvas);
            krd krdVar = meaVar.c;
            paint.setColor((krdVar == null ? !ord.I.o() : !krdVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = an.M(8.67f);
        kea keaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (keaVar != null ? keaVar.z : an.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
