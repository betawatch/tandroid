// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eq9 implements tm7 {
    public final fq9 a;
    public final oob b;

    public eq9(fq9 fq9Var, oob oobVar) {
        this.a = fq9Var;
        this.b = oobVar;
    }

    @Override // tm7
    public final Layout a() {
        nob nobVar = this.b.b;
        if (nobVar == null) {
            return null;
        }
        return nobVar.a();
    }

    @Override // tm7
    public final boolean e() {
        return this.a.N;
    }

    @Override // tm7
    public final View f() {
        return null;
    }

    @Override // tm7
    public final String g() {
        return this.a.M;
    }
}
