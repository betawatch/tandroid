// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fx6 implements h05 {
    public final /* synthetic */ hx6 a;

    public fx6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override // h05
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        hx6 hx6Var = this.a;
        hx6Var.getClass();
        entry.getClass();
        return new ex6(entry, hx6Var);
    }
}
