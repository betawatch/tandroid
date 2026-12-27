// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mda extends View {
    public lda a;
    public final go b;
    public final eo0 c;
    public kl9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ nda s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mda(nda ndaVar, Context context) {
        super(context);
        this.s = ndaVar;
        this.b = new go(this, 0L, 260L, c93.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        y4h.a(this);
        go0 go0Var = ndaVar.w;
        if (go0Var != null) {
            eo0 c = go0Var.c(this, null, false);
            c.q(ndaVar.x);
            c.v(an.M(5.0f));
            c.s = false;
            co0 co0Var = c.k0;
            if (co0Var != null) {
                co0Var.g(false);
            }
            g09.s(c, an.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        lda ldaVar = this.a;
        if (ldaVar != null) {
            ldaVar.o = z;
            go goVar = this.b;
            if (z2) {
                ldaVar.h = ldaVar.M;
                ldaVar.f = ldaVar.N;
                ldaVar.g = ldaVar.O;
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
        lda ldaVar = this.a;
        if (ldaVar != null) {
            ldaVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            lda ldaVar = this.a;
            if (ldaVar != null) {
                ldaVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nda ndaVar = this.s;
        Paint paint = ndaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        lda ldaVar = this.a;
        int i = ldaVar.A;
        int i2 = (height - i) / 2;
        eo0 eo0Var = this.c;
        if (eo0Var != null) {
            Rect rect = an.Q;
            rect.set(width, i2, ldaVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                ll9.h(rectF2, rectF, this.f);
            }
            rect.inset(-an.M(4.0f), -an.M(4.0f));
            rect.right = an.M(1.0f) + rect.right;
            eo0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            eo0Var.draw(canvas);
            bqd bqdVar = ndaVar.c;
            paint.setColor((bqdVar == null ? !fqd.I.o() : !bqdVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = an.M(8.67f);
        lda ldaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (ldaVar != null ? ldaVar.z : an.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
