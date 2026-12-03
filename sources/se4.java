// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class se4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public se4(View view) {
        this.h = new Paint(1);
        this.d = new um(350L, view, k63.h);
        this.f = new y69(view);
        this.g = new u51(view);
        un unVar = new un(false, false, false);
        this.e = unVar;
        unVar.w(pl.M(11.0f));
        unVar.r(true, true);
        unVar.setCallback(view);
        unVar.N = (int) (pl.q.x * 0.3f);
        this.b = false;
        unVar.t(qf6.M0(2131746153, null), false, true);
        String M0 = qf6.M0(2131746152, null);
        TextPaint textPaint = unVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(qf6.M0(2131746153, null))));
    }

    public final void a(ae4 ae4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == ae4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (ae4Var.W0 > ((ae4) arrayList.get(i)).W0) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.add(i, ae4Var);
        } else {
            arrayList.add(ae4Var);
        }
    }

    public final void b(boolean z) {
        vq3 vq3Var = (vq3) this.f;
        re4 re4Var = (re4) this.h;
        if (z) {
            vq3Var.a(re4Var);
            re4Var.run();
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            vq3Var.a(re4Var);
            vq3Var.c(re4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        Paint paint = (Paint) this.h;
        y69 y69Var = (y69) this.f;
        un unVar = (un) this.e;
        if (z != this.b) {
            this.b = z;
            unVar.t(qf6.M0(z ? 2131746152 : 2131746153, null), true, true);
        }
        int c = (int) (unVar.c() + pl.M(23.66f));
        float M = pl.M(17.66f);
        rectF.set(f - c, f2 - M, f, f2);
        float a = ((u51) this.g).a(0.02f) * ((um) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(mo2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            unVar.setBounds((int) (rectF.left + pl.M(6.0f)), (int) rectF.top, (int) (rectF.right - pl.M(17.66f)), (int) rectF.bottom);
            unVar.u(i);
            unVar.draw(canvas);
            float M2 = pl.M(14.0f);
            int M3 = (int) ((rectF.right - pl.M(3.33f)) - M2);
            float f4 = M2 / 2.0f;
            y69Var.setBounds(M3, (int) ((rectF.centerY() - f4) + pl.M(0.33f)), (int) (rectF.right - pl.M(3.33f)), (int) (rectF.centerY() + f4 + pl.M(0.33f)));
            Paint paint2 = y69Var.b;
            paint2.setColor(i);
            paint2.setAlpha(y69Var.d);
            boolean z3 = !z;
            if (y69Var.e != z3) {
                y69Var.e = z3;
                y69Var.a.invalidate();
            }
            y69Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((u51) this.g).c(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public se4(int i, int i2, vq3 vq3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new re4(this, (byte) 0);
        this.h = new re4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = vq3Var;
    }
}
