// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u78 extends vb6 implements u05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a88 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u78(a88 a88Var, byte b) {
        super(0);
        this.b = b;
        this.c = a88Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // u05
    public final Object invoke() {
        ty4 ty4Var;
        byte b = this.b;
        rde rdeVar = rde.a;
        a88 a88Var = this.c;
        switch (b) {
            case 0:
                a88Var.a();
                break;
            case 1:
                ty4 ty4Var2 = a88Var.c;
                if (ty4Var2 == null) {
                    ju juVar = a88Var.b;
                    ListIterator listIterator = juVar.listIterator(juVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            ty4Var = listIterator.previous();
                            if (((ty4) ty4Var).a) {
                            }
                        } else {
                            ty4Var = 0;
                        }
                    }
                    ty4Var2 = ty4Var;
                }
                a88Var.c = null;
                if (ty4Var2 != null) {
                    ty4Var2.a();
                    break;
                }
                break;
            default:
                a88Var.a();
                break;
        }
        return rdeVar;
    }
}
