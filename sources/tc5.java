// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tc5 {
    public final nqb d;
    public final nqb e;
    public final nqb f;
    public tb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final uc5[] c = new uc5[4];
    public boolean h = true;
    public final um i = new um(new sc5(this, 0), 320, k63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public tc5() {
        int i = 0;
        while (true) {
            uc5[] uc5VarArr = this.c;
            if (i >= uc5VarArr.length) {
                this.a.setColor(wtb.w0(null, wtb.kh, false));
                this.d = new nqb(qf6.M0(2131751778, null), 12.0f, pl.o());
                nqb nqbVar = new nqb(qf6.M0(2131751776, null), 11.0f, null);
                nqbVar.l(99);
                nqbVar.o(pl.M(200.0f));
                nqbVar.k(pl.M(2.66f));
                this.e = nqbVar;
                this.f = new nqb(qf6.M0(2131751777, null), 14.0f, pl.o());
                b(null);
                return;
            }
            uc5VarArr[i] = new uc5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        nqb nqbVar = this.d;
        nqbVar.p = f - pl.M(132.0f);
        int f3 = mo2.f(f2, this.j, wtb.w0(null, wtb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = nqbVar.j() + pl.M(86.0f) + pl.M(14.0f);
        float M = pl.M(28.0f);
        float M2 = pl.M(232.0f);
        float h = this.e.h() + pl.M(54.0f) + pl.M(50.0f);
        float T1 = pl.T1(j, M2, f2);
        float T12 = pl.T1(M, h, f2);
        float W1 = pl.W1(f2, pl.M(14.0f), pl.M(16.0f));
        RectF rectF = pl.P;
        rectF.set((f - T1) / 2.0f, 0.0f, (f + T1) / 2.0f, T12);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = pl.M(18.0f);
        int M4 = pl.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = pl.M(10.0f) + pl.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, pl.M(10.0f) + pl.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - pl.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + pl.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f9 + f10, M7);
        pl.c2(f2, rectF2, rectF3, rectF3);
        uc5[] uc5VarArr = this.c;
        boolean b = uc5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((pl.M(10.0f) + (pl.M(27.0f) + ((int) rectF.left))) - f4, f5, pl.M(10.0f) + pl.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        if (uc5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        nqbVar.c(f7 - (nqbVar.j() / 2.0f), M / 2.0f, pl.T1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((pl.M(10.0f) + (((int) rectF.right) - pl.M(47.0f))) - f4, f5, pl.M(10.0f) + (((int) rectF.right) - pl.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        if (uc5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((pl.M(10.0f) + (((int) rectF.right) - pl.M(27.0f))) - f4, f5, pl.M(10.0f) + (((int) rectF.right) - pl.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + pl.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + pl.M(27.33f) + f10));
        pl.c2(f2, rectF2, rectF3, rectF3);
        boolean z2 = uc5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(pl.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), pl.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - pl.M(40.0f), rectF.right, pl.M(0.66f) + (h - pl.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - pl.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            uc5 uc5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            xc2 xc2Var = uc5Var.k;
            boolean z = uc5Var.f;
            uc5Var.f = str != null;
            if (str != null && (uc5Var.d == null || !TextUtils.equals(uc5Var.l, str))) {
                em emVar = uc5Var.d;
                if (emVar != null) {
                    emVar.n(xc2Var);
                }
                uc5Var.c = tx3.g(str);
                int k = ygc.k();
                em emVar2 = new em();
                emVar2.l = 1.0f;
                emVar2.n = null;
                emVar2.o = null;
                emVar2.g = 21;
                emVar2.h = k;
                emVar2.x();
                em.w();
                uc5Var.d = emVar2;
                uc5Var.l = str;
                emVar2.q(str);
                uc5Var.c();
                if (uc5Var.j) {
                    uc5Var.d.a(xc2Var);
                }
            }
            if (uc5Var.f && !z) {
                uc5Var.e = false;
            }
        }
        tb tbVar = this.g;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }
}
