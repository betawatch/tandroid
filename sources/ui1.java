// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ui1 extends ai9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wi1 f;

    public ui1(wi1 wi1Var, Activity activity, k0c k0cVar, int i) {
        this.f = wi1Var;
        this.c = activity;
        this.d = k0cVar;
        this.e = i;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        gk7 gk7Var = pk7.u1(this.e).H3;
        if (gk7Var == null) {
            return 0;
        }
        return gk7Var.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        vi1 vi1Var = (vi1) cj9Var.a;
        r1c.h(p0c.X5, this.d, vi1Var);
        boolean z = i == this.f.e;
        vi1Var.s = z;
        vi1Var.w.g(z, true);
        vi1Var.invalidate();
        gk7 gk7Var = pk7.u1(this.e).H3;
        if (gk7Var != null) {
            ArrayList arrayList = gk7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            vi1Var.a((fk7) arrayList.get(i));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new lh9(new vi1(this.f, this.c));
    }
}
