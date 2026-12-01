// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class np9 implements em7 {
    public final op9 a;
    public final vnb b;

    public np9(op9 op9Var, vnb vnbVar) {
        this.a = op9Var;
        this.b = vnbVar;
    }

    @Override // em7
    public final Layout a() {
        unb unbVar = this.b.b;
        if (unbVar == null) {
            return null;
        }
        return unbVar.a();
    }

    @Override // em7
    public final boolean e() {
        return this.a.N;
    }

    @Override // em7
    public final View f() {
        return null;
    }

    @Override // em7
    public final String g() {
        return this.a.M;
    }
}
