// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t5b {
    public int a;
    public final RectF b = new RectF();
    public final tm c;
    public final tm d;
    public final tm e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final oc0 l;
    public final oc0 m;
    public mqb n;
    public mqb o;
    public boolean p;
    public final t51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public mqb u;
    public int v;
    public final /* synthetic */ u5b w;

    public t5b(u5b u5bVar, boolean z, long j) {
        String str;
        this.w = u5bVar;
        j63 j63Var = j63.h;
        this.c = new tm(u5bVar, 0L, 600L, j63Var);
        this.d = new tm(u5bVar, 0L, 200L, j63Var);
        this.e = new tm(u5bVar, 0L, 350L, j63Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(u5bVar);
        this.k = imageReceiver;
        oc0 oc0Var = new oc0((rtb) null);
        this.l = oc0Var;
        oc0 oc0Var2 = new oc0((rtb) null);
        this.m = oc0Var2;
        this.q = new t51(u5bVar);
        this.i = z;
        this.j = j;
        v5b v5bVar = u5bVar.w;
        if (j >= 0) {
            TLRPC.User X1 = yg7.s1(v5bVar.i1).X1(Long.valueOf(j));
            str = lhc.l(X1);
            oc0Var.q(X1);
            imageReceiver.U(X1, oc0Var, null);
        } else {
            TLRPC.Chat M0 = yg7.s1(v5bVar.i1).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            oc0Var.p(M0);
            imageReceiver.U(M0, oc0Var, null);
        }
        imageReceiver.q0(ol.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        oc0Var2.f(21);
        oc0Var2.g(wtb.v0(wtb.c8, v5bVar.h1));
        this.n = new mqb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        u5b u5bVar = this.w;
        if (i >= 0 && i < u5bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (u5bVar.getWidth() - ol.M(80.0f)) / Math.max(1.0f, u5bVar.n);
        float M = ((u5bVar.n - (e + 0.5f)) * width) + ol.M(40.0f);
        float M2 = ol.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - ol.M(50.0f), f4 + M, ol.M(50.0f) + M2);
        float f5 = (0.3f * d) + 0.7f;
        canvas.scale(f5, f5, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (d > 0.0f) {
            float d2 = this.e.d(this.p);
            if (d2 < 1.0f) {
                f3 = 255.0f;
                float M3 = ol.M(56.0f);
                f = 40.0f;
                float M4 = ol.M(56.0f);
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.i0(M - (ol.M(56.0f) / 2.0f), M2 - (ol.M(56.0f) / 2.0f), M3, M4);
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (d2 > 0.0f) {
                int i2 = (int) M;
                int M5 = i2 - (ol.M(56.0f) / 2);
                int i3 = (int) M2;
                int M6 = i3 - (ol.M(56.0f) / 2);
                int M7 = (ol.M(56.0f) / 2) + i2;
                int M8 = (ol.M(56.0f) / 2) + i3;
                oc0 oc0Var = this.m;
                oc0Var.setBounds(M5, M6, M7, M8);
                oc0Var.y = (int) (d * f3 * d2);
                oc0Var.draw(canvas);
                oc0Var.y = ds7.d4;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = ol.P;
        rectF.set((M - (this.o.c / f2)) - ol.M(5.66f), (ol.M(23.0f) + M2) - (ol.M(16.0f) / f2), (this.o.c / f2) + M + ol.M(5.66f), (ol.M(16.0f) / f2) + ol.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, u5bVar.f);
        int i4 = (int) (d * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        mqb mqbVar = this.o;
        mqbVar.c(M - (mqbVar.c / f2), ol.M(23.0f) + M2, d, -1, canvas);
        mqb mqbVar2 = this.n;
        mqbVar2.p = width - ol.M(4.0f);
        mqbVar2.c(M - (this.n.j() / f2), ol.M(42.0f) + M2, d, wtb.v0(wtb.G6, u5bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - ol.M(12.0f), i6 - ol.M(f), ol.M(12.0f) + i5, i6 - ol.M(16.0f));
            this.s.setBounds(i5 - ol.M(12.0f), i6 - ol.M(f), ol.M(12.0f) + i5, i6 - ol.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            mqb mqbVar3 = this.u;
            mqbVar3.c(M - (mqbVar3.c / f2), M2 - ol.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        String str;
        String str2;
        u5b u5bVar = this.w;
        v5b v5bVar = u5bVar.w;
        if (this.i) {
            if ((this.p ? 2666000L : this.j == xgc.h(v5bVar.i1).e() ? 0L : this.j) != j) {
                this.p = j == 2666000;
                if (j == 0 || j == 2666000) {
                    j = xgc.h(v5bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = of6.M0(2131744691, null);
                } else {
                    ImageReceiver imageReceiver = this.k;
                    oc0 oc0Var = this.l;
                    if (j >= 0) {
                        TLRPC.User X1 = yg7.s1(v5bVar.i1).X1(Long.valueOf(this.j));
                        str = lhc.l(X1);
                        oc0Var.q(X1);
                        imageReceiver.U(X1, oc0Var, null);
                    } else {
                        TLRPC.Chat M0 = yg7.s1(v5bVar.i1).M0(Long.valueOf(-this.j));
                        str = M0 == null ? "" : M0.title;
                        oc0Var.p(M0);
                        imageReceiver.U(M0, oc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new mqb(str2, 12.0f, null);
                u5bVar.invalidate();
            }
        }
    }
}
