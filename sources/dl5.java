// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dl5 {
    public final eod d;
    public final eod e;
    public final eod f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final el5[] c = new el5[4];
    public boolean h = true;
    public final go i = new go(new lb5(this, 10), 320, d93.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public dl5() {
        int i = 0;
        while (true) {
            el5[] el5VarArr = this.c;
            if (i >= el5VarArr.length) {
                this.a.setColor(ord.v0(null, ord.ch, false));
                this.d = new eod(qo6.M0(2131751744, null), 12.0f, an.o());
                eod eodVar = new eod(qo6.M0(2131751742, null), 11.0f, null);
                eodVar.l(99);
                eodVar.o(an.M(200.0f));
                eodVar.k(an.M(2.66f));
                this.e = eodVar;
                this.f = new eod(qo6.M0(2131751743, null), 14.0f, an.o());
                b(null);
                return;
            }
            el5VarArr[i] = new el5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        eod eodVar = this.d;
        eodVar.p = f - an.M(132.0f);
        int f3 = gr2.f(f2, this.j, ord.v0(null, ord.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = eodVar.j() + an.M(86.0f) + an.M(14.0f);
        float M = an.M(28.0f);
        float M2 = an.M(232.0f);
        float h = this.e.h() + an.M(54.0f) + an.M(50.0f);
        float V1 = an.V1(j, M2, f2);
        float V12 = an.V1(M, h, f2);
        float Y1 = an.Y1(f2, an.M(14.0f), an.M(16.0f));
        RectF rectF = an.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = an.M(18.0f);
        int M4 = an.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = an.M(10.0f) + an.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, an.M(10.0f) + an.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - an.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + an.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + an.M(27.33f)) - f10), f9 + f10, M7);
        an.e2(f2, rectF2, rectF3, rectF3);
        el5[] el5VarArr = this.c;
        boolean b = el5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((an.M(10.0f) + (an.M(27.0f) + ((int) rectF.left))) - f4, f5, an.M(10.0f) + an.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + an.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + an.M(27.33f) + f10));
        an.e2(f2, rectF2, rectF3, rectF3);
        if (el5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        eodVar.c(f7 - (eodVar.j() / 2.0f), M / 2.0f, an.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((an.M(10.0f) + (((int) rectF.right) - an.M(47.0f))) - f4, f5, an.M(10.0f) + (((int) rectF.right) - an.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + an.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + an.M(27.33f) + f10));
        an.e2(f2, rectF2, rectF3, rectF3);
        if (el5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((an.M(10.0f) + (((int) rectF.right) - an.M(27.0f))) - f4, f5, an.M(10.0f) + (((int) rectF.right) - an.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + an.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + an.M(27.33f) + f10));
        an.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = el5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(an.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), an.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - an.M(40.0f), rectF.right, an.M(0.66f) + (h - an.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - an.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            el5 el5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            ff2 ff2Var = el5Var.k;
            boolean z = el5Var.f;
            el5Var.f = str != null;
            if (str != null && (el5Var.d == null || !TextUtils.equals(el5Var.l, str))) {
                pn pnVar = el5Var.d;
                if (pnVar != null) {
                    pnVar.n(ff2Var);
                }
                el5Var.c = p24.g(str);
                int k = mfe.k();
                pn pnVar2 = new pn();
                pnVar2.l = 1.0f;
                pnVar2.n = null;
                pnVar2.o = null;
                pnVar2.g = 21;
                pnVar2.h = k;
                pnVar2.w();
                pn.v();
                el5Var.d = pnVar2;
                el5Var.l = str;
                pnVar2.q(str);
                el5Var.c();
                if (el5Var.j) {
                    el5Var.d.a(ff2Var);
                }
            }
            if (el5Var.f && !z) {
                el5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
