// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lu9 implements kq7 {
    public final mu9 a;
    public final wge b;

    public lu9(mu9 mu9Var, wge wgeVar) {
        this.a = mu9Var;
        this.b = wgeVar;
    }

    @Override // kq7
    public final Layout a() {
        vge vgeVar = this.b.b;
        if (vgeVar == null) {
            return null;
        }
        return vgeVar.a();
    }

    @Override // kq7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // kq7
    public final View f() {
        return null;
    }

    @Override // kq7
    public final String g() {
        return this.a.P;
    }
}
