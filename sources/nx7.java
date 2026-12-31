// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nx7 extends n26 implements fu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tx7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx7(tx7 tx7Var, byte b) {
        super(0);
        this.b = b;
        this.c = tx7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // fu4
    public final Object invoke() {
        gs4 gs4Var;
        byte b = this.b;
        fgf fgfVar = fgf.a;
        tx7 tx7Var = this.c;
        switch (b) {
            case 0:
                tx7Var.a();
                break;
            case 1:
                gs4 gs4Var2 = tx7Var.c;
                if (gs4Var2 == null) {
                    wt wtVar = tx7Var.b;
                    ListIterator listIterator = wtVar.listIterator(wtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            gs4Var = listIterator.previous();
                            if (((gs4) gs4Var).a) {
                            }
                        } else {
                            gs4Var = 0;
                        }
                    }
                    gs4Var2 = gs4Var;
                }
                tx7Var.c = null;
                if (gs4Var2 != null) {
                    gs4Var2.a();
                    break;
                }
                break;
            default:
                tx7Var.a();
                break;
        }
        return fgfVar;
    }
}
