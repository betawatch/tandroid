// default package

import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ns6 implements kw4 {
    public final /* synthetic */ ps6 a;

    public ns6(ps6 ps6Var) {
        this.a = ps6Var;
    }

    @Override // kw4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ps6 ps6Var = this.a;
        ps6Var.getClass();
        entry.getClass();
        return new ms6(entry, ps6Var);
    }
}
