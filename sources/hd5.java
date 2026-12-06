// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hd5 {
    public final hsb d;
    public final hsb e;
    public final hsb f;
    public vb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final id5[] c = new id5[4];
    public boolean h = true;
    public final zm i = new zm(new dd5(this, 1), 320, n63.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public hd5() {
        int i = 0;
        while (true) {
            id5[] id5VarArr = this.c;
            if (i >= id5VarArr.length) {
                this.a.setColor(svb.x0(null, svb.ih, false));
                this.d = new hsb(fg6.M0(2131751779, null), 12.0f, ul.o());
                hsb hsbVar = new hsb(fg6.M0(2131751777, null), 11.0f, null);
                hsbVar.l(99);
                hsbVar.o(ul.M(200.0f));
                hsbVar.k(ul.M(2.66f));
                this.e = hsbVar;
                this.f = new hsb(fg6.M0(2131751778, null), 14.0f, ul.o());
                b(null);
                return;
            }
            id5VarArr[i] = new id5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        hsb hsbVar = this.d;
        hsbVar.p = f - ul.M(132.0f);
        int f3 = qo2.f(f2, this.j, svb.x0(null, svb.ih, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = hsbVar.j() + ul.M(86.0f) + ul.M(14.0f);
        float M = ul.M(28.0f);
        float M2 = ul.M(232.0f);
        float h = this.e.h() + ul.M(54.0f) + ul.M(50.0f);
        float T1 = ul.T1(j, M2, f2);
        float T12 = ul.T1(M, h, f2);
        float W1 = ul.W1(f2, ul.M(14.0f), ul.M(16.0f));
        RectF rectF = ul.P;
        rectF.set((f - T1) / 2.0f, 0.0f, (f + T1) / 2.0f, T12);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = ul.M(18.0f);
        int M4 = ul.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = ul.M(10.0f) + ul.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, ul.M(10.0f) + ul.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - ul.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + ul.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f9 + f10, M7);
        ul.c2(f2, rectF2, rectF3, rectF3);
        id5[] id5VarArr = this.c;
        boolean b = id5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((ul.M(10.0f) + (ul.M(27.0f) + ((int) rectF.left))) - f4, f5, ul.M(10.0f) + ul.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        if (id5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        hsbVar.c(f7 - (hsbVar.j() / 2.0f), M / 2.0f, ul.T1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((ul.M(10.0f) + (((int) rectF.right) - ul.M(47.0f))) - f4, f5, ul.M(10.0f) + (((int) rectF.right) - ul.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        if (id5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((ul.M(10.0f) + (((int) rectF.right) - ul.M(27.0f))) - f4, f5, ul.M(10.0f) + (((int) rectF.right) - ul.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + ul.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + ul.M(27.33f) + f10));
        ul.c2(f2, rectF2, rectF3, rectF3);
        boolean z2 = id5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(ul.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), ul.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - ul.M(40.0f), rectF.right, ul.M(0.66f) + (h - ul.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - ul.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            id5 id5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            bd2 bd2Var = id5Var.k;
            boolean z = id5Var.f;
            id5Var.f = str != null;
            if (str != null && (id5Var.d == null || !TextUtils.equals(id5Var.l, str))) {
                jm jmVar = id5Var.d;
                if (jmVar != null) {
                    jmVar.n(bd2Var);
                }
                id5Var.c = yx3.g(str);
                int k = uic.k();
                jm jmVar2 = new jm();
                jmVar2.l = 1.0f;
                jmVar2.n = null;
                jmVar2.o = null;
                jmVar2.g = 21;
                jmVar2.h = k;
                jmVar2.x();
                jm.w();
                id5Var.d = jmVar2;
                id5Var.l = str;
                jmVar2.q(str);
                id5Var.c();
                if (id5Var.j) {
                    id5Var.d.a(bd2Var);
                }
            }
            if (id5Var.f && !z) {
                id5Var.e = false;
            }
        }
        vb vbVar = this.g;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }
}
