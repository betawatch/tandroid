// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fif implements f68 {
    public static final /* synthetic */ fif b = new fif(0);
    public static final /* synthetic */ fif c = new fif(1);
    public static final /* synthetic */ fif d = new fif(2);
    public static final /* synthetic */ fif e = new fif(3);
    public static final /* synthetic */ fif f = new fif(4);
    public static final /* synthetic */ fif g = new fif(5);
    public static final /* synthetic */ fif h = new fif(6);
    public static final /* synthetic */ fif i = new fif(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ fif(byte b2) {
        this.a = b2;
    }

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                g68 g68Var = (g68) obj2;
                g68Var.a(lif.f, entry.getKey());
                g68Var.a(lif.g, entry.getValue());
                return;
            case 1:
                throw new la4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                g68 g68Var2 = (g68) obj2;
                g68Var2.a(bjf.f, entry2.getKey());
                g68Var2.a(bjf.g, entry2.getValue());
                return;
            case 3:
                throw new la4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                g68 g68Var3 = (g68) obj2;
                g68Var3.a(zsf.f, entry3.getKey());
                g68Var3.a(zsf.g, entry3.getValue());
                return;
            case 5:
                throw new la4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                g68 g68Var4 = (g68) obj2;
                g68Var4.a(dvf.f, entry4.getKey());
                g68Var4.a(dvf.g, entry4.getValue());
                return;
            default:
                throw new la4("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
