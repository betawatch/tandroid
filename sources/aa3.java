// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aa3 implements gr4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aa3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // gr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        z93 z93Var;
        int i;
        Object g;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        sz2 sz2Var = sz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof z93) {
                    z93Var = (z93) wy2Var;
                    int i2 = z93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        z93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = z93Var.a;
                        i = z93Var.b;
                        if (i != 0) {
                            wzh.b(obj3);
                            gr4 gr4Var = (gr4) obj2;
                            gab gabVar = (gab) obj;
                            if (gabVar instanceof ef9) {
                                throw ((ef9) gabVar).b;
                            }
                            if (gabVar instanceof l83) {
                                Object obj4 = ((l83) gabVar).b;
                                z93Var.b = 1;
                                return gr4Var.c(obj4, z93Var) == sz2Var ? sz2Var : a8fVar;
                            }
                            if (!(gabVar instanceof om4 ? true : gabVar instanceof h7f)) {
                                throw new wr2();
                            }
                            rfe.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                wzh.b(obj3);
                                return a8fVar;
                            }
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                z93Var = new z93(this, wy2Var);
                Object obj32 = z93Var.a;
                i = z93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                pa3 pa3Var = (pa3) obj2;
                return ((pa3Var.h.j() instanceof om4) || (g = pa3Var.g(true, wy2Var)) != sz2Var) ? a8fVar : g;
            default:
                oja ojaVar = (oja) obj;
                fta ftaVar = (fta) obj2;
                ojaVar.getClass();
                ftaVar.h = ojaVar;
                if (ftaVar.j) {
                    ftaVar.j = false;
                    ftaVar.b();
                }
                Object e = ftaVar.e(ojaVar.a.a, cta.a, wy2Var);
                return e == sz2Var ? e : a8fVar;
        }
    }
}
