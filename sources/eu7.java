// default package

import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu7 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu7 b;

    public /* synthetic */ eu7(iu7 iu7Var, byte b) {
        this.a = b;
        this.b = iu7Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        iu7 iu7Var = this.b;
        switch (b) {
            case 0:
                iu7Var.g0((HashSet) obj);
                break;
            case 1:
                iu7Var.m0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = iu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                iu7Var.e0();
                break;
            case 3:
                iu7Var.h0((String) obj);
                break;
            case 4:
                iu7Var.i0((String) obj);
                break;
            default:
                iu7Var.f = true;
                iu7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}
