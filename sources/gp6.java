// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gp6 implements kv4 {
    public final /* synthetic */ ip6 a;

    public gp6(ip6 ip6Var) {
        this.a = ip6Var;
    }

    @Override // kv4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ip6 ip6Var = this.a;
        ip6Var.getClass();
        entry.getClass();
        return new fp6(entry, ip6Var);
    }
}
