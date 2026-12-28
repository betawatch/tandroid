// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bag implements mz7 {
    public static final /* synthetic */ bag b = new bag(0);
    public static final /* synthetic */ bag c = new bag(1);
    public static final /* synthetic */ bag d = new bag(2);
    public static final /* synthetic */ bag e = new bag(3);
    public static final /* synthetic */ bag f = new bag(4);
    public static final /* synthetic */ bag g = new bag(5);
    public static final /* synthetic */ bag h = new bag(6);
    public static final /* synthetic */ bag i = new bag(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ bag(byte b2) {
        this.a = b2;
    }

    @Override // r64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                nz7 nz7Var = (nz7) obj2;
                nz7Var.a(hag.f, entry.getKey());
                nz7Var.a(hag.g, entry.getValue());
                return;
            case 1:
                throw new w64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                nz7 nz7Var2 = (nz7) obj2;
                nz7Var2.a(xag.f, entry2.getKey());
                nz7Var2.a(xag.g, entry2.getValue());
                return;
            case 3:
                throw new w64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                nz7 nz7Var3 = (nz7) obj2;
                nz7Var3.a(vkg.f, entry3.getKey());
                nz7Var3.a(vkg.g, entry3.getValue());
                return;
            case 5:
                throw new w64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                nz7 nz7Var4 = (nz7) obj2;
                nz7Var4.a(zmg.f, entry4.getKey());
                nz7Var4.a(zmg.g, entry4.getValue());
                return;
            default:
                throw new w64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
