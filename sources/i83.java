// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i83 implements kn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // kn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, ix2 ix2Var) {
        h83 h83Var;
        int i;
        Object g;
        byte b = this.a;
        xbc xbcVar = xbc.a;
        ey2 ey2Var = ey2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (ix2Var instanceof h83) {
                    h83Var = (h83) ix2Var;
                    int i2 = h83Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        h83Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = h83Var.a;
                        i = h83Var.b;
                        if (i != 0) {
                            k0f.b(obj3);
                            kn4 kn4Var = (kn4) obj2;
                            w2b w2bVar = (w2b) obj;
                            if (w2bVar instanceof i79) {
                                throw ((i79) w2bVar).b;
                            }
                            if (w2bVar instanceof t63) {
                                Object obj4 = ((t63) w2bVar).b;
                                h83Var.b = 1;
                                return kn4Var.c(obj4, h83Var) == ey2Var ? ey2Var : xbcVar;
                            }
                            if (!(w2bVar instanceof pi4 ? true : w2bVar instanceof fbc)) {
                                throw new iq2();
                            }
                            wtb.i("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                k0f.b(obj3);
                                return xbcVar;
                            }
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                h83Var = new h83(this, ix2Var);
                Object obj32 = h83Var.a;
                i = h83Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                x83 x83Var = (x83) obj2;
                return ((x83Var.h.r() instanceof pi4) || (g = x83Var.g(true, ix2Var)) != ey2Var) ? xbcVar : g;
            default:
                bca bcaVar = (bca) obj;
                kma kmaVar = (kma) obj2;
                bcaVar.getClass();
                kmaVar.h = bcaVar;
                if (kmaVar.j) {
                    kmaVar.j = false;
                    kmaVar.b();
                }
                Object e = kmaVar.e(bcaVar.a.a, hma.a, ix2Var);
                return e == ey2Var ? e : xbcVar;
        }
    }
}
