// default package

import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
