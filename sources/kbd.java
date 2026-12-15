// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kbd implements zbd {
    public final mz2 a;
    public final String b;
    public final vbd c;
    public final ayb d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public acd h;
    public int n;
    public boolean r;

    public kbd(mz2 mz2Var, int i, TLRPC.BotInlineResult botInlineResult, ayb aybVar) {
        this.a = mz2Var;
        this.d = aybVar;
        String w = pbd.w(i, botInlineResult);
        this.b = w;
        this.c = pbd.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        vbd vbdVar = this.c;
        if (vbdVar == null || (i = this.n) <= 0) {
            return;
        }
        int min = Math.min(pbd.c(this.b, vbdVar, i), bm.M(320.0f));
        float M = bm.M(hoa.U0);
        canvas.save();
        canvas.translate(f, f2);
        this.f.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.n, min);
        this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.f);
        int u0 = eyb.u0(eyb.lb, this.d) | (-16777216);
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawRect(rectF, paint);
        acd acdVar = this.h;
        if (acdVar != null && acdVar.c(canvas, this.n)) {
            this.a.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    public final void c(int i) {
        vbd vbdVar = this.c;
        if (vbdVar == null || i <= 0) {
            return;
        }
        this.n = i;
        vbdVar.m(i);
        if (this.r) {
            return;
        }
        this.r = true;
        vbdVar.k(gcd.a(this.d, true));
        acd acdVar = this.h;
        if (acdVar == null) {
            acdVar = new acd(this, bm.p);
            this.h = acdVar;
        }
        acdVar.b(vbdVar);
        this.h.q(true);
        pbd.u(vbdVar);
    }

    @Override // zbd
    public final void h() {
        this.a.invalidate();
    }

    @Override // zbd
    public final void j() {
        mz2 mz2Var = this.a;
        mz2Var.requestLayout();
        mz2Var.invalidate();
    }

    @Override // zbd
    public final void b(boolean z) {
    }

    @Override // zbd
    public final void d() {
    }

    @Override // zbd
    public final void setCursor(String str) {
    }
}
