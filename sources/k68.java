// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k68 extends va6 implements vz4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q68 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k68(q68 q68Var, byte b) {
        super(0);
        this.b = b;
        this.c = q68Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // vz4
    public final Object invoke() {
        vx4 vx4Var;
        byte b = this.b;
        fsc fscVar = fsc.a;
        q68 q68Var = this.c;
        switch (b) {
            case 0:
                q68Var.a();
                break;
            case 1:
                vx4 vx4Var2 = q68Var.c;
                if (vx4Var2 == null) {
                    lt ltVar = q68Var.b;
                    ListIterator listIterator = ltVar.listIterator(ltVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            vx4Var = listIterator.previous();
                            if (((vx4) vx4Var).a) {
                            }
                        } else {
                            vx4Var = 0;
                        }
                    }
                    vx4Var2 = vx4Var;
                }
                q68Var.c = null;
                if (vx4Var2 != null) {
                    vx4Var2.a();
                    break;
                }
                break;
            default:
                q68Var.a();
                break;
        }
        return fscVar;
    }
}
