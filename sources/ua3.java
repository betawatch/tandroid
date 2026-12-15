// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ua3 implements iq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // iq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        ta3 ta3Var;
        int i;
        Object g;
        byte b = this.a;
        fjc fjcVar = fjc.a;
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
                            q8f.b(obj3);
                            iq4 iq4Var = (iq4) obj2;
                            bab babVar = (bab) obj;
                            if (babVar instanceof yd9) {
                                throw ((yd9) babVar).b;
                            }
                            if (babVar instanceof f93) {
                                Object obj4 = ((f93) babVar).b;
                                ta3Var.b = 1;
                                return iq4Var.c(obj4, ta3Var) == m03Var ? m03Var : fjcVar;
                            }
                            if (!(babVar instanceof ql4 ? true : babVar instanceof lic)) {
                                throw new ks2();
                            }
                            irb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                q8f.b(obj3);
                                return fjcVar;
                            }
                            irb.b("call to 'resume' before 'invoke' with coroutine");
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
                return ((jb3Var.h.Q() instanceof ql4) || (g = jb3Var.g(true, qz2Var)) != m03Var) ? fjcVar : g;
            default:
                qia qiaVar = (qia) obj;
                fta ftaVar = (fta) obj2;
                qiaVar.getClass();
                ftaVar.h = qiaVar;
                if (ftaVar.j) {
                    ftaVar.j = false;
                    ftaVar.b();
                }
                Object e = ftaVar.e(qiaVar.a.a, cta.a, qz2Var);
                return e == m03Var ? e : fjcVar;
        }
    }
}
