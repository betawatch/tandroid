// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jb5 {
    public final tre d;
    public final tre e;
    public final tre f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final kb5[] c = new kb5[4];
    public boolean h = true;
    public final un i = new un(new c55(this, 8), 320, q33.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public jb5() {
        int i = 0;
        while (true) {
            kb5[] kb5VarArr = this.c;
            if (i >= kb5VarArr.length) {
                this.a.setColor(eve.v0(null, eve.ch, false));
                this.d = new tre(md6.M0(2131751744, null), 12.0f, pm.o());
                tre treVar = new tre(md6.M0(2131751742, null), 11.0f, null);
                treVar.l(99);
                treVar.o(pm.M(200.0f));
                treVar.k(pm.M(2.66f));
                this.e = treVar;
                this.f = new tre(md6.M0(2131751743, null), 14.0f, pm.o());
                b(null);
                return;
            }
            kb5VarArr[i] = new kb5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        tre treVar = this.d;
        treVar.p = f - pm.M(132.0f);
        int f3 = im2.f(f2, this.j, eve.v0(null, eve.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float e = this.i.e(this.h);
        float j = treVar.j() + pm.M(86.0f) + pm.M(14.0f);
        float M = pm.M(28.0f);
        float M2 = pm.M(232.0f);
        float h = this.e.h() + pm.M(54.0f) + pm.M(50.0f);
        float V1 = pm.V1(j, M2, f2);
        float V12 = pm.V1(M, h, f2);
        float Y1 = pm.Y1(f2, pm.M(14.0f), pm.M(16.0f));
        RectF rectF = pm.P;
        rectF.set((f - V1) / 2.0f, 0.0f, (f + V1) / 2.0f, V12);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = pm.M(18.0f);
        int M4 = pm.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = pm.M(10.0f) + pm.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, pm.M(10.0f) + pm.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - pm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + pm.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f9 + f10, M7);
        pm.e2(f2, rectF2, rectF3, rectF3);
        kb5[] kb5VarArr = this.c;
        boolean b = kb5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((pm.M(10.0f) + (pm.M(27.0f) + ((int) rectF.left))) - f4, f5, pm.M(10.0f) + pm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        if (kb5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        treVar.c(f7 - (treVar.j() / 2.0f), M / 2.0f, pm.V1(1.0f, 0.75f, e) * (1.0f - f2), -1, canvas);
        rectF2.set((pm.M(10.0f) + (((int) rectF.right) - pm.M(47.0f))) - f4, f5, pm.M(10.0f) + (((int) rectF.right) - pm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        if (kb5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((pm.M(10.0f) + (((int) rectF.right) - pm.M(27.0f))) - f4, f5, pm.M(10.0f) + (((int) rectF.right) - pm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + pm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + pm.M(27.33f) + f10));
        pm.e2(f2, rectF2, rectF3, rectF3);
        boolean z2 = kb5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(pm.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), pm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - pm.M(40.0f), rectF.right, pm.M(0.66f) + (h - pm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - pm.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            kb5 kb5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            wa2 wa2Var = kb5Var.k;
            boolean z = kb5Var.f;
            kb5Var.f = str != null;
            if (str != null && (kb5Var.d == null || !TextUtils.equals(kb5Var.l, str))) {
                en enVar = kb5Var.d;
                if (enVar != null) {
                    enVar.n(wa2Var);
                }
                kb5Var.c = lw3.g(str);
                int k = yhf.k();
                en enVar2 = new en();
                enVar2.l = 1.0f;
                enVar2.n = null;
                enVar2.o = null;
                enVar2.g = 21;
                enVar2.h = k;
                enVar2.w();
                en.v();
                kb5Var.d = enVar2;
                kb5Var.l = str;
                enVar2.q(str);
                kb5Var.c();
                if (kb5Var.j) {
                    kb5Var.d.a(wa2Var);
                }
            }
            if (kb5Var.f && !z) {
                kb5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
