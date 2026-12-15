// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class if5 {
    public final tub d;
    public final tub e;
    public final tub f;
    public wb g;
    public int j;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final jf5[] c = new jf5[4];
    public boolean h = true;
    public final gn i = new gn(new wb5(this, 3), 320, f73.h, 0);
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    private final Path m = new Path();

    public if5() {
        int i = 0;
        while (true) {
            jf5[] jf5VarArr = this.c;
            if (i >= jf5VarArr.length) {
                this.a.setColor(cyb.v0(null, cyb.ch, false));
                this.d = new tub(hi6.M0(2131751780, null), 12.0f, bm.o());
                tub tubVar = new tub(hi6.M0(2131751778, null), 11.0f, null);
                tubVar.l(99);
                tubVar.o(bm.M(200.0f));
                tubVar.k(bm.M(2.66f));
                this.e = tubVar;
                this.f = new tub(hi6.M0(2131751779, null), 14.0f, bm.o());
                b(null);
                return;
            }
            jf5VarArr[i] = new jf5(i);
            i++;
        }
    }

    public final boolean a(Canvas canvas, float f, float f2) {
        canvas.save();
        tub tubVar = this.d;
        tubVar.p = f - bm.M(132.0f);
        int f3 = hp2.f(f2, this.j, cyb.v0(null, cyb.ch, false));
        Paint paint = this.a;
        paint.setColor(f3);
        float d = this.i.d(this.h);
        float j = tubVar.j() + bm.M(86.0f) + bm.M(14.0f);
        float M = bm.M(28.0f);
        float M2 = bm.M(232.0f);
        float h = this.e.h() + bm.M(54.0f) + bm.M(50.0f);
        float U1 = bm.U1(j, M2, f2);
        float U12 = bm.U1(M, h, f2);
        float X1 = bm.X1(f2, bm.M(14.0f), bm.M(16.0f));
        RectF rectF = bm.P;
        rectF.set((f - U1) / 2.0f, 0.0f, (f + U1) / 2.0f, U12);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        this.m.rewind();
        this.m.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.m);
        int M3 = bm.M(18.0f);
        int M4 = bm.M(30.0f);
        int i = M3 / 2;
        int centerY = ((int) rectF.centerY()) - i;
        int centerY2 = ((int) rectF.centerY()) + i;
        float M5 = bm.M(10.0f) + bm.M(7.0f) + ((int) rectF.left);
        float f4 = M3 / 2.0f;
        float f5 = centerY;
        float f6 = centerY2;
        RectF rectF2 = this.k;
        rectF2.set(M5 - f4, f5, bm.M(10.0f) + bm.M(7.0f) + ((int) rectF.left) + f4, f6);
        float f7 = f / 2.0f;
        float f8 = f7 - (r4 << 1);
        float M6 = (int) ((M2 - bm.M(32.0f)) / 4.0f);
        float f9 = (int) ((0.5f * M6) + f8);
        float f10 = M4 / 2.0f;
        float M7 = (int) (rectF.top + bm.M(27.33f) + f10);
        RectF rectF3 = this.l;
        rectF3.set(f9 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f9 + f10, M7);
        bm.d2(f2, rectF2, rectF3, rectF3);
        jf5[] jf5VarArr = this.c;
        boolean b = jf5VarArr[0].b(canvas, rectF3, f2);
        rectF2.set((bm.M(10.0f) + (bm.M(27.0f) + ((int) rectF.left))) - f4, f5, bm.M(10.0f) + bm.M(27.0f) + ((int) rectF.left) + f4, f6);
        float f11 = (int) ((1.5f * M6) + f8);
        boolean z = b;
        rectF3.set(f11 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f11 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (jf5VarArr[1].b(canvas, rectF3, f2)) {
            z = true;
        }
        tubVar.c(f7 - (tubVar.j() / 2.0f), M / 2.0f, bm.U1(1.0f, 0.75f, d) * (1.0f - f2), -1, canvas);
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(47.0f)) + f4, f6);
        float f12 = (int) ((M6 * 2.5f) + f8);
        rectF3.set(f12 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f12 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        if (jf5VarArr[2].b(canvas, rectF3, f2)) {
            z = true;
        }
        rectF2.set((bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f))) - f4, f5, bm.M(10.0f) + (((int) rectF.right) - bm.M(27.0f)) + f4, f6);
        float f13 = (int) ((M6 * 3.5f) + f8);
        rectF3.set(f13 - f10, (int) ((rectF.top + bm.M(27.33f)) - f10), f13 + f10, (int) (rectF.top + bm.M(27.33f) + f10));
        bm.d2(f2, rectF2, rectF3, rectF3);
        boolean z2 = jf5VarArr[3].b(canvas, rectF3, f2) ? true : z;
        if (f2 > 0.0f) {
            this.e.c(bm.M(16.0f) + (rectF.centerX() - (M2 / 2.0f)), bm.M(54.0f), f2, -1, canvas);
            Paint paint2 = this.b;
            paint2.setColor(-16777216);
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRect(rectF.left, h - bm.M(40.0f), rectF.right, bm.M(0.66f) + (h - bm.M(40.0f)), paint2);
            this.f.c(rectF.centerX() - (this.f.j() / 2.0f), h - bm.M(20.0f), f2, -1, canvas);
        }
        canvas.restore();
        return z2;
    }

    public final void b(String[] strArr) {
        this.h = strArr == null;
        for (int i = 0; i < 4; i++) {
            jf5 jf5Var = this.c[i];
            String str = strArr == null ? null : strArr[i];
            jd2 jd2Var = jf5Var.k;
            boolean z = jf5Var.f;
            jf5Var.f = str != null;
            if (str != null && (jf5Var.d == null || !TextUtils.equals(jf5Var.l, str))) {
                qm qmVar = jf5Var.d;
                if (qmVar != null) {
                    qmVar.n(jd2Var);
                }
                jf5Var.c = qy3.g(str);
                int k = dlc.k();
                qm qmVar2 = new qm();
                qmVar2.l = 1.0f;
                qmVar2.n = null;
                qmVar2.o = null;
                qmVar2.g = 21;
                qmVar2.h = k;
                qmVar2.x();
                qm.w();
                jf5Var.d = qmVar2;
                jf5Var.l = str;
                qmVar2.q(str);
                jf5Var.c();
                if (jf5Var.j) {
                    jf5Var.d.a(jd2Var);
                }
            }
            if (jf5Var.f && !z) {
                jf5Var.e = false;
            }
        }
        wb wbVar = this.g;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }
}
