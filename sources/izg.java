// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class izg extends a43 {
    public final do7 b;

    public izg(do7 do7Var) {
        super((byte) 4);
        this.b = do7Var;
    }

    @Override // a43
    public final Object a(Object obj) {
        dt5 dt5Var = (dt5) obj;
        Context b = this.b.b();
        w75.b.getClass();
        return new fih(dt5Var, p85.a(b) >= 204700000 ? new qpf(b, dt5Var) : new i51(b, dt5Var), gbi.c());
    }
}
