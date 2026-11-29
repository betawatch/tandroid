// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ufd implements et7 {
    public static final /* synthetic */ ufd b = new ufd(0);
    public static final /* synthetic */ ufd c = new ufd(1);
    public static final /* synthetic */ ufd d = new ufd(2);
    public static final /* synthetic */ ufd e = new ufd(3);
    public static final /* synthetic */ ufd f = new ufd(4);
    public static final /* synthetic */ ufd g = new ufd(5);
    public static final /* synthetic */ ufd h = new ufd(6);
    public static final /* synthetic */ ufd i = new ufd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ ufd(byte b2) {
        this.a = b2;
    }

    @Override // q44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ft7 ft7Var = (ft7) obj2;
                ft7Var.a(agd.f, entry.getKey());
                ft7Var.a(agd.g, entry.getValue());
                return;
            case 1:
                throw new t44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ft7 ft7Var2 = (ft7) obj2;
                ft7Var2.a(qgd.f, entry2.getKey());
                ft7Var2.a(qgd.g, entry2.getValue());
                return;
            case 3:
                throw new t44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ft7 ft7Var3 = (ft7) obj2;
                ft7Var3.a(pqd.f, entry3.getKey());
                ft7Var3.a(pqd.g, entry3.getValue());
                return;
            case 5:
                throw new t44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ft7 ft7Var4 = (ft7) obj2;
                ft7Var4.a(tsd.f, entry4.getKey());
                ft7Var4.a(tsd.g, entry4.getValue());
                return;
            default:
                throw new t44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
