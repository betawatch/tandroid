// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nnd implements gz7 {
    public static final /* synthetic */ nnd b = new nnd(0);
    public static final /* synthetic */ nnd c = new nnd(1);
    public static final /* synthetic */ nnd d = new nnd(2);
    public static final /* synthetic */ nnd e = new nnd(3);
    public static final /* synthetic */ nnd f = new nnd(4);
    public static final /* synthetic */ nnd g = new nnd(5);
    public static final /* synthetic */ nnd h = new nnd(6);
    public static final /* synthetic */ nnd i = new nnd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ nnd(byte b2) {
        this.a = b2;
    }

    @Override // m64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hz7 hz7Var = (hz7) obj2;
                hz7Var.a(tnd.f, entry.getKey());
                hz7Var.a(tnd.g, entry.getValue());
                return;
            case 1:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hz7 hz7Var2 = (hz7) obj2;
                hz7Var2.a(jod.f, entry2.getKey());
                hz7Var2.a(jod.g, entry2.getValue());
                return;
            case 3:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hz7 hz7Var3 = (hz7) obj2;
                hz7Var3.a(jyd.f, entry3.getKey());
                hz7Var3.a(jyd.g, entry3.getValue());
                return;
            case 5:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hz7 hz7Var4 = (hz7) obj2;
                hz7Var4.a(n0e.f, entry4.getKey());
                hz7Var4.a(n0e.g, entry4.getValue());
                return;
            default:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
