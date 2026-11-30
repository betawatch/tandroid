// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class su7 extends f16 implements us4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yu7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su7(yu7 yu7Var, byte b) {
        super(0);
        this.b = b;
        this.c = yu7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // us4
    public final Object invoke() {
        er4 er4Var;
        byte b = this.b;
        edc edcVar = edc.a;
        yu7 yu7Var = this.c;
        switch (b) {
            case 0:
                yu7Var.a();
                break;
            case 1:
                er4 er4Var2 = yu7Var.c;
                if (er4Var2 == null) {
                    ks ksVar = yu7Var.b;
                    ListIterator listIterator = ksVar.listIterator(ksVar.c);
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
                yu7Var.c = null;
                if (er4Var2 != null) {
                    er4Var2.a();
                    break;
                }
                break;
            default:
                yu7Var.a();
                break;
        }
        return edcVar;
    }
}
