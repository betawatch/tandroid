// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cd3 implements hv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // hv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v13 v13Var) {
        bd3 bd3Var;
        int i;
        Object g;
        byte b = this.a;
        etc etcVar = etc.a;
        r23 r23Var = r23.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (v13Var instanceof bd3) {
                    bd3Var = (bd3) v13Var;
                    int i2 = bd3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        bd3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = bd3Var.a;
                        i = bd3Var.b;
                        if (i != 0) {
                            blf.b(obj3);
                            hv4 hv4Var = (hv4) obj2;
                            zib zibVar = (zib) obj;
                            if (zibVar instanceof tl9) {
                                throw ((tl9) zibVar).b;
                            }
                            if (zibVar instanceof nb3) {
                                Object obj4 = ((nb3) zibVar).b;
                                bd3Var.b = 1;
                                return hv4Var.c(obj4, bd3Var) == r23Var ? r23Var : etcVar;
                            }
                            if (!(zibVar instanceof oq4 ? true : zibVar instanceof ksc)) {
                                throw new qu2();
                            }
                            qac.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                blf.b(obj3);
                                return etcVar;
                            }
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                bd3Var = new bd3(this, v13Var);
                Object obj32 = bd3Var.a;
                i = bd3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                rd3 rd3Var = (rd3) obj2;
                return ((rd3Var.h.a0() instanceof oq4) || (g = rd3Var.g(true, v13Var)) != r23Var) ? etcVar : g;
            default:
                kra kraVar = (kra) obj;
                s1b s1bVar = (s1b) obj2;
                kraVar.getClass();
                s1bVar.h = kraVar;
                if (s1bVar.j) {
                    s1bVar.j = false;
                    s1bVar.b();
                }
                Object e = s1bVar.e(kraVar.a.a, p1b.a, v13Var);
                return e == r23Var ? e : etcVar;
        }
    }
}
