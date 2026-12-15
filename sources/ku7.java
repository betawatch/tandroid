// default package

import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku7 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou7 b;

    public /* synthetic */ ku7(ou7 ou7Var, byte b) {
        this.a = b;
        this.b = ou7Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        ou7 ou7Var = this.b;
        switch (b) {
            case 0:
                ou7Var.g0((HashSet) obj);
                break;
            case 1:
                ou7Var.m0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ou7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ou7Var.e0();
                break;
            case 3:
                ou7Var.h0((String) obj);
                break;
            case 4:
                ou7Var.i0((String) obj);
                break;
            default:
                ou7Var.f = true;
                ou7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
