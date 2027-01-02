// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uc4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public uc4(View view) {
        this.h = new Paint(1);
        this.d = new un(350L, view, q33.h);
        this.f = new a39(view);
        this.g = new u51(view);
        wo woVar = new wo(false, false, false);
        this.e = woVar;
        woVar.w(pm.M(11.0f));
        woVar.r(true, true);
        woVar.setCallback(view);
        woVar.N = (int) (pm.q.x * 0.3f);
        this.b = false;
        woVar.t(md6.M0(2131745970, null), false, true);
        String M0 = md6.M0(2131745969, null);
        TextPaint textPaint = woVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(md6.M0(2131745970, null))));
    }

    public final void a(dc4 dc4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == dc4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (dc4Var.T0 > ((dc4) arrayList.get(i)).T0) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.add(i, dc4Var);
        } else {
            arrayList.add(dc4Var);
        }
    }

    public final void b(boolean z) {
        kp3 kp3Var = (kp3) this.f;
        tc4 tc4Var = (tc4) this.h;
        if (z) {
            kp3Var.a(tc4Var);
            tc4Var.run();
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            kp3Var.a(tc4Var);
            kp3Var.c(tc4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        Paint paint = (Paint) this.h;
        a39 a39Var = (a39) this.f;
        wo woVar = (wo) this.e;
        if (z != this.b) {
            this.b = z;
            woVar.t(md6.M0(z ? 2131745969 : 2131745970, null), true, true);
        }
        int c = (int) (woVar.c() + pm.M(23.66f));
        float M = pm.M(17.66f);
        rectF.set(f - c, f2 - M, f, f2);
        float a = ((u51) this.g).a(0.02f) * ((un) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(im2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            woVar.setBounds((int) (rectF.left + pm.M(6.0f)), (int) rectF.top, (int) (rectF.right - pm.M(17.66f)), (int) rectF.bottom);
            woVar.u(i);
            woVar.draw(canvas);
            float M2 = pm.M(14.0f);
            int M3 = (int) ((rectF.right - pm.M(3.33f)) - M2);
            float f4 = M2 / 2.0f;
            a39Var.setBounds(M3, (int) ((rectF.centerY() - f4) + pm.M(0.33f)), (int) (rectF.right - pm.M(3.33f)), (int) (rectF.centerY() + f4 + pm.M(0.33f)));
            Paint paint2 = a39Var.b;
            paint2.setColor(i);
            paint2.setAlpha(a39Var.d);
            boolean z3 = !z;
            if (a39Var.e != z3) {
                a39Var.e = z3;
                a39Var.a.invalidate();
            }
            a39Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((u51) this.g).c(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uc4(int i, int i2, kp3 kp3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new tc4(this, (byte) 0);
        this.h = new tc4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = kp3Var;
    }
}
