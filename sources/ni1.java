// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ni1 extends lc9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ pi1 f;

    public ni1(pi1 pi1Var, Activity activity, stb stbVar, int i) {
        this.f = pi1Var;
        this.c = activity;
        this.d = stbVar;
        this.e = i;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        rg7 rg7Var = ah7.s1(this.e).H3;
        if (rg7Var == null) {
            return 0;
        }
        return rg7Var.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        oi1 oi1Var = (oi1) pd9Var.a;
        uub.h(wtb.d6, this.d, oi1Var);
        boolean z = i == this.f.e;
        oi1Var.s = z;
        oi1Var.w.f(z, true);
        oi1Var.invalidate();
        rg7 rg7Var = ah7.s1(this.e).H3;
        if (rg7Var != null) {
            ArrayList arrayList = rg7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            oi1Var.a((qg7) arrayList.get(i));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new oi1(this.f, this.c));
    }
}
