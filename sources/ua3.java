// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ua3 implements kq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        ta3 ta3Var;
        int i;
        Object g;
        byte b = this.a;
        mjc mjcVar = mjc.a;
        m03 m03Var = m03.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (qz2Var instanceof ta3) {
                    ta3Var = (ta3) qz2Var;
                    int i2 = ta3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ta3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = ta3Var.a;
                        i = ta3Var.b;
                        if (i != 0) {
                            a9f.b(obj3);
                            kq4 kq4Var = (kq4) obj2;
                            eab eabVar = (eab) obj;
                            if (eabVar instanceof be9) {
                                throw ((be9) eabVar).b;
                            }
                            if (eabVar instanceof f93) {
                                Object obj4 = ((f93) eabVar).b;
                                ta3Var.b = 1;
                                return kq4Var.c(obj4, ta3Var) == m03Var ? m03Var : mjcVar;
                            }
                            if (!(eabVar instanceof sl4 ? true : eabVar instanceof sic)) {
                                throw new ks2();
                            }
                            prb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                a9f.b(obj3);
                                return mjcVar;
                            }
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                ta3Var = new ta3(this, qz2Var);
                Object obj32 = ta3Var.a;
                i = ta3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                jb3 jb3Var = (jb3) obj2;
                return ((jb3Var.h.Q() instanceof sl4) || (g = jb3Var.g(true, qz2Var)) != m03Var) ? mjcVar : g;
            default:
                tia tiaVar = (tia) obj;
                ita itaVar = (ita) obj2;
                tiaVar.getClass();
                itaVar.h = tiaVar;
                if (itaVar.j) {
                    itaVar.j = false;
                    itaVar.b();
                }
                Object e = itaVar.e(tiaVar.a.a, fta.a, qz2Var);
                return e == m03Var ? e : mjcVar;
        }
    }
}
