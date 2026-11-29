// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hz9 extends View {
    public gz9 a;
    public final mn b;
    public final jm0 c;
    public l79 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ iz9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz9(iz9 iz9Var, Context context) {
        super(context);
        this.s = iz9Var;
        this.b = new mn(this, 0L, 260L, r53.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        s1f.a(this);
        lm0 lm0Var = iz9Var.w;
        if (lm0Var != null) {
            jm0 c = lm0Var.c(this, null, false);
            c.q(iz9Var.x);
            c.v(hm.L(5.0f));
            c.s = false;
            hm0 hm0Var = c.h0;
            if (hm0Var != null) {
                hm0Var.g(false);
            }
            um8.r(c, hm.L(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        gz9 gz9Var = this.a;
        if (gz9Var != null) {
            gz9Var.o = z;
            mn mnVar = this.b;
            if (z2) {
                gz9Var.h = gz9Var.M;
                gz9Var.f = gz9Var.N;
                gz9Var.g = gz9Var.O;
                mnVar.e(true, 0.0f);
            } else {
                mnVar.e(true, 1.0f);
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
        gz9 gz9Var = this.a;
        if (gz9Var != null) {
            gz9Var.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            gz9 gz9Var = this.a;
            if (gz9Var != null) {
                gz9Var.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        iz9 iz9Var = this.s;
        Paint paint = iz9Var.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        gz9 gz9Var = this.a;
        int i = gz9Var.A;
        int i2 = (height - i) / 2;
        jm0 jm0Var = this.c;
        if (jm0Var != null) {
            Rect rect = hm.Q;
            rect.set(width, i2, gz9Var.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                m79.h(rectF2, rectF, this.f);
            }
            rect.inset(-hm.L(4.0f), -hm.L(4.0f));
            rect.right = hm.L(1.0f) + rect.right;
            jm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            jm0Var.draw(canvas);
            wqb wqbVar = iz9Var.c;
            paint.setColor((wqbVar == null ? !brb.I.o() : !wqbVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int L = hm.L(8.67f);
        gz9 gz9Var = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(L + (gz9Var != null ? gz9Var.z : hm.L(44.33f)), TLObject.FLAG_30), i2);
    }
}
