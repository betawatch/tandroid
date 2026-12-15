// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a08 extends q56 implements tv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g08 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a08(g08 g08Var, byte b) {
        super(0);
        this.b = b;
        this.c = g08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // tv4
    public final Object invoke() {
        au4 au4Var;
        byte b = this.b;
        qjc qjcVar = qjc.a;
        g08 g08Var = this.c;
        switch (b) {
            case 0:
                g08Var.a();
                break;
            case 1:
                au4 au4Var2 = g08Var.c;
                if (au4Var2 == null) {
                    kt ktVar = g08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            au4Var = listIterator.previous();
                            if (((au4) au4Var).a) {
                            }
                        } else {
                            au4Var = 0;
                        }
                    }
                    au4Var2 = au4Var;
                }
                g08Var.c = null;
                if (au4Var2 != null) {
                    au4Var2.a();
                    break;
                }
                break;
            default:
                g08Var.a();
                break;
        }
        return qjcVar;
    }
}
