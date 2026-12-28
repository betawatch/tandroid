// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class da7 extends jf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ tn0 d;
    public final /* synthetic */ p20 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ q58 h;

    public da7(q58 q58Var, Context context, tn0 tn0Var, p20 p20Var, boolean z) {
        this.h = q58Var;
        this.c = context;
        this.d = tn0Var;
        this.e = p20Var;
        this.f = z;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // of9
    public final int d(int i) {
        return ub2.c((xa7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        oa7 e;
        q58 q58Var = this.h;
        ArrayList arrayList = q58Var.x0;
        xa7 xa7Var = (xa7) arrayList.get((arrayList.size() - 1) - i);
        View view = kg9Var.a;
        if (!(view instanceof od2)) {
            if (view instanceof om1) {
                ((om1) view).setMessageObject(xa7Var);
                return;
            }
            return;
        }
        od2 od2Var = (od2) view;
        ra7 ra7Var = q58Var.y0;
        if (ra7Var == null || (e = ra7Var.e(xa7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        ra7 ra7Var2 = q58Var.y0;
        od2Var.M3(xa7Var, ra7Var2, ra7Var2 != null, z, false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        fa7 fa7Var = this.h.I0;
        ub2 ub2Var = ub2.P[i];
        boolean b = ub2Var.b();
        Context context = this.c;
        if (!b) {
            ca7 ca7Var = new ca7(this, context, b6f.w0, fa7Var);
            ca7Var.l6 = true;
            return new ue9(ca7Var);
        }
        om1 z = om1.z(context, ub2Var, false, fa7Var);
        xn0 xn0Var = new xn0(this.d, z, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        textPaint.setColor(-1);
        z.setPaintsOverride(new bl2(this, textPaint, xn0Var));
        return new ue9(z);
    }
}
