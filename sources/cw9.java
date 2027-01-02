// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cw9 extends View {
    public bw9 a;
    public final un b;
    public final zm0 c;
    public a69 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ dw9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw9(dw9 dw9Var, Context context) {
        super(context);
        this.s = dw9Var;
        this.b = new un(this, 0L, 260L, q33.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        bai.a(this);
        bn0 bn0Var = dw9Var.w;
        if (bn0Var != null) {
            zm0 c = bn0Var.c(this, null, false);
            c.q(dw9Var.x);
            c.v(pm.M(5.0f));
            c.s = false;
            xm0 xm0Var = c.k0;
            if (xm0Var != null) {
                xm0Var.g(false);
            }
            qm8.s(c, pm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        bw9 bw9Var = this.a;
        if (bw9Var != null) {
            bw9Var.o = z;
            un unVar = this.b;
            if (z2) {
                bw9Var.h = bw9Var.M;
                bw9Var.f = bw9Var.N;
                bw9Var.g = bw9Var.O;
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
        bw9 bw9Var = this.a;
        if (bw9Var != null) {
            bw9Var.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            bw9 bw9Var = this.a;
            if (bw9Var != null) {
                bw9Var.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dw9 dw9Var = this.s;
        Paint paint = dw9Var.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        bw9 bw9Var = this.a;
        int i = bw9Var.A;
        int i2 = (height - i) / 2;
        zm0 zm0Var = this.c;
        if (zm0Var != null) {
            Rect rect = pm.Q;
            rect.set(width, i2, bw9Var.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                b69.h(rectF2, rectF, this.f);
            }
            rect.inset(-pm.M(4.0f), -pm.M(4.0f));
            rect.right = pm.M(1.0f) + rect.right;
            zm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            zm0Var.draw(canvas);
            ave aveVar = dw9Var.c;
            paint.setColor((aveVar == null ? !eve.I.o() : !aveVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pm.M(8.67f);
        bw9 bw9Var = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (bw9Var != null ? bw9Var.z : pm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
