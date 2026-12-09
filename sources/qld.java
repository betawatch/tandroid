// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qld implements sy7 {
    public static final /* synthetic */ qld b = new qld(0);
    public static final /* synthetic */ qld c = new qld(1);
    public static final /* synthetic */ qld d = new qld(2);
    public static final /* synthetic */ qld e = new qld(3);
    public static final /* synthetic */ qld f = new qld(4);
    public static final /* synthetic */ qld g = new qld(5);
    public static final /* synthetic */ qld h = new qld(6);
    public static final /* synthetic */ qld i = new qld(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ qld(byte b2) {
        this.a = b2;
    }

    @Override // x54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ty7 ty7Var = (ty7) obj2;
                ty7Var.a(wld.f, entry.getKey());
                ty7Var.a(wld.g, entry.getValue());
                return;
            case 1:
                throw new a64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ty7 ty7Var2 = (ty7) obj2;
                ty7Var2.a(mmd.f, entry2.getKey());
                ty7Var2.a(mmd.g, entry2.getValue());
                return;
            case 3:
                throw new a64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ty7 ty7Var3 = (ty7) obj2;
                ty7Var3.a(mwd.f, entry3.getKey());
                ty7Var3.a(mwd.g, entry3.getValue());
                return;
            case 5:
                throw new a64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ty7 ty7Var4 = (ty7) obj2;
                ty7Var4.a(qyd.f, entry4.getKey());
                ty7Var4.a(qyd.g, entry4.getValue());
                return;
            default:
                throw new a64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
