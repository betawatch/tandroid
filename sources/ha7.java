// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ha7 extends dg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cn0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ j58 h;

    public ha7(j58 j58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = j58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // jg9
    public final int d(int i) {
        return bc2.c((bb7) this.h.u0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        ta7 d;
        j58 j58Var = this.h;
        ArrayList arrayList = j58Var.u0;
        bb7 bb7Var = (bb7) arrayList.get((arrayList.size() - 1) - i);
        View view = fh9Var.a;
        if (!(view instanceof yd2)) {
            if (view instanceof lm1) {
                ((lm1) view).setMessageObject(bb7Var);
                return;
            }
            return;
        }
        yd2 yd2Var = (yd2) view;
        wa7 wa7Var = j58Var.v0;
        if (wa7Var == null || (d = wa7Var.d(bb7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        wa7 wa7Var2 = j58Var.v0;
        yd2Var.B3(bb7Var, wa7Var2, wa7Var2 != null, z, false, false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ja7 ja7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (!b) {
            ga7 ga7Var = new ga7(this, context, glc.t0, ja7Var);
            ga7Var.i6 = true;
            return new of9(ga7Var);
        }
        lm1 D = lm1.D(context, bc2Var, false, ja7Var);
        gn0 gn0Var = new gn0(this.d, D, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        textPaint.setColor(-1);
        D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
        return new of9(D);
    }
}
