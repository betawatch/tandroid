// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tt9 implements hp7 {
    public final ut9 a;
    public final btb b;

    public tt9(ut9 ut9Var, btb btbVar) {
        this.a = ut9Var;
        this.b = btbVar;
    }

    @Override // hp7
    public final Layout a() {
        atb atbVar = this.b.b;
        if (atbVar == null) {
            return null;
        }
        return atbVar.a();
    }

    @Override // hp7
    public final boolean e() {
        return this.a.N;
    }

    @Override // hp7
    public final View f() {
        return null;
    }

    @Override // hp7
    public final String g() {
        return this.a.M;
    }
}
