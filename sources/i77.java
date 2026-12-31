// default package

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i77 extends qb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nn0 d;
    public final /* synthetic */ k20 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ y28 h;

    public i77(y28 y28Var, Context context, nn0 nn0Var, k20 k20Var, boolean z) {
        this.h = y28Var;
        this.c = context;
        this.d = nn0Var;
        this.e = k20Var;
        this.f = z;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        return this.h.x0.size();
    }

    @Override // vb9
    public final int d(int i) {
        return na2.c((z77) this.h.x0.get((r1.size() - 1) - i)).ordinal();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        r77 e;
        y28 y28Var = this.h;
        ArrayList arrayList = y28Var.x0;
        z77 z77Var = (z77) arrayList.get((arrayList.size() - 1) - i);
        View view = rc9Var.a;
        if (!(view instanceof hc2)) {
            if (view instanceof wl1) {
                ((wl1) view).setMessageObject(z77Var);
                return;
            }
            return;
        }
        hc2 hc2Var = (hc2) view;
        u77 u77Var = y28Var.y0;
        if (u77Var == null || (e = u77Var.e(z77Var)) == null) {
            z = false;
        } else {
            z = e.c != 0;
        }
        u77 u77Var2 = y28Var.y0;
        hc2Var.O3(z77Var, u77Var2, u77Var2 != null, z, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        j77 j77Var = this.h.I0;
        na2 na2Var = na2.P[i];
        boolean b = na2Var.b();
        Context context = this.c;
        if (!b) {
            h77 h77Var = new h77(this, context, zhf.w0, j77Var);
            h77Var.l6 = true;
            return new bb9(h77Var);
        }
        wl1 y = wl1.y(context, na2Var, false, j77Var);
        rn0 rn0Var = new rn0(this.d, y, 10, false);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(Math.max(16, oia.S0) - 2));
        textPaint.setColor(-1);
        y.setPaintsOverride(new c27((Object) this, (Object) textPaint, (Object) rn0Var, (byte) 2));
        return new bb9(y);
    }
}
