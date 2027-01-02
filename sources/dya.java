// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dya {
    public int a;
    public final RectF b = new RectF();
    public final un c;
    public final un d;
    public final un e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final md0 l;
    public final md0 m;
    public tre n;
    public tre o;
    public boolean p;
    public final u51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public tre u;
    public int v;
    public final /* synthetic */ eya w;

    public dya(eya eyaVar, boolean z, long j) {
        String str;
        this.w = eyaVar;
        q33 q33Var = q33.h;
        this.c = new un(eyaVar, 0L, 600L, q33Var);
        this.d = new un(eyaVar, 0L, 200L, q33Var);
        this.e = new un(eyaVar, 0L, 350L, q33Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(eyaVar);
        this.k = imageReceiver;
        md0 md0Var = new md0((ave) null);
        this.l = md0Var;
        md0 md0Var2 = new md0((ave) null);
        this.m = md0Var2;
        this.q = new u51(eyaVar);
        this.i = z;
        this.j = j;
        fya fyaVar = eyaVar.w;
        if (j >= 0) {
            w8d b2 = rd7.w1(fyaVar.l1).b2(Long.valueOf(j));
            str = hif.l(b2);
            md0Var.p(b2);
            imageReceiver.S(b2, md0Var, null);
        } else {
            jlb O0 = rd7.w1(fyaVar.l1).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            md0Var.o(O0);
            imageReceiver.S(O0, md0Var, null);
        }
        imageReceiver.o0(pm.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        md0Var2.f(21);
        md0Var2.g(eve.u0(eve.W7, fyaVar.k1));
        this.n = new tre(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        eya eyaVar = this.w;
        if (i >= 0 && i < eyaVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (eyaVar.getWidth() - pm.M(80.0f)) / Math.max(1.0f, eyaVar.n);
        float M = ((eyaVar.n - (f4 + 0.5f)) * width) + pm.M(40.0f);
        float M2 = pm.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - pm.M(50.0f), f5 + M, pm.M(50.0f) + M2);
        float f6 = (0.3f * e) + 0.7f;
        canvas.scale(f6, f6, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (e > 0.0f) {
            float e2 = this.e.e(this.p);
            if (e2 < 1.0f) {
                f3 = 255.0f;
                float M3 = pm.M(56.0f);
                f = 40.0f;
                float M4 = pm.M(56.0f);
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.g0(M - (pm.M(56.0f) / 2.0f), M2 - (pm.M(56.0f) / 2.0f), M3, M4);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (e2 > 0.0f) {
                int i2 = (int) M;
                int M5 = i2 - (pm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M6 = i3 - (pm.M(56.0f) / 2);
                int M7 = (pm.M(56.0f) / 2) + i2;
                int M8 = (pm.M(56.0f) / 2) + i3;
                md0 md0Var = this.m;
                md0Var.setBounds(M5, M6, M7, M8);
                md0Var.y = (int) (e * f3 * e2);
                md0Var.draw(canvas);
                md0Var.y = jq7.d4;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = pm.P;
        rectF.set((M - (this.o.c / f2)) - pm.M(5.66f), (pm.M(23.0f) + M2) - (pm.M(16.0f) / f2), (this.o.c / f2) + M + pm.M(5.66f), (pm.M(16.0f) / f2) + pm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, eyaVar.f);
        int i4 = (int) (e * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        tre treVar = this.o;
        treVar.c(M - (treVar.c / f2), pm.M(23.0f) + M2, e, -1, canvas);
        tre treVar2 = this.n;
        treVar2.p = width - pm.M(4.0f);
        treVar2.c(M - (this.n.j() / f2), pm.M(42.0f) + M2, e, eve.u0(eve.A6, eyaVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - pm.M(12.0f), i6 - pm.M(f), pm.M(12.0f) + i5, i6 - pm.M(16.0f));
            this.s.setBounds(i5 - pm.M(12.0f), i6 - pm.M(f), pm.M(12.0f) + i5, i6 - pm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            tre treVar3 = this.u;
            treVar3.c(M - (treVar3.c / f2), M2 - pm.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        String str;
        String str2;
        eya eyaVar = this.w;
        fya fyaVar = eyaVar.w;
        if (this.i) {
            if ((this.p ? 2666000L : this.j == yhf.h(fyaVar.l1).e() ? 0L : this.j) != j) {
                this.p = j == 2666000;
                if (j == 0 || j == 2666000) {
                    j = yhf.h(fyaVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = md6.M0(2131744462, null);
                } else {
                    ImageReceiver imageReceiver = this.k;
                    md0 md0Var = this.l;
                    if (j >= 0) {
                        w8d b2 = rd7.w1(fyaVar.l1).b2(Long.valueOf(this.j));
                        str = hif.l(b2);
                        md0Var.p(b2);
                        imageReceiver.S(b2, md0Var, null);
                    } else {
                        jlb O0 = rd7.w1(fyaVar.l1).O0(Long.valueOf(-this.j));
                        str = O0 == null ? "" : O0.title;
                        md0Var.o(O0);
                        imageReceiver.S(O0, md0Var, null);
                    }
                    str2 = str;
                }
                this.n = new tre(str2, 12.0f, null);
                eyaVar.invalidate();
            }
        }
    }
}
