// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ui1 extends xe9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wi1 f;

    public ui1(wi1 wi1Var, Activity activity, ewb ewbVar, int i) {
        this.f = wi1Var;
        this.c = activity;
        this.d = ewbVar;
        this.e = i;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        bi7 bi7Var = li7.s1(this.e).H3;
        if (bi7Var == null) {
            return 0;
        }
        return bi7Var.c.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        vi1 vi1Var = (vi1) zf9Var.a;
        hxb.h(jwb.d6, this.d, vi1Var);
        boolean z = i == this.f.e;
        vi1Var.s = z;
        vi1Var.w.f(z, true);
        vi1Var.invalidate();
        bi7 bi7Var = li7.s1(this.e).H3;
        if (bi7Var != null) {
            ArrayList arrayList = bi7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            vi1Var.a((ai7) arrayList.get(i));
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new vi1(this.f, this.c));
    }
}
