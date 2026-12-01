// default package

import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class eid implements hv7 {
    public static final /* synthetic */ eid b = new eid(0);
    public static final /* synthetic */ eid c = new eid(1);
    public static final /* synthetic */ eid d = new eid(2);
    public static final /* synthetic */ eid e = new eid(3);
    public static final /* synthetic */ eid f = new eid(4);
    public static final /* synthetic */ eid g = new eid(5);
    public static final /* synthetic */ eid h = new eid(6);
    public static final /* synthetic */ eid i = new eid(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ eid(byte b2) {
        this.a = b2;
    }

    @Override // t44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                iv7 iv7Var = (iv7) obj2;
                iv7Var.a(kid.f, entry.getKey());
                iv7Var.a(kid.g, entry.getValue());
                return;
            case 1:
                throw new w44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                iv7 iv7Var2 = (iv7) obj2;
                iv7Var2.a(ajd.f, entry2.getKey());
                iv7Var2.a(ajd.g, entry2.getValue());
                return;
            case 3:
                throw new w44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                iv7 iv7Var3 = (iv7) obj2;
                iv7Var3.a(atd.f, entry3.getKey());
                iv7Var3.a(atd.g, entry3.getValue());
                return;
            case 5:
                throw new w44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                iv7 iv7Var4 = (iv7) obj2;
                iv7Var4.a(evd.f, entry4.getKey());
                iv7Var4.a(evd.g, entry4.getValue());
                return;
            default:
                throw new w44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
