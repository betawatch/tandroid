// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class skd implements gx7 {
    public static final /* synthetic */ skd b = new skd(0);
    public static final /* synthetic */ skd c = new skd(1);
    public static final /* synthetic */ skd d = new skd(2);
    public static final /* synthetic */ skd e = new skd(3);
    public static final /* synthetic */ skd f = new skd(4);
    public static final /* synthetic */ skd g = new skd(5);
    public static final /* synthetic */ skd h = new skd(6);
    public static final /* synthetic */ skd i = new skd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ skd(byte b2) {
        this.a = b2;
    }

    @Override // p54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                hx7 hx7Var = (hx7) obj2;
                hx7Var.a(ykd.f, entry.getKey());
                hx7Var.a(ykd.g, entry.getValue());
                return;
            case 1:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                hx7 hx7Var2 = (hx7) obj2;
                hx7Var2.a(old.f, entry2.getKey());
                hx7Var2.a(old.g, entry2.getValue());
                return;
            case 3:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                hx7 hx7Var3 = (hx7) obj2;
                hx7Var3.a(ovd.f, entry3.getKey());
                hx7Var3.a(ovd.g, entry3.getValue());
                return;
            case 5:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                hx7 hx7Var4 = (hx7) obj2;
                hx7Var4.a(sxd.f, entry4.getKey());
                hx7Var4.a(sxd.g, entry4.getValue());
                return;
            default:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
