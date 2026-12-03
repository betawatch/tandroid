// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mw7 extends w26 implements ju4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw7(sw7 sw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = sw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // ju4
    public final Object invoke() {
        ts4 ts4Var;
        byte b = this.b;
        ffc ffcVar = ffc.a;
        sw7 sw7Var = this.c;
        switch (b) {
            case 0:
                sw7Var.a();
                break;
            case 1:
                ts4 ts4Var2 = sw7Var.c;
                if (ts4Var2 == null) {
                    ws wsVar = sw7Var.b;
                    ListIterator listIterator = wsVar.listIterator(wsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            ts4Var = listIterator.previous();
                            if (((ts4) ts4Var).a) {
                            }
                        } else {
                            ts4Var = 0;
                        }
                    }
                    ts4Var2 = ts4Var;
                }
                sw7Var.c = null;
                if (ts4Var2 != null) {
                    ts4Var2.a();
                    break;
                }
                break;
            default:
                sw7Var.a();
                break;
        }
        return ffcVar;
    }
}
