// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ja7 extends fg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cn0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ l58 h;

    public ja7(l58 l58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = l58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // lg9
    public final int d(int i) {
        return bc2.c((db7) this.h.u0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        va7 d;
        l58 l58Var = this.h;
        ArrayList arrayList = l58Var.u0;
        db7 db7Var = (db7) arrayList.get((arrayList.size() - 1) - i);
        View view = hh9Var.a;
        if (!(view instanceof yd2)) {
            if (view instanceof lm1) {
                ((lm1) view).setMessageObject(db7Var);
                return;
            }
            return;
        }
        yd2 yd2Var = (yd2) view;
        ya7 ya7Var = l58Var.v0;
        if (ya7Var == null || (d = ya7Var.d(db7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        ya7 ya7Var2 = l58Var.v0;
        yd2Var.B3(db7Var, ya7Var2, ya7Var2 != null, z, false, false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        la7 la7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (!b) {
            ia7 ia7Var = new ia7(this, context, ilc.t0, la7Var);
            ia7Var.i6 = true;
            return new qf9(ia7Var);
        }
        lm1 D = lm1.D(context, bc2Var, false, la7Var);
        gn0 gn0Var = new gn0(this.d, D, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        textPaint.setColor(-1);
        D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
        return new qf9(D);
    }
}
