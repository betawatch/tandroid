// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class to9 implements em7 {
    public final uo9 a;
    public final zpe b;

    public to9(uo9 uo9Var, zpe zpeVar) {
        this.a = uo9Var;
        this.b = zpeVar;
    }

    @Override // em7
    public final Layout a() {
        ype ypeVar = this.b.b;
        if (ypeVar == null) {
            return null;
        }
        return ypeVar.a();
    }

    @Override // em7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // em7
    public final View f() {
        return null;
    }

    @Override // em7
    public final String g() {
        return this.a.P;
    }
}
