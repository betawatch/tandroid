// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mib {
    public int a;
    public final RectF b = new RectF();
    public final go c;
    public final go d;
    public final go e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final je0 l;
    public final je0 m;
    public vmd n;
    public vmd o;
    public boolean p;
    public final o71 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public vmd u;
    public int v;
    public final /* synthetic */ nib w;

    public mib(nib nibVar, boolean z, long j) {
        String str;
        this.w = nibVar;
        c93 c93Var = c93.h;
        this.c = new go(nibVar, 0L, 600L, c93Var);
        this.d = new go(nibVar, 0L, 200L, c93Var);
        this.e = new go(nibVar, 0L, 350L, c93Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(nibVar);
        this.k = imageReceiver;
        je0 je0Var = new je0((bqd) null);
        this.l = je0Var;
        je0 je0Var2 = new je0((bqd) null);
        this.m = je0Var2;
        this.q = new o71(nibVar);
        this.i = z;
        this.j = j;
        oib oibVar = nibVar.w;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(oibVar.l1).b2(Long.valueOf(j));
            str = nee.l(b2);
            je0Var.q(b2);
            imageReceiver.T(b2, je0Var, null);
        } else {
            TLRPC.Chat O0 = wp7.w1(oibVar.l1).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            je0Var.p(O0);
            imageReceiver.T(O0, je0Var, null);
        }
        imageReceiver.p0(an.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        je0Var2.f(21);
        je0Var2.g(fqd.u0(fqd.W7, oibVar.k1));
        this.n = new vmd(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        nib nibVar = this.w;
        if (i >= 0 && i < nibVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (nibVar.getWidth() - an.M(80.0f)) / Math.max(1.0f, nibVar.n);
        float M = ((nibVar.n - (f4 + 0.5f)) * width) + an.M(40.0f);
        float M2 = an.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - an.M(50.0f), f5 + M, an.M(50.0f) + M2);
        float f6 = (0.3f * e) + 0.7f;
        canvas.scale(f6, f6, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (e > 0.0f) {
            float e2 = this.e.e(this.p);
            if (e2 < 1.0f) {
                f3 = 255.0f;
                float M3 = an.M(56.0f);
                f = 40.0f;
                float M4 = an.M(56.0f);
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.h0(M - (an.M(56.0f) / 2.0f), M2 - (an.M(56.0f) / 2.0f), M3, M4);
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
                int M5 = i2 - (an.M(56.0f) / 2);
                int i3 = (int) M2;
                int M6 = i3 - (an.M(56.0f) / 2);
                int M7 = (an.M(56.0f) / 2) + i2;
                int M8 = (an.M(56.0f) / 2) + i3;
                je0 je0Var = this.m;
                je0Var.setBounds(M5, M6, M7, M8);
                je0Var.y = (int) (e * f3 * e2);
                je0Var.draw(canvas);
                je0Var.y = q28.d4;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = an.P;
        rectF.set((M - (this.o.c / f2)) - an.M(5.66f), (an.M(23.0f) + M2) - (an.M(16.0f) / f2), (this.o.c / f2) + M + an.M(5.66f), (an.M(16.0f) / f2) + an.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, nibVar.f);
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
        vmd vmdVar = this.o;
        vmdVar.c(M - (vmdVar.c / f2), an.M(23.0f) + M2, e, -1, canvas);
        vmd vmdVar2 = this.n;
        vmdVar2.p = width - an.M(4.0f);
        vmdVar2.c(M - (this.n.j() / f2), an.M(42.0f) + M2, e, fqd.u0(fqd.A6, nibVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - an.M(12.0f), i6 - an.M(f), an.M(12.0f) + i5, i6 - an.M(16.0f));
            this.s.setBounds(i5 - an.M(12.0f), i6 - an.M(f), an.M(12.0f) + i5, i6 - an.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            vmd vmdVar3 = this.u;
            vmdVar3.c(M - (vmdVar3.c / f2), M2 - an.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        String str;
        String str2;
        nib nibVar = this.w;
        oib oibVar = nibVar.w;
        if (this.i) {
            if ((this.p ? 2666000L : this.j == aee.h(oibVar.l1).e() ? 0L : this.j) != j) {
                this.p = j == 2666000;
                if (j == 0 || j == 2666000) {
                    j = aee.h(oibVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = oo6.M0(2131744501, null);
                } else {
                    ImageReceiver imageReceiver = this.k;
                    je0 je0Var = this.l;
                    if (j >= 0) {
                        TLRPC.User b2 = wp7.w1(oibVar.l1).b2(Long.valueOf(this.j));
                        str = nee.l(b2);
                        je0Var.q(b2);
                        imageReceiver.T(b2, je0Var, null);
                    } else {
                        TLRPC.Chat O0 = wp7.w1(oibVar.l1).O0(Long.valueOf(-this.j));
                        str = O0 == null ? "" : O0.title;
                        je0Var.p(O0);
                        imageReceiver.T(O0, je0Var, null);
                    }
                    str2 = str;
                }
                this.n = new vmd(str2, 12.0f, null);
                nibVar.invalidate();
            }
        }
    }
}
