// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class c20 implements cs8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c20(byte b) {
        this.a = b;
    }

    @Override // cs8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((d20) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((db4) obj).b != null;
            case 4:
                return ((db4) obj).c != null;
            case 5:
                qy5 qy5Var = (qy5) obj;
                return qy5Var.b.equals("com.apple.iTunes") && qy5Var.c.equals("iTunSMPB");
            case 6:
                return pph.a(((ky3) obj).a, new c20((byte) 9));
            case 7:
                return pph.a(((ky3) obj).a, new c20((byte) 8));
            case 8:
                return !((jy3) obj).f.b.isEmpty();
            default:
                return !((jy3) obj).f.a.isEmpty();
        }
    }
}
