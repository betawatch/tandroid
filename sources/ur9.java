// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ur9 implements ln7 {
    public final vr9 a;
    public final kqb b;

    public ur9(vr9 vr9Var, kqb kqbVar) {
        this.a = vr9Var;
        this.b = kqbVar;
    }

    @Override // ln7
    public final Layout a() {
        jqb jqbVar = this.b.b;
        if (jqbVar == null) {
            return null;
        }
        return jqbVar.a();
    }

    @Override // ln7
    public final boolean e() {
        return this.a.N;
    }

    @Override // ln7
    public final View f() {
        return null;
    }

    @Override // ln7
    public final String g() {
        return this.a.M;
    }
}
