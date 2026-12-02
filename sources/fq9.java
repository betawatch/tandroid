// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
