// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nq6 implements pv4 {
    public final /* synthetic */ pq6 a;

    public nq6(pq6 pq6Var) {
        this.a = pq6Var;
    }

    @Override // pv4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        pq6 pq6Var = this.a;
        pq6Var.getClass();
        entry.getClass();
        return new mq6(entry, pq6Var);
    }
}
