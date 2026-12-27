// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a2a implements jw7 {
    public final b2a a;
    public final imd b;

    public a2a(b2a b2aVar, imd imdVar) {
        this.a = b2aVar;
        this.b = imdVar;
    }

    @Override // jw7
    public final Layout a() {
        hmd hmdVar = this.b.b;
        if (hmdVar == null) {
            return null;
        }
        return hmdVar.a();
    }

    @Override // jw7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // jw7
    public final View f() {
        return null;
    }

    @Override // jw7
    public final String g() {
        return this.a.P;
    }
}
