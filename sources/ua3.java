// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ua3 implements lq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // lq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        ta3 ta3Var;
        int i;
        Object g;
        byte b = this.a;
        ojc ojcVar = ojc.a;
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
                            c9f.b(obj3);
                            lq4 lq4Var = (lq4) obj2;
                            fab fabVar = (fab) obj;
                            if (fabVar instanceof ce9) {
                                throw ((ce9) fabVar).b;
                            }
                            if (fabVar instanceof f93) {
                                Object obj4 = ((f93) fabVar).b;
                                ta3Var.b = 1;
                                return lq4Var.c(obj4, ta3Var) == m03Var ? m03Var : ojcVar;
                            }
                            if (!(fabVar instanceof tl4 ? true : fabVar instanceof uic)) {
                                throw new ks2();
                            }
                            trb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                c9f.b(obj3);
                                return ojcVar;
                            }
                            trb.b("call to 'resume' before 'invoke' with coroutine");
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
                return ((jb3Var.h.Q() instanceof tl4) || (g = jb3Var.g(true, qz2Var)) != m03Var) ? ojcVar : g;
            default:
                uia uiaVar = (uia) obj;
                jta jtaVar = (jta) obj2;
                uiaVar.getClass();
                jtaVar.h = uiaVar;
                if (jtaVar.j) {
                    jtaVar.j = false;
                    jtaVar.b();
                }
                Object e = jtaVar.e(uiaVar.a.a, gta.a, qz2Var);
                return e == m03Var ? e : ojcVar;
        }
    }
}
