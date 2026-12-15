// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class da7 extends zf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cn0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ f58 h;

    public da7(f58 f58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = f58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // fg9
    public final int d(int i) {
        return bc2.c((xa7) this.h.u0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        pa7 d;
        f58 f58Var = this.h;
        ArrayList arrayList = f58Var.u0;
        xa7 xa7Var = (xa7) arrayList.get((arrayList.size() - 1) - i);
        View view = bh9Var.a;
        if (!(view instanceof yd2)) {
            if (view instanceof lm1) {
                ((lm1) view).setMessageObject(xa7Var);
                return;
            }
            return;
        }
        yd2 yd2Var = (yd2) view;
        sa7 sa7Var = f58Var.v0;
        if (sa7Var == null || (d = sa7Var.d(xa7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        sa7 sa7Var2 = f58Var.v0;
        yd2Var.A3(xa7Var, sa7Var2, sa7Var2 != null, z, false, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        fa7 fa7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (!b) {
            ca7 ca7Var = new ca7(this, context, wkc.t0, fa7Var);
            ca7Var.i6 = true;
            return new kf9(ca7Var);
        }
        lm1 D = lm1.D(context, bc2Var, false, fa7Var);
        gn0 gn0Var = new gn0(this.d, D, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        textPaint.setColor(-1);
        D.setPaintsOverride(new jp3(this, textPaint, gn0Var, false, (byte) 20));
        return new kf9(D);
    }
}
