// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class r20 implements nz8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r20(byte b) {
        this.a = b;
    }

    @Override // nz8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((s20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((re4) obj).b != null;
            case 4:
                return ((re4) obj).c != null;
            case 5:
                c46 c46Var = (c46) obj;
                return c46Var.b.equals("com.apple.iTunes") && c46Var.c.equals("iTunSMPB");
            case 6:
                return hxg.a(((l14) obj).a, new r20((byte) 9));
            case 7:
                return hxg.a(((l14) obj).a, new r20((byte) 8));
            case 8:
                return !((k14) obj).f.b.isEmpty();
            default:
                return !((k14) obj).f.a.isEmpty();
        }
    }
}
