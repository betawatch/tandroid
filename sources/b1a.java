// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b1a implements vv7 {
    public final c1a a;
    public final zkd b;

    public b1a(c1a c1aVar, zkd zkdVar) {
        this.a = c1aVar;
        this.b = zkdVar;
    }

    @Override // vv7
    public final Layout a() {
        ykd ykdVar = this.b.b;
        if (ykdVar == null) {
            return null;
        }
        return ykdVar.a();
    }

    @Override // vv7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // vv7
    public final View f() {
        return null;
    }

    @Override // vv7
    public final String g() {
        return this.a.P;
    }
}
