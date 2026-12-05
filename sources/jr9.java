// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jr9 implements fn7 {
    public final kr9 a;
    public final cqb b;

    public jr9(kr9 kr9Var, cqb cqbVar) {
        this.a = kr9Var;
        this.b = cqbVar;
    }

    @Override // fn7
    public final Layout a() {
        bqb bqbVar = this.b.b;
        if (bqbVar == null) {
            return null;
        }
        return bqbVar.a();
    }

    @Override // fn7
    public final boolean e() {
        return this.a.N;
    }

    @Override // fn7
    public final View f() {
        return null;
    }

    @Override // fn7
    public final String g() {
        return this.a.M;
    }
}
