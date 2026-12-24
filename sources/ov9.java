// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ov9 implements jq7 {
    public final pv9 a;
    public final hvb b;

    public ov9(pv9 pv9Var, hvb hvbVar) {
        this.a = pv9Var;
        this.b = hvbVar;
    }

    @Override // jq7
    public final Layout a() {
        gvb gvbVar = this.b.b;
        if (gvbVar == null) {
            return null;
        }
        return gvbVar.a();
    }

    @Override // jq7
    public final boolean e() {
        return this.a.N;
    }

    @Override // jq7
    public final View f() {
        return null;
    }

    @Override // jq7
    public final String g() {
        return this.a.M;
    }
}
