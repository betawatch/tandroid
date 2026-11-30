// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ko9 implements el7 {
    public final lo9 a;
    public final pmb b;

    public ko9(lo9 lo9Var, pmb pmbVar) {
        this.a = lo9Var;
        this.b = pmbVar;
    }

    @Override // el7
    public final Layout a() {
        omb ombVar = this.b.b;
        if (ombVar == null) {
            return null;
        }
        return ombVar.a();
    }

    @Override // el7
    public final boolean e() {
        return this.a.N;
    }

    @Override // el7
    public final View f() {
        return null;
    }

    @Override // el7
    public final String g() {
        return this.a.M;
    }
}
