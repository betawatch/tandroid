// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class pnd implements iz7 {
    public static final /* synthetic */ pnd b = new pnd(0);
    public static final /* synthetic */ pnd c = new pnd(1);
    public static final /* synthetic */ pnd d = new pnd(2);
    public static final /* synthetic */ pnd e = new pnd(3);
    public static final /* synthetic */ pnd f = new pnd(4);
    public static final /* synthetic */ pnd g = new pnd(5);
    public static final /* synthetic */ pnd h = new pnd(6);
    public static final /* synthetic */ pnd i = new pnd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ pnd(byte b2) {
        this.a = b2;
    }

    @Override // m64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                jz7 jz7Var = (jz7) obj2;
                jz7Var.a(vnd.f, entry.getKey());
                jz7Var.a(vnd.g, entry.getValue());
                return;
            case 1:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                jz7 jz7Var2 = (jz7) obj2;
                jz7Var2.a(lod.f, entry2.getKey());
                jz7Var2.a(lod.g, entry2.getValue());
                return;
            case 3:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                jz7 jz7Var3 = (jz7) obj2;
                jz7Var3.a(lyd.f, entry3.getKey());
                jz7Var3.a(lyd.g, entry3.getValue());
                return;
            case 5:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                jz7 jz7Var4 = (jz7) obj2;
                jz7Var4.a(p0e.f, entry4.getKey());
                jz7Var4.a(p0e.g, entry4.getValue());
                return;
            default:
                throw new p64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
