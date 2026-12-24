// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h2a implements nw7 {
    public final i2a a;
    public final d3c b;

    public h2a(i2a i2aVar, d3c d3cVar) {
        this.a = i2aVar;
        this.b = d3cVar;
    }

    @Override // nw7
    public final Layout a() {
        c3c c3cVar = this.b.b;
        if (c3cVar == null) {
            return null;
        }
        return c3cVar.a();
    }

    @Override // nw7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // nw7
    public final View f() {
        return null;
    }

    @Override // nw7
    public final String g() {
        return this.a.P;
    }
}
