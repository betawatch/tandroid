// default package

import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class djd implements xv7 {
    public static final /* synthetic */ djd b = new djd(0);
    public static final /* synthetic */ djd c = new djd(1);
    public static final /* synthetic */ djd d = new djd(2);
    public static final /* synthetic */ djd e = new djd(3);
    public static final /* synthetic */ djd f = new djd(4);
    public static final /* synthetic */ djd g = new djd(5);
    public static final /* synthetic */ djd h = new djd(6);
    public static final /* synthetic */ djd i = new djd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ djd(byte b2) {
        this.a = b2;
    }

    @Override // o54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var = (yv7) obj2;
                yv7Var.a(jjd.f, entry.getKey());
                yv7Var.a(jjd.g, entry.getValue());
                return;
            case 1:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                yv7 yv7Var2 = (yv7) obj2;
                yv7Var2.a(zjd.f, entry2.getKey());
                yv7Var2.a(zjd.g, entry2.getValue());
                return;
            case 3:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                yv7 yv7Var3 = (yv7) obj2;
                yv7Var3.a(ztd.f, entry3.getKey());
                yv7Var3.a(ztd.g, entry3.getValue());
                return;
            case 5:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                yv7 yv7Var4 = (yv7) obj2;
                yv7Var4.a(dwd.f, entry4.getKey());
                yv7Var4.a(dwd.g, entry4.getValue());
                return;
            default:
                throw new r54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
