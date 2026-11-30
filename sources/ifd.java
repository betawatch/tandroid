// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ifd implements us7 {
    public static final /* synthetic */ ifd b = new ifd(0);
    public static final /* synthetic */ ifd c = new ifd(1);
    public static final /* synthetic */ ifd d = new ifd(2);
    public static final /* synthetic */ ifd e = new ifd(3);
    public static final /* synthetic */ ifd f = new ifd(4);
    public static final /* synthetic */ ifd g = new ifd(5);
    public static final /* synthetic */ ifd h = new ifd(6);
    public static final /* synthetic */ ifd i = new ifd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ ifd(byte b2) {
        this.a = b2;
    }

    @Override // u34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                vs7 vs7Var = (vs7) obj2;
                vs7Var.a(ofd.f, entry.getKey());
                vs7Var.a(ofd.g, entry.getValue());
                return;
            case 1:
                throw new x34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                vs7 vs7Var2 = (vs7) obj2;
                vs7Var2.a(egd.f, entry2.getKey());
                vs7Var2.a(egd.g, entry2.getValue());
                return;
            case 3:
                throw new x34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                vs7 vs7Var3 = (vs7) obj2;
                vs7Var3.a(dqd.f, entry3.getKey());
                vs7Var3.a(dqd.g, entry3.getValue());
                return;
            case 5:
                throw new x34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                vs7 vs7Var4 = (vs7) obj2;
                vs7Var4.a(hsd.f, entry4.getKey());
                vs7Var4.a(hsd.g, entry4.getValue());
                return;
            default:
                throw new x34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
