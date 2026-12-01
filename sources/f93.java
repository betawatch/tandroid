// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f93 implements no4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // no4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        e93 e93Var;
        int i;
        Object g;
        byte b = this.a;
        jec jecVar = jec.a;
        zy2 zy2Var = zy2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (dy2Var instanceof e93) {
                    e93Var = (e93) dy2Var;
                    int i2 = e93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        e93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = e93Var.a;
                        i = e93Var.b;
                        if (i != 0) {
                            l3f.b(obj3);
                            no4 no4Var = (no4) obj2;
                            g5b g5bVar = (g5b) obj;
                            if (g5bVar instanceof q99) {
                                throw ((q99) g5bVar).b;
                            }
                            if (g5bVar instanceof q73) {
                                Object obj4 = ((q73) g5bVar).b;
                                e93Var.b = 1;
                                return no4Var.c(obj4, e93Var) == zy2Var ? zy2Var : jecVar;
                            }
                            if (!(g5bVar instanceof tj4 ? true : g5bVar instanceof rdc)) {
                                throw new cr2();
                            }
                            qmb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                l3f.b(obj3);
                                return jecVar;
                            }
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                e93Var = new e93(this, dy2Var);
                Object obj32 = e93Var.a;
                i = e93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                u93 u93Var = (u93) obj2;
                return ((u93Var.h.v() instanceof tj4) || (g = u93Var.g(true, dy2Var)) != zy2Var) ? jecVar : g;
            default:
                lea leaVar = (lea) obj;
                xoa xoaVar = (xoa) obj2;
                leaVar.getClass();
                xoaVar.h = leaVar;
                if (xoaVar.j) {
                    xoaVar.j = false;
                    xoaVar.b();
                }
                Object e = xoaVar.e(leaVar.a.a, uoa.a, dy2Var);
                return e == zy2Var ? e : jecVar;
        }
    }
}
