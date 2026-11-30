// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kt7 extends c06 implements ps4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qt7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt7(qt7 qt7Var, byte b) {
        super(0);
        this.b = b;
        this.c = qt7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // ps4
    public final Object invoke() {
        zq4 zq4Var;
        byte b = this.b;
        xbc xbcVar = xbc.a;
        qt7 qt7Var = this.c;
        switch (b) {
            case 0:
                qt7Var.a();
                break;
            case 1:
                zq4 zq4Var2 = qt7Var.c;
                if (zq4Var2 == null) {
                    ks ksVar = qt7Var.b;
                    ListIterator listIterator = ksVar.listIterator(ksVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            zq4Var = listIterator.previous();
                            if (((zq4) zq4Var).a) {
                            }
                        } else {
                            zq4Var = 0;
                        }
                    }
                    zq4Var2 = zq4Var;
                }
                qt7Var.c = null;
                if (zq4Var2 != null) {
                    zq4Var2.a();
                    break;
                }
                break;
            default:
                qt7Var.a();
                break;
        }
        return xbcVar;
    }
}
