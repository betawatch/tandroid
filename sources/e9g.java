// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e9g implements v9g {
    public final ew2 a;
    public final String b;
    public final r9g c;
    public final ave d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public w9g h;
    public int n;
    public boolean r;

    public e9g(ew2 ew2Var, int i, ghb ghbVar, ave aveVar) {
        this.a = ew2Var;
        this.d = aveVar;
        String w = l9g.w(i, ghbVar);
        this.b = w;
        this.c = l9g.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        r9g r9gVar = this.c;
        if (r9gVar == null || (i = this.n) <= 0) {
            return;
        }
        int min = Math.min(l9g.c(this.b, r9gVar, i), pm.M(320.0f));
        float M = pm.M(yda.U0);
        canvas.save();
        canvas.translate(f, f2);
        this.f.rewind();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, this.n, min);
        this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.f);
        int u0 = eve.u0(eve.lb, this.d) | (-16777216);
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawRect(rectF, paint);
        w9g w9gVar = this.h;
        if (w9gVar != null && w9gVar.c(canvas, this.n)) {
            this.a.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    public final void b(int i) {
        r9g r9gVar = this.c;
        if (r9gVar == null || i <= 0) {
            return;
        }
        this.n = i;
        r9gVar.m(i);
        if (this.r) {
            return;
        }
        this.r = true;
        r9gVar.k(cag.a(this.d, true));
        w9g w9gVar = this.h;
        if (w9gVar == null) {
            w9gVar = new w9g(this, pm.p);
            this.h = w9gVar;
        }
        w9gVar.b(r9gVar);
        this.h.q(true);
        l9g.u(r9gVar);
    }

    @Override // v9g
    public final void i() {
        this.a.invalidate();
    }

    @Override // v9g
    public final void k() {
        ew2 ew2Var = this.a;
        ew2Var.requestLayout();
        ew2Var.invalidate();
    }

    @Override // v9g
    public final void d() {
    }

    @Override // v9g
    public final void c(boolean z) {
    }

    @Override // v9g
    public final void setCursor(String str) {
    }
}
