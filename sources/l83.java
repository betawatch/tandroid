// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l83 implements uo4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // uo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, hx2 hx2Var) {
        k83 k83Var;
        int i;
        Object g;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        dy2 dy2Var = dy2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (hx2Var instanceof k83) {
                    k83Var = (k83) hx2Var;
                    int i2 = k83Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        k83Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = k83Var.a;
                        i = k83Var.b;
                        if (i != 0) {
                            x7i.b(obj3);
                            uo4 uo4Var = (uo4) obj2;
                            i3b i3bVar = (i3b) obj;
                            if (i3bVar instanceof t99) {
                                throw ((t99) i3bVar).b;
                            }
                            if (i3bVar instanceof w63) {
                                Object obj4 = ((w63) i3bVar).b;
                                k83Var.b = 1;
                                return uo4Var.c(obj4, k83Var) == dy2Var ? dy2Var : fgfVar;
                            }
                            if (!(i3bVar instanceof bk4 ? true : i3bVar instanceof mff)) {
                                throw new gq2();
                            }
                            une.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                x7i.b(obj3);
                                return fgfVar;
                            }
                            une.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                k83Var = new k83(this, hx2Var);
                Object obj32 = k83Var.a;
                i = k83Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                a93 a93Var = (a93) obj2;
                return ((a93Var.h.j() instanceof bk4) || (g = a93Var.g(true, hx2Var)) != dy2Var) ? fgfVar : g;
            default:
                gda gdaVar = (gda) obj;
                lma lmaVar = (lma) obj2;
                gdaVar.getClass();
                lmaVar.h = gdaVar;
                if (lmaVar.j) {
                    lmaVar.j = false;
                    lmaVar.b();
                }
                Object e = lmaVar.e(gdaVar.a.a, ima.a, hx2Var);
                return e == dy2Var ? e : fgfVar;
        }
    }
}
