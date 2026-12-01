// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class did implements gv7 {
    public static final /* synthetic */ did b = new did(0);
    public static final /* synthetic */ did c = new did(1);
    public static final /* synthetic */ did d = new did(2);
    public static final /* synthetic */ did e = new did(3);
    public static final /* synthetic */ did f = new did(4);
    public static final /* synthetic */ did g = new did(5);
    public static final /* synthetic */ did h = new did(6);
    public static final /* synthetic */ did i = new did(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ did(byte b2) {
        this.a = b2;
    }

    @Override // u44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hv7 hv7Var = (hv7) obj2;
                hv7Var.a(jid.f, entry.getKey());
                hv7Var.a(jid.g, entry.getValue());
                return;
            case 1:
                throw new x44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hv7 hv7Var2 = (hv7) obj2;
                hv7Var2.a(zid.f, entry2.getKey());
                hv7Var2.a(zid.g, entry2.getValue());
                return;
            case 3:
                throw new x44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hv7 hv7Var3 = (hv7) obj2;
                hv7Var3.a(zsd.f, entry3.getKey());
                hv7Var3.a(zsd.g, entry3.getValue());
                return;
            case 5:
                throw new x44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hv7 hv7Var4 = (hv7) obj2;
                hv7Var4.a(dvd.f, entry4.getKey());
                hv7Var4.a(dvd.g, entry4.getValue());
                return;
            default:
                throw new x44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
