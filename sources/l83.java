// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l83 implements pn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, kx2 kx2Var) {
        k83 k83Var;
        int i;
        Object g;
        byte b = this.a;
        edc edcVar = edc.a;
        gy2 gy2Var = gy2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (kx2Var instanceof k83) {
                    k83Var = (k83) kx2Var;
                    int i2 = k83Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        k83Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = k83Var.a;
                        i = k83Var.b;
                        if (i != 0) {
                            e2f.b(obj3);
                            pn4 pn4Var = (pn4) obj2;
                            c4b c4bVar = (c4b) obj;
                            if (c4bVar instanceof o89) {
                                throw ((o89) c4bVar).b;
                            }
                            if (c4bVar instanceof w63) {
                                Object obj4 = ((w63) c4bVar).b;
                                k83Var.b = 1;
                                return pn4Var.c(obj4, k83Var) == gy2Var ? gy2Var : edcVar;
                            }
                            if (!(c4bVar instanceof wi4 ? true : c4bVar instanceof mcc)) {
                                throw new jq2();
                            }
                            llb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                e2f.b(obj3);
                                return edcVar;
                            }
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                k83Var = new k83(this, kx2Var);
                Object obj32 = k83Var.a;
                i = k83Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                a93 a93Var = (a93) obj2;
                return ((a93Var.h.p() instanceof wi4) || (g = a93Var.g(true, kx2Var)) != gy2Var) ? edcVar : g;
            default:
                hda hdaVar = (hda) obj;
                rna rnaVar = (rna) obj2;
                hdaVar.getClass();
                rnaVar.h = hdaVar;
                if (rnaVar.j) {
                    rnaVar.j = false;
                    rnaVar.b();
                }
                Object e = rnaVar.e(hdaVar.a.a, ona.a, kx2Var);
                return e == gy2Var ? e : edcVar;
        }
    }
}
