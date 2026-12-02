// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sc5 {
    public final nqb d;
    public final nqb e;
    public final nqb f;
    public tb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final tc5[] c = new tc5[4];
    public boolean h = true;
    public final tm i = new tm(new rc5(this, 0), 320, j63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public sc5() {
        int i = 0;
        while (true) {
            tc5[] tc5VarArr = this.c;
            if (i >= tc5VarArr.length) {
                this.a.setColor(xtb.w0(null, xtb.kh, false));
                this.d = new nqb(pf6.M0(2131751778, null), 12.0f, ol.o());
                nqb nqbVar = new nqb(pf6.M0(2131751776, null), 11.0f, null);
                nqbVar.l(99);
                nqbVar.o(ol.M(200.0f));
                nqbVar.k(ol.M(2.66f));
                this.e = nqbVar;
                this.f = new nqb(pf6.M0(2131751777, null), 14.0f, ol.o());
                b(null);
                return;
            }
            tc5VarArr[i] = new tc5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        nqb nqbVar = this.d;
        nqbVar.p = f - ol.M(132.0f);
        int f3 = lo2.f(f2, this.j, xtb.w0(null, xtb.kh, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = nqbVar.j() + ol.M(86.0f) + ol.M(14.0f);
        float M = ol.M(28.0f);
        float M2 = ol.M(232.0f);
        float h = this.e.h() + ol.M(54.0f) + ol.M(50.0f);
        float S1 = ol.S1(j, M2, f2);
        float S12 = ol.S1(M, h, f2);
        float V1 = ol.V1(f2, ol.M(14.0f), ol.M(16.0f));
        RectF rectF = ol.P;
        rectF.set((f - S1) / 2.0f, 0.0f, (f + S1) / 2.0f, S12);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = ol.M(18.0f);
        int M4 = ol.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = ol.M(10.0f) + ol.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, ol.M(10.0f) + ol.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - ol.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + ol.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + ol.M(27.33f)) - f10), f9 + f10, M7);
        ol.b2(f2, rectF2, rectF3, rectF3);
        tc5[] tc5VarArr = this.c;
        boolean b = tc5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((ol.M(10.0f) + (ol.M(27.0f) + ((int) rectF.left))) - f4, f5, ol.M(10.0f) + ol.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + ol.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + ol.M(27.33f) + f10));
        ol.b2(f2, rectF2, rectF3, rectF3);
        if (tc5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        nqbVar.c(f7 - (nqbVar.j() / 2.0f), M / 2.0f, ol.S1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((ol.M(10.0f) + (((int) rectF.right) - ol.M(47.0f))) - f4, f5, ol.M(10.0f) + (((int) rectF.right) - ol.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + ol.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + ol.M(27.33f) + f10));
        ol.b2(f2, rectF2, rectF3, rectF3);
        if (tc5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((ol.M(10.0f) + (((int) rectF.right) - ol.M(27.0f))) - f4, f5, ol.M(10.0f) + (((int) rectF.right) - ol.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + ol.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + ol.M(27.33f) + f10));
        ol.b2(f2, rectF2, rectF3, rectF3);
        boolean z2 = tc5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(ol.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), ol.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - ol.M(40.0f), rectF.right, ol.M(0.66f) + (h - ol.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - ol.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            tc5 tc5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            wc2 wc2Var = tc5Var.k;
            boolean z = tc5Var.f;
            tc5Var.f = str != null;
            if (str != null && (tc5Var.d == null || !TextUtils.equals(tc5Var.l, str))) {
                dm dmVar = tc5Var.d;
                if (dmVar != null) {
                    dmVar.n(wc2Var);
                }
                tc5Var.c = sx3.g(str);
                int k = ygc.k();
                dm dmVar2 = new dm();
                dmVar2.l = 1.0f;
                dmVar2.n = null;
                dmVar2.o = null;
                dmVar2.g = 21;
                dmVar2.h = k;
                dmVar2.x();
                dm.w();
                tc5Var.d = dmVar2;
                tc5Var.l = str;
                dmVar2.q(str);
                tc5Var.c();
                if (tc5Var.j) {
                    tc5Var.d.a(wc2Var);
                }
            }
            if (tc5Var.f && !z) {
                tc5Var.e = false;
            }
        }
        tb tbVar = this.g;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }
}
