// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class n0e implements y68 {
    public static final /* synthetic */ n0e b = new n0e(0);
    public static final /* synthetic */ n0e c = new n0e(1);
    public static final /* synthetic */ n0e d = new n0e(2);
    public static final /* synthetic */ n0e e = new n0e(3);
    public static final /* synthetic */ n0e f = new n0e(4);
    public static final /* synthetic */ n0e g = new n0e(5);
    public static final /* synthetic */ n0e h = new n0e(6);
    public static final /* synthetic */ n0e i = new n0e(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ n0e(byte b2) {
        this.a = b2;
    }

    @Override // na4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                z68 z68Var = (z68) obj2;
                z68Var.a(t0e.f, entry.getKey());
                z68Var.a(t0e.g, entry.getValue());
                return;
            case 1:
                throw new sa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                z68 z68Var2 = (z68) obj2;
                z68Var2.a(j1e.f, entry2.getKey());
                z68Var2.a(j1e.g, entry2.getValue());
                return;
            case 3:
                throw new sa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                z68 z68Var3 = (z68) obj2;
                z68Var3.a(gbe.f, entry3.getKey());
                z68Var3.a(gbe.g, entry3.getValue());
                return;
            case 5:
                throw new sa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                z68 z68Var4 = (z68) obj2;
                z68Var4.a(lde.f, entry4.getKey());
                z68Var4.a(lde.g, entry4.getValue());
                return;
            default:
                throw new sa4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
