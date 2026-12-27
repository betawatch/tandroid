// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ik4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ik4(View view) {
        this.h = new Paint(1);
        this.d = new go(350L, view, c93.h);
        this.f = new di9(view);
        this.g = new o71(view);
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.r(true, true);
        hpVar.setCallback(view);
        hpVar.N = (int) (an.q.x * 0.3f);
        this.b = false;
        hpVar.t(oo6.M0(2131746003, null), false, true);
        String M0 = oo6.M0(2131746002, null);
        TextPaint textPaint = hpVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(oo6.M0(2131746003, null))));
    }

    public final void a(qj4 qj4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == qj4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (qj4Var.X0 > ((qj4) arrayList.get(i)).X0) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.add(i, qj4Var);
        } else {
            arrayList.add(qj4Var);
        }
    }

    public final void b(boolean z) {
        iv3 iv3Var = (iv3) this.f;
        hk4 hk4Var = (hk4) this.h;
        if (z) {
            iv3Var.a(hk4Var);
            hk4Var.run();
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            iv3Var.a(hk4Var);
            iv3Var.c(hk4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        Paint paint = (Paint) this.h;
        di9 di9Var = (di9) this.f;
        hp hpVar = (hp) this.e;
        if (z != this.b) {
            this.b = z;
            hpVar.t(oo6.M0(z ? 2131746002 : 2131746003, null), true, true);
        }
        int c = (int) (hpVar.c() + an.M(23.66f));
        float M = an.M(17.66f);
        rectF.set(f - c, f2 - M, f, f2);
        float a = ((o71) this.g).a(0.02f) * ((go) this.d).e(z2);
        if (a > 0.0f) {
            paint.setColor(fr2.p(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            hpVar.setBounds((int) (rectF.left + an.M(6.0f)), (int) rectF.top, (int) (rectF.right - an.M(17.66f)), (int) rectF.bottom);
            hpVar.u(i);
            hpVar.draw(canvas);
            float M2 = an.M(14.0f);
            int M3 = (int) ((rectF.right - an.M(3.33f)) - M2);
            float f4 = M2 / 2.0f;
            di9Var.setBounds(M3, (int) ((rectF.centerY() - f4) + an.M(0.33f)), (int) (rectF.right - an.M(3.33f)), (int) (rectF.centerY() + f4 + an.M(0.33f)));
            Paint paint2 = di9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(di9Var.d);
            boolean z3 = !z;
            if (di9Var.e != z3) {
                di9Var.e = z3;
                di9Var.a.invalidate();
            }
            di9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((o71) this.g).c(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ik4(int i, int i2, iv3 iv3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new hk4(this, (byte) 0);
        this.h = new hk4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = iv3Var;
    }
}
