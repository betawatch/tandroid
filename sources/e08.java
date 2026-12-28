// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e08 extends x56 implements uw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k08 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e08(k08 k08Var, byte b) {
        super(0);
        this.b = b;
        this.c = k08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // uw4
    public final Object invoke() {
        tu4 tu4Var;
        byte b = this.b;
        j4f j4fVar = j4f.a;
        k08 k08Var = this.c;
        switch (b) {
            case 0:
                k08Var.a();
                break;
            case 1:
                tu4 tu4Var2 = k08Var.c;
                if (tu4Var2 == null) {
                    vt vtVar = k08Var.b;
                    ListIterator listIterator = vtVar.listIterator(vtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            tu4Var = listIterator.previous();
                            if (((tu4) tu4Var).a) {
                            }
                        } else {
                            tu4Var = 0;
                        }
                    }
                    tu4Var2 = tu4Var;
                }
                k08Var.c = null;
                if (tu4Var2 != null) {
                    tu4Var2.a();
                    break;
                }
                break;
            default:
                k08Var.a();
                break;
        }
        return j4fVar;
    }
}
