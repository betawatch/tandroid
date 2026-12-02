// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
