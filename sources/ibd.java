// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ibd implements xbd {
    public final mz2 a;
    public final String b;
    public final tbd c;
    public final yxb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public ybd h;
    public int n;
    public boolean r;

    public ibd(mz2 mz2Var, int i, TLRPC.BotInlineResult botInlineResult, yxb yxbVar) {
        this.a = mz2Var;
        this.d = yxbVar;
        String w = nbd.w(i, botInlineResult);
        this.b = w;
        this.c = nbd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        tbd tbdVar = this.c;
        if (tbdVar == null || (i = this.n) <= 0) {
            return;
        }
        int min = Math.min(nbd.c(this.b, tbdVar, i), bm.M(320.0f));
        float M = bm.M(goa.U0);
        canvas.save();
        canvas.translate(f, f2);
        this.f.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.n, min);
        this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.f);
        int u0 = cyb.u0(cyb.lb, this.d) | (-16777216);
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawRect(rectF, paint);
        ybd ybdVar = this.h;
        if (ybdVar != null && ybdVar.c(canvas, this.n)) {
            this.a.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    public final void c(int i) {
        tbd tbdVar = this.c;
        if (tbdVar == null || i <= 0) {
            return;
        }
        this.n = i;
        tbdVar.m(i);
        if (this.r) {
            return;
        }
        this.r = true;
        tbdVar.k(ecd.a(this.d, true));
        ybd ybdVar = this.h;
        if (ybdVar == null) {
            ybdVar = new ybd(this, bm.p);
            this.h = ybdVar;
        }
        ybdVar.b(tbdVar);
        this.h.q(true);
        nbd.u(tbdVar);
    }

    @Override // xbd
    public final void h() {
        this.a.invalidate();
    }

    @Override // xbd
    public final void j() {
        mz2 mz2Var = this.a;
        mz2Var.requestLayout();
        mz2Var.invalidate();
    }

    @Override // xbd
    public final void b(boolean z) {
    }

    @Override // xbd
    public final void d() {
    }

    @Override // xbd
    public final void setCursor(String str) {
    }
}
