// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kk8 extends zj8 {
    public final wo d;
    public final r39 e;
    public final wn0 f;
    public float h;

    public kk8(View view, ave aveVar) {
        super(aveVar);
        r39 r39Var = new r39(view);
        this.e = r39Var;
        r39Var.d(null, true, false);
        r39Var.t = 650.0f;
        r39Var.e(false, 0.69f);
        r39Var.p.setStrokeWidth(pm.M(1.5f));
        this.f = new wn0(260L, view, q33.h);
        wo woVar = new wo(true, false, false);
        this.d = woVar;
        woVar.x(pm.o());
        woVar.w(pm.M(13.0f));
        woVar.b = 17;
        int u0 = eve.u0(eve.c6, aveVar);
        if (this.b != u0) {
            eve.G1(this.a, u0, false);
            this.b = u0;
        }
    }

    @Override // zj8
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
            sr3.b(canvas, this.d, 1.0f - f);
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

    @Override // zj8, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        int i = (int) this.h;
        this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        int M = pm.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
