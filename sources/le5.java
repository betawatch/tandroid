// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class le5 {
    public final ysb d;
    public final ysb e;
    public final ysb f;
    public vb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final me5[] c = new me5[4];
    public boolean h = true;
    public final fn i = new fn(new cb5(this, 2), 320, r63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public le5() {
        int i = 0;
        while (true) {
            me5[] me5VarArr = this.c;
            if (i >= me5VarArr.length) {
                this.a.setColor(jwb.x0(null, jwb.ih, false));
                this.d = new ysb(jh6.M0(2131751780, null), 12.0f, am.o());
                ysb ysbVar = new ysb(jh6.M0(2131751778, null), 11.0f, null);
                ysbVar.l(99);
                ysbVar.o(am.M(200.0f));
                ysbVar.k(am.M(2.66f));
                this.e = ysbVar;
                this.f = new ysb(jh6.M0(2131751779, null), 14.0f, am.o());
                b(null);
                return;
            }
            me5VarArr[i] = new me5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        ysb ysbVar = this.d;
        ysbVar.p = f - am.M(132.0f);
        int f3 = vo2.f(f2, this.j, jwb.x0(null, jwb.ih, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = ysbVar.j() + am.M(86.0f) + am.M(14.0f);
        float M = am.M(28.0f);
        float M2 = am.M(232.0f);
        float h = this.e.h() + am.M(54.0f) + am.M(50.0f);
        float U1 = am.U1(j, M2, f2);
        float U12 = am.U1(M, h, f2);
        float X1 = am.X1(f2, am.M(14.0f), am.M(16.0f));
        RectF rectF = am.P;
        rectF.set((f - U1) / 2.0f, 0.0f, (f + U1) / 2.0f, U12);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = am.M(18.0f);
        int M4 = am.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = am.M(10.0f) + am.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, am.M(10.0f) + am.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - am.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + am.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + am.M(27.33f)) - f10), f9 + f10, M7);
        am.d2(f2, rectF2, rectF3, rectF3);
        me5[] me5VarArr = this.c;
        boolean b = me5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((am.M(10.0f) + (am.M(27.0f) + ((int) rectF.left))) - f4, f5, am.M(10.0f) + am.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + am.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + am.M(27.33f) + f10));
        am.d2(f2, rectF2, rectF3, rectF3);
        if (me5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        ysbVar.c(f7 - (ysbVar.j() / 2.0f), M / 2.0f, am.U1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((am.M(10.0f) + (((int) rectF.right) - am.M(47.0f))) - f4, f5, am.M(10.0f) + (((int) rectF.right) - am.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + am.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + am.M(27.33f) + f10));
        am.d2(f2, rectF2, rectF3, rectF3);
        if (me5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((am.M(10.0f) + (((int) rectF.right) - am.M(27.0f))) - f4, f5, am.M(10.0f) + (((int) rectF.right) - am.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + am.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + am.M(27.33f) + f10));
        am.d2(f2, rectF2, rectF3, rectF3);
        boolean z2 = me5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(am.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), am.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - am.M(40.0f), rectF.right, am.M(0.66f) + (h - am.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - am.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            me5 me5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            ed2 ed2Var = me5Var.k;
            boolean z = me5Var.f;
            me5Var.f = str != null;
            if (str != null && (me5Var.d == null || !TextUtils.equals(me5Var.l, str))) {
                pm pmVar = me5Var.d;
                if (pmVar != null) {
                    pmVar.n(ed2Var);
                }
                me5Var.c = ay3.g(str);
                int k = djc.k();
                pm pmVar2 = new pm();
                pmVar2.l = 1.0f;
                pmVar2.n = null;
                pmVar2.o = null;
                pmVar2.g = 21;
                pmVar2.h = k;
                pmVar2.x();
                pm.w();
                me5Var.d = pmVar2;
                me5Var.l = str;
                pmVar2.q(str);
                me5Var.c();
                if (me5Var.j) {
                    me5Var.d.a(ed2Var);
                }
            }
            if (me5Var.f && !z) {
                me5Var.e = false;
            }
        }
        vb vbVar = this.g;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }
}
