// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iz7 extends s46 implements dv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oz7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iz7(oz7 oz7Var, byte b) {
        super(0);
        this.b = b;
        this.c = oz7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // dv4
    public final Object invoke() {
        mt4 mt4Var;
        byte b = this.b;
        whc whcVar = whc.a;
        oz7 oz7Var = this.c;
        switch (b) {
            case 0:
                oz7Var.a();
                break;
            case 1:
                mt4 mt4Var2 = oz7Var.c;
                if (mt4Var2 == null) {
                    jt jtVar = oz7Var.b;
                    ListIterator listIterator = jtVar.listIterator(jtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            mt4Var = listIterator.previous();
                            if (((mt4) mt4Var).a) {
                            }
                        } else {
                            mt4Var = 0;
                        }
                    }
                    mt4Var2 = mt4Var;
                }
                oz7Var.c = null;
                if (mt4Var2 != null) {
                    mt4Var2.a();
                    break;
                }
                break;
            default:
                oz7Var.a();
                break;
        }
        return whcVar;
    }
}
