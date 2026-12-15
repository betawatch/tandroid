// default package

import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu7 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu7 b;

    public /* synthetic */ hu7(lu7 lu7Var, byte b) {
        this.a = b;
        this.b = lu7Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        lu7 lu7Var = this.b;
        switch (b) {
            case 0:
                lu7Var.g0((HashSet) obj);
                break;
            case 1:
                lu7Var.m0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = lu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                lu7Var.e0();
                break;
            case 3:
                lu7Var.h0((String) obj);
                break;
            case 4:
                lu7Var.i0((String) obj);
                break;
            default:
                lu7Var.f = true;
                lu7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
