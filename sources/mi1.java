// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mi1 extends lc9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ oi1 f;

    public mi1(oi1 oi1Var, Activity activity, stb stbVar, int i) {
        this.f = oi1Var;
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
        qg7 qg7Var = zg7.s1(this.e).F3;
        if (qg7Var == null) {
            return 0;
        }
        return qg7Var.c.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ni1 ni1Var = (ni1) pd9Var.a;
        vub.h(xtb.d6, this.d, ni1Var);
        boolean z = i == this.f.e;
        ni1Var.s = z;
        ni1Var.w.f(z, true);
        ni1Var.invalidate();
        qg7 qg7Var = zg7.s1(this.e).F3;
        if (qg7Var != null) {
            ArrayList arrayList = qg7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            ni1Var.a((pg7) arrayList.get(i));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new ni1(this.f, this.c));
    }
}
