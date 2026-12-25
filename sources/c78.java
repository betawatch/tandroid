// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c78 extends ac6 implements y05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i78 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c78(i78 i78Var, byte b) {
        super(0);
        this.b = b;
        this.c = i78Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // y05
    public final Object invoke() {
        xy4 xy4Var;
        byte b = this.b;
        etc etcVar = etc.a;
        i78 i78Var = this.c;
        switch (b) {
            case 0:
                i78Var.a();
                break;
            case 1:
                xy4 xy4Var2 = i78Var.c;
                if (xy4Var2 == null) {
                    lu luVar = i78Var.b;
                    ListIterator listIterator = luVar.listIterator(luVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            xy4Var = listIterator.previous();
                            if (((xy4) xy4Var).a) {
                            }
                        } else {
                            xy4Var = 0;
                        }
                    }
                    xy4Var2 = xy4Var;
                }
                i78Var.c = null;
                if (xy4Var2 != null) {
                    xy4Var2.a();
                    break;
                }
                break;
            default:
                i78Var.a();
                break;
        }
        return etcVar;
    }
}
