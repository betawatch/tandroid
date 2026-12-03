// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fq9 implements um7 {
    public final gq9 a;
    public final pob b;

    public fq9(gq9 gq9Var, pob pobVar) {
        this.a = gq9Var;
        this.b = pobVar;
    }

    @Override // um7
    public final Layout a() {
        oob oobVar = this.b.b;
        if (oobVar == null) {
            return null;
        }
        return oobVar.a();
    }

    @Override // um7
    public final boolean e() {
        return this.a.N;
    }

    @Override // um7
    public final View f() {
        return null;
    }

    @Override // um7
    public final String g() {
        return this.a.M;
    }
}
