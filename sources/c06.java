// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c06 extends dbc {
    public final /* synthetic */ nv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(Iterator it, nv4 nv4Var) {
        super(it);
        this.b = nv4Var;
    }

    @Override // dbc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
