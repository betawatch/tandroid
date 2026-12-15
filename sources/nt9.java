// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nt9 implements bp7 {
    public final ot9 a;
    public final osb b;

    public nt9(ot9 ot9Var, osb osbVar) {
        this.a = ot9Var;
        this.b = osbVar;
    }

    @Override // bp7
    public final Layout a() {
        nsb nsbVar = this.b.b;
        if (nsbVar == null) {
            return null;
        }
        return nsbVar.a();
    }

    @Override // bp7
    public final boolean e() {
        return this.a.N;
    }

    @Override // bp7
    public final View f() {
        return null;
    }

    @Override // bp7
    public final String g() {
        return this.a.M;
    }
}
