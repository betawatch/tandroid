// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cjd implements wv7 {
    public static final /* synthetic */ cjd b = new cjd(0);
    public static final /* synthetic */ cjd c = new cjd(1);
    public static final /* synthetic */ cjd d = new cjd(2);
    public static final /* synthetic */ cjd e = new cjd(3);
    public static final /* synthetic */ cjd f = new cjd(4);
    public static final /* synthetic */ cjd g = new cjd(5);
    public static final /* synthetic */ cjd h = new cjd(6);
    public static final /* synthetic */ cjd i = new cjd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ cjd(byte b2) {
        this.a = b2;
    }

    @Override // o54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                xv7 xv7Var = (xv7) obj2;
                xv7Var.a(ijd.f, entry.getKey());
                xv7Var.a(ijd.g, entry.getValue());
                return;
            case 1:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                xv7 xv7Var2 = (xv7) obj2;
                xv7Var2.a(yjd.f, entry2.getKey());
                xv7Var2.a(yjd.g, entry2.getValue());
                return;
            case 3:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                xv7 xv7Var3 = (xv7) obj2;
                xv7Var3.a(ytd.f, entry3.getKey());
                xv7Var3.a(ytd.g, entry3.getValue());
                return;
            case 5:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                xv7 xv7Var4 = (xv7) obj2;
                xv7Var4.a(cwd.f, entry4.getKey());
                xv7Var4.a(cwd.g, entry4.getValue());
                return;
            default:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
