// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rs6 implements hx4 {
    public final /* synthetic */ ts6 a;

    public rs6(ts6 ts6Var) {
        this.a = ts6Var;
    }

    @Override // hx4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ts6 ts6Var = this.a;
        ts6Var.getClass();
        entry.getClass();
        return new qs6(entry, ts6Var);
    }
}
