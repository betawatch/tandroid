// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lnd implements fz7 {
    public static final /* synthetic */ lnd b = new lnd(0);
    public static final /* synthetic */ lnd c = new lnd(1);
    public static final /* synthetic */ lnd d = new lnd(2);
    public static final /* synthetic */ lnd e = new lnd(3);
    public static final /* synthetic */ lnd f = new lnd(4);
    public static final /* synthetic */ lnd g = new lnd(5);
    public static final /* synthetic */ lnd h = new lnd(6);
    public static final /* synthetic */ lnd i = new lnd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ lnd(byte b2) {
        this.a = b2;
    }

    @Override // l64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                gz7 gz7Var = (gz7) obj2;
                gz7Var.a(rnd.f, entry.getKey());
                gz7Var.a(rnd.g, entry.getValue());
                return;
            case 1:
                throw new o64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                gz7 gz7Var2 = (gz7) obj2;
                gz7Var2.a(hod.f, entry2.getKey());
                gz7Var2.a(hod.g, entry2.getValue());
                return;
            case 3:
                throw new o64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                gz7 gz7Var3 = (gz7) obj2;
                gz7Var3.a(hyd.f, entry3.getKey());
                gz7Var3.a(hyd.g, entry3.getValue());
                return;
            case 5:
                throw new o64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                gz7 gz7Var4 = (gz7) obj2;
                gz7Var4.a(l0e.f, entry4.getKey());
                gz7Var4.a(l0e.g, entry4.getValue());
                return;
            default:
                throw new o64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
