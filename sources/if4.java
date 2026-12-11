// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class if4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public if4(View view) {
        this.h = new Paint(1);
        this.d = new fn(350L, view, r63.h);
        this.f = new m99(view);
        this.g = new e61(view);
        ho hoVar = new ho(false, false, false);
        this.e = hoVar;
        hoVar.w(am.M(11.0f));
        hoVar.r(true, true);
        hoVar.setCallback(view);
        hoVar.N = (int) (am.q.x * 0.3f);
        this.b = false;
        hoVar.t(jh6.M0(2131746097, null), false, true);
        String M0 = jh6.M0(2131746096, null);
        TextPaint textPaint = hoVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(jh6.M0(2131746097, null))));
    }

    public final void a(qe4 qe4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == qe4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (qe4Var.W0 > ((qe4) arrayList.get(i)).W0) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.add(i, qe4Var);
        } else {
            arrayList.add(qe4Var);
        }
    }

    public final void b(boolean z) {
        cr3 cr3Var = (cr3) this.f;
        hf4 hf4Var = (hf4) this.h;
        if (z) {
            cr3Var.a(hf4Var);
            hf4Var.run();
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            cr3Var.a(hf4Var);
            cr3Var.c(hf4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        Paint paint = (Paint) this.h;
        m99 m99Var = (m99) this.f;
        ho hoVar = (ho) this.e;
        if (z != this.b) {
            this.b = z;
            hoVar.t(jh6.M0(z ? 2131746096 : 2131746097, null), true, true);
        }
        int c = (int) (hoVar.c() + am.M(23.66f));
        float M = am.M(17.66f);
        rectF.set(f - c, f2 - M, f, f2);
        float a = ((e61) this.g).a(0.02f) * ((fn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(vo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            hoVar.setBounds((int) (rectF.left + am.M(6.0f)), (int) rectF.top, (int) (rectF.right - am.M(17.66f)), (int) rectF.bottom);
            hoVar.u(i);
            hoVar.draw(canvas);
            float M2 = am.M(14.0f);
            int M3 = (int) ((rectF.right - am.M(3.33f)) - M2);
            float f4 = M2 / 2.0f;
            m99Var.setBounds(M3, (int) ((rectF.centerY() - f4) + am.M(0.33f)), (int) (rectF.right - am.M(3.33f)), (int) (rectF.centerY() + f4 + am.M(0.33f)));
            Paint paint2 = m99Var.b;
            paint2.setColor(i);
            paint2.setAlpha(m99Var.d);
            boolean z3 = !z;
            if (m99Var.e != z3) {
                m99Var.e = z3;
                m99Var.a.invalidate();
            }
            m99Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((e61) this.g).c(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public if4(int i, int i2, cr3 cr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new hf4(this, (byte) 0);
        this.h = new hf4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = cr3Var;
    }
}
