// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class t20 implements q09 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t20(byte b) {
        this.a = b;
    }

    @Override // q09
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((u20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((ze4) obj).b != null;
            case 4:
                return ((ze4) obj).c != null;
            case 5:
                m46 m46Var = (m46) obj;
                return m46Var.b.equals("com.apple.iTunes") && m46Var.c.equals("iTunSMPB");
            case 6:
                return xef.a(((r14) obj).a, new t20((byte) 9));
            case 7:
                return xef.a(((r14) obj).a, new t20((byte) 8));
            case 8:
                return !((q14) obj).f.b.isEmpty();
            default:
                return !((q14) obj).f.a.isEmpty();
        }
    }
}
