// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ujf implements t68 {
    public static final /* synthetic */ ujf b = new ujf(0);
    public static final /* synthetic */ ujf c = new ujf(1);
    public static final /* synthetic */ ujf d = new ujf(2);
    public static final /* synthetic */ ujf e = new ujf(3);
    public static final /* synthetic */ ujf f = new ujf(4);
    public static final /* synthetic */ ujf g = new ujf(5);
    public static final /* synthetic */ ujf h = new ujf(6);
    public static final /* synthetic */ ujf i = new ujf(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ ujf(byte b2) {
        this.a = b2;
    }

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                u68 u68Var = (u68) obj2;
                u68Var.a(akf.f, entry.getKey());
                u68Var.a(akf.g, entry.getValue());
                return;
            case 1:
                throw new ma4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                u68 u68Var2 = (u68) obj2;
                u68Var2.a(qkf.f, entry2.getKey());
                u68Var2.a(qkf.g, entry2.getValue());
                return;
            case 3:
                throw new ma4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                u68 u68Var3 = (u68) obj2;
                u68Var3.a(ouf.f, entry3.getKey());
                u68Var3.a(ouf.g, entry3.getValue());
                return;
            case 5:
                throw new ma4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                u68 u68Var4 = (u68) obj2;
                u68Var4.a(swf.f, entry4.getKey());
                u68Var4.a(swf.g, entry4.getValue());
                return;
            default:
                throw new ma4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
