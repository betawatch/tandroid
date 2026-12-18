// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fk5 {
    public final y2c d;
    public final y2c e;
    public final y2c f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final gk5[] c = new gk5[4];
    public boolean h = true;
    public final hn i = new hn(new ff5(this, 4), 320, i83.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public fk5() {
        int i = 0;
        while (true) {
            gk5[] gk5VarArr = this.c;
            if (i >= gk5VarArr.length) {
                this.a.setColor(j6c.v0(null, j6c.ch, false));
                this.d = new y2c(on6.M0(2131751780, null), 12.0f, cm.o());
                y2c y2cVar = new y2c(on6.M0(2131751778, null), 11.0f, null);
                y2cVar.l(99);
                y2cVar.o(cm.M(200.0f));
                y2cVar.k(cm.M(2.66f));
                this.e = y2cVar;
                this.f = new y2c(on6.M0(2131751779, null), 14.0f, cm.o());
                b(null);
                return;
            }
            gk5VarArr[i] = new gk5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        y2c y2cVar = this.d;
        y2cVar.p = f - cm.M(132.0f);
        int f3 = lq2.f(f2, this.j, j6c.v0(null, j6c.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = y2cVar.j() + cm.M(86.0f) + cm.M(14.0f);
        float M = cm.M(28.0f);
        float M2 = cm.M(232.0f);
        float h = this.e.h() + cm.M(54.0f) + cm.M(50.0f);
        float U1 = cm.U1(j, M2, f2);
        float U12 = cm.U1(M, h, f2);
        float X1 = cm.X1(f2, cm.M(14.0f), cm.M(16.0f));
        RectF rectF = cm.P;
        rectF.set((f - U1) / 2.0f, 0.0f, (f + U1) / 2.0f, U12);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = cm.M(18.0f);
        int M4 = cm.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = cm.M(10.0f) + cm.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, cm.M(10.0f) + cm.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - cm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + cm.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + cm.M(27.33f)) - f10), f9 + f10, M7);
        cm.d2(f2, rectF2, rectF3, rectF3);
        gk5[] gk5VarArr = this.c;
        boolean b = gk5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((cm.M(10.0f) + (cm.M(27.0f) + ((int) rectF.left))) - f4, f5, cm.M(10.0f) + cm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + cm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + cm.M(27.33f) + f10));
        cm.d2(f2, rectF2, rectF3, rectF3);
        if (gk5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        y2cVar.c(f7 - (y2cVar.j() / 2.0f), M / 2.0f, cm.U1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((cm.M(10.0f) + (((int) rectF.right) - cm.M(47.0f))) - f4, f5, cm.M(10.0f) + (((int) rectF.right) - cm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + cm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + cm.M(27.33f) + f10));
        cm.d2(f2, rectF2, rectF3, rectF3);
        if (gk5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((cm.M(10.0f) + (((int) rectF.right) - cm.M(27.0f))) - f4, f5, cm.M(10.0f) + (((int) rectF.right) - cm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + cm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + cm.M(27.33f) + f10));
        cm.d2(f2, rectF2, rectF3, rectF3);
        boolean z2 = gk5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(cm.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), cm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - cm.M(40.0f), rectF.right, cm.M(0.66f) + (h - cm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - cm.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            gk5 gk5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            me2 me2Var = gk5Var.k;
            boolean z = gk5Var.f;
            gk5Var.f = str != null;
            if (str != null && (gk5Var.d == null || !TextUtils.equals(gk5Var.l, str))) {
                rm rmVar = gk5Var.d;
                if (rmVar != null) {
                    rmVar.n(me2Var);
                }
                gk5Var.c = m14.g(str);
                int k = ztc.k();
                rm rmVar2 = new rm();
                rmVar2.l = 1.0f;
                rmVar2.n = null;
                rmVar2.o = null;
                rmVar2.g = 21;
                rmVar2.h = k;
                rmVar2.w();
                rm.v();
                gk5Var.d = rmVar2;
                gk5Var.l = str;
                rmVar2.q(str);
                gk5Var.c();
                if (gk5Var.j) {
                    gk5Var.d.a(me2Var);
                }
            }
            if (gk5Var.f && !z) {
                gk5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
