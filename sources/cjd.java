// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class cjd implements xv7 {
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

    @Override // p54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var = (yv7) obj2;
                yv7Var.a(ijd.f, entry.getKey());
                yv7Var.a(ijd.g, entry.getValue());
                return;
            case 1:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                yv7 yv7Var2 = (yv7) obj2;
                yv7Var2.a(yjd.f, entry2.getKey());
                yv7Var2.a(yjd.g, entry2.getValue());
                return;
            case 3:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                yv7 yv7Var3 = (yv7) obj2;
                yv7Var3.a(ytd.f, entry3.getKey());
                yv7Var3.a(ytd.g, entry3.getValue());
                return;
            case 5:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                yv7 yv7Var4 = (yv7) obj2;
                yv7Var4.a(cwd.f, entry4.getKey());
                yv7Var4.a(cwd.g, entry4.getValue());
                return;
            default:
                throw new s54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
