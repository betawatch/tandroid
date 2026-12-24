// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
