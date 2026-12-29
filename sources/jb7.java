// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jb7 extends bh9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tn0 d;
    public final /* synthetic */ p20 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ i78 h;

    public jb7(i78 i78Var, Context context, tn0 tn0Var, p20 p20Var, boolean z) {
        this.h = i78Var;
        this.c = context;
        this.d = tn0Var;
        this.e = p20Var;
        this.f = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // gh9
    public final int d(int i) {
        return vb2.c((dc7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        ub7 e;
        i78 i78Var = this.h;
        ArrayList arrayList = i78Var.x0;
        dc7 dc7Var = (dc7) arrayList.get((arrayList.size() - 1) - i);
        View view = ci9Var.a;
        if (!(view instanceof pd2)) {
            if (view instanceof pm1) {
                ((pm1) view).setMessageObject(dc7Var);
                return;
            }
            return;
        }
        pd2 pd2Var = (pd2) view;
        xb7 xb7Var = i78Var.y0;
        if (xb7Var == null || (e = xb7Var.e(dc7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        xb7 xb7Var2 = i78Var.y0;
        pd2Var.O3(dc7Var, xb7Var2, xb7Var2 != null, z, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        lb7 lb7Var = this.h.I0;
        vb2 vb2Var = vb2.P[i];
        boolean b = vb2Var.b();
        Context context = this.c;
        if (!b) {
            ib7 ib7Var = new ib7(this, context, t9f.w0, lb7Var);
            ib7Var.l6 = true;
            return new mg9(ib7Var);
        }
        pm1 z = pm1.z(context, vb2Var, false, lb7Var);
        xn0 xn0Var = new xn0(this.d, z, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        textPaint.setColor(-1);
        z.setPaintsOverride(new cl2(this, textPaint, xn0Var));
        return new mg9(z);
    }
}
