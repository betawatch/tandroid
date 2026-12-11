// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class is9 implements fo7 {
    public final js9 a;
    public final crb b;

    public is9(js9 js9Var, crb crbVar) {
        this.a = js9Var;
        this.b = crbVar;
    }

    @Override // fo7
    public final Layout a() {
        brb brbVar = this.b.b;
        if (brbVar == null) {
            return null;
        }
        return brbVar.a();
    }

    @Override // fo7
    public final boolean e() {
        return this.a.N;
    }

    @Override // fo7
    public final View f() {
        return null;
    }

    @Override // fo7
    public final String g() {
        return this.a.M;
    }
}
