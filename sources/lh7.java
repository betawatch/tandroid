// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lh7 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ to0 d;
    public final /* synthetic */ g30 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pd8 h;

    public lh7(pd8 pd8Var, Context context, to0 to0Var, g30 g30Var, boolean z) {
        this.h = pd8Var;
        this.c = context;
        this.d = to0Var;
        this.e = g30Var;
        this.f = z;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // zo9
    public final int d(int i) {
        return fe2.c((fi7) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        xh7 e;
        pd8 pd8Var = this.h;
        ArrayList arrayList = pd8Var.x0;
        fi7 fi7Var = (fi7) arrayList.get((arrayList.size() - 1) - i);
        View view = vp9Var.a;
        if (!(view instanceof eg2)) {
            if (view instanceof fo1) {
                ((fo1) view).setMessageObject(fi7Var);
                return;
            }
            return;
        }
        eg2 eg2Var = (eg2) view;
        ai7 ai7Var = pd8Var.y0;
        if (ai7Var == null || (e = ai7Var.e(fi7Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        ai7 ai7Var2 = pd8Var.y0;
        eg2Var.L3(fi7Var, ai7Var2, ai7Var2 != null, z, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        nh7 nh7Var = this.h.I0;
        fe2 fe2Var = fe2.P[i];
        boolean b = fe2Var.b();
        Context context = this.c;
        if (!b) {
            kh7 kh7Var = new kh7(this, context, hwc.w0, nh7Var);
            kh7Var.l6 = true;
            return new eo9(kh7Var);
        }
        fo1 z = fo1.z(context, fe2Var, false, nh7Var);
        xo0 xo0Var = new xo0(this.d, z, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        textPaint.setColor(-1);
        z.setPaintsOverride(new b73(this, textPaint, xo0Var));
        return new eo9(z);
    }
}
