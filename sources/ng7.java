// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ng7 extends on9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ po0 d;
    public final /* synthetic */ e30 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ kc8 h;

    public ng7(kc8 kc8Var, Context context, po0 po0Var, e30 e30Var, boolean z) {
        this.h = kc8Var;
        this.c = context;
        this.d = po0Var;
        this.e = e30Var;
        this.f = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // un9
    public final int d(int i) {
        return wd2.c((hh7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        zg7 e;
        kc8 kc8Var = this.h;
        ArrayList arrayList = kc8Var.x0;
        hh7 hh7Var = (hh7) arrayList.get((arrayList.size() - 1) - i);
        View view = qo9Var.a;
        if (!(view instanceof vf2)) {
            if (view instanceof yn1) {
                ((yn1) view).setMessageObject(hh7Var);
                return;
            }
            return;
        }
        vf2 vf2Var = (vf2) view;
        ch7 ch7Var = kc8Var.y0;
        if (ch7Var == null || (e = ch7Var.e(hh7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        ch7 ch7Var2 = kc8Var.y0;
        vf2Var.M3(hh7Var, ch7Var2, ch7Var2 != null, z, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        pg7 pg7Var = this.h.I0;
        wd2 wd2Var = wd2.P[i];
        boolean b = wd2Var.b();
        Context context = this.c;
        if (!b) {
            mg7 mg7Var = new mg7(this, context, aee.w0, pg7Var);
            mg7Var.l6 = true;
            return new zm9(mg7Var);
        }
        yn1 x = yn1.x(context, wd2Var, false, pg7Var);
        to0 to0Var = new to0(this.d, x, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(Math.max(16, pwa.S0) - 2));
        textPaint.setColor(-1);
        x.setPaintsOverride(new s63(this, textPaint, to0Var));
        return new zm9(x);
    }
}
