// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t10 implements dz8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t10(byte b) {
        this.a = b;
    }

    @Override // dz8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((u10) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((vd4) obj).b != null;
            case 4:
                return ((vd4) obj).c != null;
            case 5:
                f36 f36Var = (f36) obj;
                return f36Var.b.equals("com.apple.iTunes") && f36Var.c.equals("iTunSMPB");
            case 6:
                return kcf.a(((k04) obj).a, new t10((byte) 9));
            case 7:
                return kcf.a(((k04) obj).a, new t10((byte) 8));
            case 8:
                return !((j04) obj).f.b.isEmpty();
            default:
                return !((j04) obj).f.a.isEmpty();
        }
    }
}
