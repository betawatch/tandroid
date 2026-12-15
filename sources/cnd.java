// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cnd implements cz7 {
    public static final /* synthetic */ cnd b = new cnd(0);
    public static final /* synthetic */ cnd c = new cnd(1);
    public static final /* synthetic */ cnd d = new cnd(2);
    public static final /* synthetic */ cnd e = new cnd(3);
    public static final /* synthetic */ cnd f = new cnd(4);
    public static final /* synthetic */ cnd g = new cnd(5);
    public static final /* synthetic */ cnd h = new cnd(6);
    public static final /* synthetic */ cnd i = new cnd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ cnd(byte b2) {
        this.a = b2;
    }

    @Override // j64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                dz7 dz7Var = (dz7) obj2;
                dz7Var.a(ind.f, entry.getKey());
                dz7Var.a(ind.g, entry.getValue());
                return;
            case 1:
                throw new m64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                dz7 dz7Var2 = (dz7) obj2;
                dz7Var2.a(ynd.f, entry2.getKey());
                dz7Var2.a(ynd.g, entry2.getValue());
                return;
            case 3:
                throw new m64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                dz7 dz7Var3 = (dz7) obj2;
                dz7Var3.a(xxd.f, entry3.getKey());
                dz7Var3.a(xxd.g, entry3.getValue());
                return;
            case 5:
                throw new m64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                dz7 dz7Var4 = (dz7) obj2;
                dz7Var4.a(b0e.f, entry4.getKey());
                dz7Var4.a(b0e.g, entry4.getValue());
                return;
            default:
                throw new m64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
