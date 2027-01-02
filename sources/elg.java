// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class elg implements vt7 {
    public static final /* synthetic */ elg b = new elg(0);
    public static final /* synthetic */ elg c = new elg(1);
    public static final /* synthetic */ elg d = new elg(2);
    public static final /* synthetic */ elg e = new elg(3);
    public static final /* synthetic */ elg f = new elg(4);
    public static final /* synthetic */ elg g = new elg(5);
    public static final /* synthetic */ elg h = new elg(6);
    public static final /* synthetic */ elg i = new elg(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ elg(byte b2) {
        this.a = b2;
    }

    @Override // c34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                wt7 wt7Var = (wt7) obj2;
                wt7Var.a(klg.f, entry.getKey());
                wt7Var.a(klg.g, entry.getValue());
                return;
            case 1:
                throw new h34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                wt7 wt7Var2 = (wt7) obj2;
                wt7Var2.a(cmg.f, entry2.getKey());
                wt7Var2.a(cmg.g, entry2.getValue());
                return;
            case 3:
                throw new h34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                wt7 wt7Var3 = (wt7) obj2;
                wt7Var3.a(xvg.f, entry3.getKey());
                wt7Var3.a(xvg.g, entry3.getValue());
                return;
            case 5:
                throw new h34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                wt7 wt7Var4 = (wt7) obj2;
                wt7Var4.a(ayg.f, entry4.getKey());
                wt7Var4.a(ayg.g, entry4.getValue());
                return;
            default:
                throw new h34("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
