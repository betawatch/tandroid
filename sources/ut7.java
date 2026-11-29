// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ut7 extends x06 implements us4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ au7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ut7(au7 au7Var, byte b) {
        super(0);
        this.b = b;
        this.c = au7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // us4
    public final Object invoke() {
        er4 er4Var;
        byte b = this.b;
        icc iccVar = icc.a;
        au7 au7Var = this.c;
        switch (b) {
            case 0:
                au7Var.a();
                break;
            case 1:
                er4 er4Var2 = au7Var.c;
                if (er4Var2 == null) {
                    lt ltVar = au7Var.b;
                    ListIterator listIterator = ltVar.listIterator(ltVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            er4Var = listIterator.previous();
                            if (((er4) er4Var).a) {
                            }
                        } else {
                            er4Var = 0;
                        }
                    }
                    er4Var2 = er4Var;
                }
                au7Var.c = null;
                if (er4Var2 != null) {
                    er4Var2.a();
                    break;
                }
                break;
            default:
                au7Var.a();
                break;
        }
        return iccVar;
    }
}
