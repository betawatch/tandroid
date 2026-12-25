// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ezd implements k68 {
    public static final /* synthetic */ ezd b = new ezd(0);
    public static final /* synthetic */ ezd c = new ezd(1);
    public static final /* synthetic */ ezd d = new ezd(2);
    public static final /* synthetic */ ezd e = new ezd(3);
    public static final /* synthetic */ ezd f = new ezd(4);
    public static final /* synthetic */ ezd g = new ezd(5);
    public static final /* synthetic */ ezd h = new ezd(6);
    public static final /* synthetic */ ezd i = new ezd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ ezd(byte b2) {
        this.a = b2;
    }

    @Override // la4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                l68 l68Var = (l68) obj2;
                l68Var.a(kzd.f, entry.getKey());
                l68Var.a(kzd.g, entry.getValue());
                return;
            case 1:
                throw new qa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                l68 l68Var2 = (l68) obj2;
                l68Var2.a(a0e.f, entry2.getKey());
                l68Var2.a(a0e.g, entry2.getValue());
                return;
            case 3:
                throw new qa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                l68 l68Var3 = (l68) obj2;
                l68Var3.a(y9e.f, entry3.getKey());
                l68Var3.a(y9e.g, entry3.getValue());
                return;
            case 5:
                throw new qa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                l68 l68Var4 = (l68) obj2;
                l68Var4.a(cce.f, entry4.getKey());
                l68Var4.a(cce.g, entry4.getValue());
                return;
            default:
                throw new qa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
