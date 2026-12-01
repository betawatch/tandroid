// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pp9 implements em7 {
    public final qp9 a;
    public final wnb b;

    public pp9(qp9 qp9Var, wnb wnbVar) {
        this.a = qp9Var;
        this.b = wnbVar;
    }

    @Override // em7
    public final Layout a() {
        vnb vnbVar = this.b.b;
        if (vnbVar == null) {
            return null;
        }
        return vnbVar.a();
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
