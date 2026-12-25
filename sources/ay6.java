// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ay6 implements k15 {
    public final /* synthetic */ cy6 a;

    public ay6(cy6 cy6Var) {
        this.a = cy6Var;
    }

    @Override // k15
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        cy6 cy6Var = this.a;
        cy6Var.getClass();
        entry.getClass();
        return new zx6(entry, cy6Var);
    }
}
