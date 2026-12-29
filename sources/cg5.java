// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cg5 {
    public final mie d;
    public final mie e;
    public final mie f;
    public ub g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final dg5[] c = new dg5[4];
    public boolean h = true;
    public final sn i = new sn(new s45(this, 12), 320, i63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public cg5() {
        int i = 0;
        while (true) {
            dg5[] dg5VarArr = this.c;
            if (i >= dg5VarArr.length) {
                this.a.setColor(yle.v0(null, yle.ch, false));
                this.d = new mie(fj6.M0(2131751744, null), 12.0f, nm.o());
                mie mieVar = new mie(fj6.M0(2131751742, null), 11.0f, null);
                mieVar.l(99);
                mieVar.o(nm.M(200.0f));
                mieVar.k(nm.M(2.66f));
                this.e = mieVar;
                this.f = new mie(fj6.M0(2131751743, null), 14.0f, nm.o());
                b(null);
                return;
            }
            dg5VarArr[i] = new dg5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        mie mieVar = this.d;
        mieVar.p = f - nm.M(132.0f);
        int f3 = so2.f(f2, this.j, yle.v0(null, yle.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = mieVar.j() + nm.M(86.0f) + nm.M(14.0f);
        float M = nm.M(28.0f);
        float M2 = nm.M(232.0f);
        float h = this.e.h() + nm.M(54.0f) + nm.M(50.0f);
        float V1 = nm.V1(j, M2, f2);
        float V12 = nm.V1(M, h, f2);
        float Y1 = nm.Y1(f2, nm.M(14.0f), nm.M(16.0f));
        RectF rectF = nm.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = nm.M(18.0f);
        int M4 = nm.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = nm.M(10.0f) + nm.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, nm.M(10.0f) + nm.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - nm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + nm.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f9 + f10, M7);
        nm.e2(f2, rectF2, rectF3, rectF3);
        dg5[] dg5VarArr = this.c;
        boolean b = dg5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((nm.M(10.0f) + (nm.M(27.0f) + ((int) rectF.left))) - f4, f5, nm.M(10.0f) + nm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        if (dg5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        mieVar.c(f7 - (mieVar.j() / 2.0f), M / 2.0f, nm.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((nm.M(10.0f) + (((int) rectF.right) - nm.M(47.0f))) - f4, f5, nm.M(10.0f) + (((int) rectF.right) - nm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        if (dg5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((nm.M(10.0f) + (((int) rectF.right) - nm.M(27.0f))) - f4, f5, nm.M(10.0f) + (((int) rectF.right) - nm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + nm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + nm.M(27.33f) + f10));
        nm.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = dg5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(nm.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), nm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - nm.M(40.0f), rectF.right, nm.M(0.66f) + (h - nm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - nm.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            dg5 dg5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            yc2 yc2Var = dg5Var.k;
            boolean z = dg5Var.f;
            dg5Var.f = str != null;
            if (str != null && (dg5Var.d == null || !TextUtils.equals(dg5Var.l, str))) {
                cn cnVar = dg5Var.d;
                if (cnVar != null) {
                    cnVar.n(yc2Var);
                }
                dg5Var.c = oz3.g(str);
                int k = t9f.k();
                cn cnVar2 = new cn();
                cnVar2.l = 1.0f;
                cnVar2.n = null;
                cnVar2.o = null;
                cnVar2.g = 21;
                cnVar2.h = k;
                cnVar2.w();
                cn.v();
                dg5Var.d = cnVar2;
                dg5Var.l = str;
                cnVar2.q(str);
                dg5Var.c();
                if (dg5Var.j) {
                    dg5Var.d.a(yc2Var);
                }
            }
            if (dg5Var.f && !z) {
                dg5Var.e = false;
            }
        }
        ub ubVar = this.g;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }
}
