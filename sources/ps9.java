// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ps9 implements so7 {
    public final qs9 a;
    public final grb b;

    public ps9(qs9 qs9Var, grb grbVar) {
        this.a = qs9Var;
        this.b = grbVar;
    }

    @Override // so7
    public final Layout a() {
        frb frbVar = this.b.b;
        if (frbVar == null) {
            return null;
        }
        return frbVar.a();
    }

    @Override // so7
    public final boolean e() {
        return this.a.N;
    }

    @Override // so7
    public final View f() {
        return null;
    }

    @Override // so7
    public final String g() {
        return this.a.M;
    }
}
