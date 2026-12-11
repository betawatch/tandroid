// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jld implements fy7 {
    public static final /* synthetic */ jld b = new jld(0);
    public static final /* synthetic */ jld c = new jld(1);
    public static final /* synthetic */ jld d = new jld(2);
    public static final /* synthetic */ jld e = new jld(3);
    public static final /* synthetic */ jld f = new jld(4);
    public static final /* synthetic */ jld g = new jld(5);
    public static final /* synthetic */ jld h = new jld(6);
    public static final /* synthetic */ jld i = new jld(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ jld(byte b2) {
        this.a = b2;
    }

    @Override // v54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                gy7 gy7Var = (gy7) obj2;
                gy7Var.a(pld.f, entry.getKey());
                gy7Var.a(pld.g, entry.getValue());
                return;
            case 1:
                throw new y54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                gy7 gy7Var2 = (gy7) obj2;
                gy7Var2.a(fmd.f, entry2.getKey());
                gy7Var2.a(fmd.g, entry2.getValue());
                return;
            case 3:
                throw new y54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                gy7 gy7Var3 = (gy7) obj2;
                gy7Var3.a(fwd.f, entry3.getKey());
                gy7Var3.a(fwd.g, entry3.getValue());
                return;
            case 5:
                throw new y54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                gy7 gy7Var4 = (gy7) obj2;
                gy7Var4.a(jyd.f, entry4.getKey());
                gy7Var4.a(jyd.g, entry4.getValue());
                return;
            default:
                throw new y54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
