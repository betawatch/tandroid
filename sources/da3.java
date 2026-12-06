// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class da3 implements rp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ da3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // rp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, bz2 bz2Var) {
        ca3 ca3Var;
        int i;
        Object g;
        byte b = this.a;
        chc chcVar = chc.a;
        xz2 xz2Var = xz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (bz2Var instanceof ca3) {
                    ca3Var = (ca3) bz2Var;
                    int i2 = ca3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ca3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = ca3Var.a;
                        i = ca3Var.b;
                        if (i != 0) {
                            i6f.b(obj3);
                            rp4 rp4Var = (rp4) obj2;
                            x7b x7bVar = (x7b) obj;
                            if (x7bVar instanceof ac9) {
                                throw ((ac9) x7bVar).b;
                            }
                            if (x7bVar instanceof o83) {
                                Object obj4 = ((o83) x7bVar).b;
                                ca3Var.b = 1;
                                return rp4Var.c(obj4, ca3Var) == xz2Var ? xz2Var : chcVar;
                            }
                            if (!(x7bVar instanceof al4 ? true : x7bVar instanceof kgc)) {
                                throw new ur2();
                            }
                            fpb.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                i6f.b(obj3);
                                return chcVar;
                            }
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                ca3Var = new ca3(this, bz2Var);
                Object obj32 = ca3Var.a;
                i = ca3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                sa3 sa3Var = (sa3) obj2;
                return ((sa3Var.h.G() instanceof al4) || (g = sa3Var.g(true, bz2Var)) != xz2Var) ? chcVar : g;
            default:
                tga tgaVar = (tga) obj;
                hra hraVar = (hra) obj2;
                tgaVar.getClass();
                hraVar.h = tgaVar;
                if (hraVar.j) {
                    hraVar.j = false;
                    hraVar.b();
                }
                Object e = hraVar.e(tgaVar.a.a, era.a, bz2Var);
                return e == xz2Var ? e : chcVar;
        }
    }
}
