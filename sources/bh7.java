// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bh7 extends no9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ po0 d;
    public final /* synthetic */ e30 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ kd8 h;

    public bh7(kd8 kd8Var, Context context, po0 po0Var, e30 e30Var, boolean z) {
        this.h = kd8Var;
        this.c = context;
        this.d = po0Var;
        this.e = e30Var;
        this.f = z;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // to9
    public final int d(int i) {
        return xd2.c((vh7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        nh7 e;
        kd8 kd8Var = this.h;
        ArrayList arrayList = kd8Var.x0;
        vh7 vh7Var = (vh7) arrayList.get((arrayList.size() - 1) - i);
        View view = pp9Var.a;
        if (!(view instanceof wf2)) {
            if (view instanceof zn1) {
                ((zn1) view).setMessageObject(vh7Var);
                return;
            }
            return;
        }
        wf2 wf2Var = (wf2) view;
        qh7 qh7Var = kd8Var.y0;
        if (qh7Var == null || (e = qh7Var.e(vh7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        qh7 qh7Var2 = kd8Var.y0;
        wf2Var.M3(vh7Var, qh7Var2, qh7Var2 != null, z, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        dh7 dh7Var = this.h.I0;
        xd2 xd2Var = xd2.P[i];
        boolean b = xd2Var.b();
        Context context = this.c;
        if (!b) {
            ah7 ah7Var = new ah7(this, context, mfe.w0, dh7Var);
            ah7Var.l6 = true;
            return new yn9(ah7Var);
        }
        zn1 x = zn1.x(context, xd2Var, false, dh7Var);
        to0 to0Var = new to0(this.d, x, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        textPaint.setColor(-1);
        x.setPaintsOverride(new t63(this, textPaint, to0Var));
        return new yn9(x);
    }
}
