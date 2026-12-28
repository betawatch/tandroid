// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ts9 implements fp7 {
    public final us9 a;
    public final aee b;

    public ts9(us9 us9Var, aee aeeVar) {
        this.a = us9Var;
        this.b = aeeVar;
    }

    @Override // fp7
    public final Layout a() {
        zde zdeVar = this.b.b;
        if (zdeVar == null) {
            return null;
        }
        return zdeVar.a();
    }

    @Override // fp7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // fp7
    public final View f() {
        return null;
    }

    @Override // fp7
    public final String g() {
        return this.a.P;
    }
}
