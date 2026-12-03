// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
