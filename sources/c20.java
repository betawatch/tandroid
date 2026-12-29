// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c20 implements ut8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c20(byte b) {
        this.a = b;
    }

    @Override // ut8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((d20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((eb4) obj).b != null;
            case 4:
                return ((eb4) obj).c != null;
            case 5:
                ry5 ry5Var = (ry5) obj;
                return ry5Var.b.equals("com.apple.iTunes") && ry5Var.c.equals("iTunSMPB");
            case 6:
                return gth.a(((ly3) obj).a, new c20((byte) 9));
            case 7:
                return gth.a(((ly3) obj).a, new c20((byte) 8));
            case 8:
                return !((ky3) obj).f.b.isEmpty();
            default:
                return !((ky3) obj).f.a.isEmpty();
        }
    }
}
