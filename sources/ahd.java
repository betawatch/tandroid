// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ahd implements cu7 {
    public static final /* synthetic */ ahd b = new ahd(0);
    public static final /* synthetic */ ahd c = new ahd(1);
    public static final /* synthetic */ ahd d = new ahd(2);
    public static final /* synthetic */ ahd e = new ahd(3);
    public static final /* synthetic */ ahd f = new ahd(4);
    public static final /* synthetic */ ahd g = new ahd(5);
    public static final /* synthetic */ ahd h = new ahd(6);
    public static final /* synthetic */ ahd i = new ahd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ ahd(byte b2) {
        this.a = b2;
    }

    @Override // x34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                du7 du7Var = (du7) obj2;
                du7Var.a(ghd.f, entry.getKey());
                du7Var.a(ghd.g, entry.getValue());
                return;
            case 1:
                throw new a44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                du7 du7Var2 = (du7) obj2;
                du7Var2.a(whd.f, entry2.getKey());
                du7Var2.a(whd.g, entry2.getValue());
                return;
            case 3:
                throw new a44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                du7 du7Var3 = (du7) obj2;
                du7Var3.a(vrd.f, entry3.getKey());
                du7Var3.a(vrd.g, entry3.getValue());
                return;
            case 5:
                throw new a44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                du7 du7Var4 = (du7) obj2;
                du7Var4.a(ztd.f, entry4.getKey());
                du7Var4.a(ztd.g, entry4.getValue());
                return;
            default:
                throw new a44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
