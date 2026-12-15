// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uz7 extends l56 implements ov4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a08 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz7(a08 a08Var, byte b) {
        super(0);
        this.b = b;
        this.c = a08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // ov4
    public final Object invoke() {
        xt4 xt4Var;
        byte b = this.b;
        fjc fjcVar = fjc.a;
        a08 a08Var = this.c;
        switch (b) {
            case 0:
                a08Var.a();
                break;
            case 1:
                xt4 xt4Var2 = a08Var.c;
                if (xt4Var2 == null) {
                    kt ktVar = a08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            xt4Var = listIterator.previous();
                            if (((xt4) xt4Var).a) {
                            }
                        } else {
                            xt4Var = 0;
                        }
                    }
                    xt4Var2 = xt4Var;
                }
                a08Var.c = null;
                if (xt4Var2 != null) {
                    xt4Var2.a();
                    break;
                }
                break;
            default:
                a08Var.a();
                break;
        }
        return fjcVar;
    }
}
