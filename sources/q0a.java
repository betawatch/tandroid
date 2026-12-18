// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q0a implements cv7 {
    public final r0a a;
    public final c1c b;

    public q0a(r0a r0aVar, c1c c1cVar) {
        this.a = r0aVar;
        this.b = c1cVar;
    }

    @Override // cv7
    public final Layout a() {
        b1c b1cVar = this.b.b;
        if (b1cVar == null) {
            return null;
        }
        return b1cVar.a();
    }

    @Override // cv7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // cv7
    public final View f() {
        return null;
    }

    @Override // cv7
    public final String g() {
        return this.a.P;
    }
}
