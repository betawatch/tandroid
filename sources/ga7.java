// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ga7 extends cg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cn0 d;
    public final /* synthetic */ v10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ i58 h;

    public ga7(i58 i58Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = i58Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // ig9
    public final int d(int i) {
        return bc2.c((ab7) this.h.u0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        sa7 d;
        i58 i58Var = this.h;
        ArrayList arrayList = i58Var.u0;
        ab7 ab7Var = (ab7) arrayList.get((arrayList.size() - 1) - i);
        View view = eh9Var.a;
        if (!(view instanceof yd2)) {
            if (view instanceof lm1) {
                ((lm1) view).setMessageObject(ab7Var);
                return;
            }
            return;
        }
        yd2 yd2Var = (yd2) view;
        va7 va7Var = i58Var.v0;
        if (va7Var == null || (d = va7Var.d(ab7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        va7 va7Var2 = i58Var.v0;
        yd2Var.B3(ab7Var, va7Var2, va7Var2 != null, z, false, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ia7 ia7Var = this.h.F0;
        bc2 bc2Var = bc2.M[i];
        boolean b = bc2Var.b();
        Context context = this.c;
        if (!b) {
            fa7 fa7Var = new fa7(this, context, dlc.t0, ia7Var);
            fa7Var.i6 = true;
            return new nf9(fa7Var);
        }
        lm1 D = lm1.D(context, bc2Var, false, ia7Var);
        gn0 gn0Var = new gn0(this.d, D, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        textPaint.setColor(-1);
        D.setPaintsOverride(new lp3(this, textPaint, gn0Var, false, (byte) 20));
        return new nf9(D);
    }
}
