// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qm8 extends bm8 {
    public final gn d;
    public final y69 e;
    public final qm0 f;
    public float h;

    public qm8(View view, atb atbVar) {
        super(atbVar);
        y69 y69Var = new y69(view);
        this.e = y69Var;
        y69Var.d(null, true, false);
        y69Var.t = 650.0f;
        y69Var.e(false, 0.69f);
        y69Var.p.setStrokeWidth(gl.M(1.5f));
        this.f = new qm0(260L, view, q53.h);
        gn gnVar = new gn(true, false, false);
        this.d = gnVar;
        gnVar.x(gl.o());
        gnVar.w(gl.M(13.0f));
        gnVar.b = 17;
        int v0 = etb.v0(etb.i6, atbVar);
        if (this.b != v0) {
            etb.F1(this.a, v0, false);
            this.b = v0;
        }
    }

    @Override // bm8
    public final void a(int i) {
        this.a.setAlpha(i);
        this.d.C = i;
    }

    public final float b() {
        return this.f.e;
    }

    public final void c(int i) {
        this.d.u(i);
        this.e.o = i;
    }

    public final void d(float f) {
        if (this.h != f) {
            this.h = f;
            Rect bounds = getBounds();
            int i = (int) this.h;
            this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = this.f.e;
        if (f < 1.0f) {
            is3.b(canvas, this.d, 1.0f - f);
        }
        if (f > 0.0f) {
            float exactCenterX = getBounds().exactCenterX();
            float exactCenterY = getBounds().exactCenterY();
            canvas.save();
            canvas.scale(f, f, exactCenterX, exactCenterY);
            this.e.a(canvas);
            canvas.restore();
        }
    }

    @Override // bm8, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        int i = (int) this.h;
        this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        int M = gl.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
