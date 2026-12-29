// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v18 extends y56 implements vw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b28 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v18(b28 b28Var, byte b) {
        super(0);
        this.b = b;
        this.c = b28Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // vw4
    public final Object invoke() {
        uu4 uu4Var;
        byte b = this.b;
        a8f a8fVar = a8f.a;
        b28 b28Var = this.c;
        switch (b) {
            case 0:
                b28Var.a();
                break;
            case 1:
                uu4 uu4Var2 = b28Var.c;
                if (uu4Var2 == null) {
                    vt vtVar = b28Var.b;
                    ListIterator listIterator = vtVar.listIterator(vtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            uu4Var = listIterator.previous();
                            if (((uu4) uu4Var).a) {
                            }
                        } else {
                            uu4Var = 0;
                        }
                    }
                    uu4Var2 = uu4Var;
                }
                b28Var.c = null;
                if (uu4Var2 != null) {
                    uu4Var2.a();
                    break;
                }
                break;
            default:
                b28Var.a();
                break;
        }
        return a8fVar;
    }
}
