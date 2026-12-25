// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class t20 implements rz8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t20(byte b) {
        this.a = b;
    }

    @Override // rz8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((u20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((xe4) obj).b != null;
            case 4:
                return ((xe4) obj).c != null;
            case 5:
                j46 j46Var = (j46) obj;
                return j46Var.b.equals("com.apple.iTunes") && j46Var.c.equals("iTunSMPB");
            case 6:
                return sdf.a(((p14) obj).a, new t20((byte) 9));
            case 7:
                return sdf.a(((p14) obj).a, new t20((byte) 8));
            case 8:
                return !((o14) obj).f.b.isEmpty();
            default:
                return !((o14) obj).f.a.isEmpty();
        }
    }
}
