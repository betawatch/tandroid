// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ul6 implements bt4 {
    public final /* synthetic */ wl6 a;

    public ul6(wl6 wl6Var) {
        this.a = wl6Var;
    }

    @Override // bt4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        wl6 wl6Var = this.a;
        wl6Var.getClass();
        entry.getClass();
        return new tl6(entry, wl6Var);
    }
}
