// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class py6 implements m15 {
    public final /* synthetic */ ry6 a;

    public py6(ry6 ry6Var) {
        this.a = ry6Var;
    }

    @Override // m15
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ry6 ry6Var = this.a;
        ry6Var.getClass();
        entry.getClass();
        return new oy6(entry, ry6Var);
    }
}
