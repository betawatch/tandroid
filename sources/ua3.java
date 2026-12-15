// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        qjc qjcVar = qjc.a;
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
                            e9f.b(obj3);
                            lq4 lq4Var = (lq4) obj2;
                            hab habVar = (hab) obj;
                            if (habVar instanceof ee9) {
                                throw ((ee9) habVar).b;
                            }
                            if (habVar instanceof f93) {
                                Object obj4 = ((f93) habVar).b;
                                ta3Var.b = 1;
                                return lq4Var.c(obj4, ta3Var) == m03Var ? m03Var : qjcVar;
                            }
                            if (!(habVar instanceof tl4 ? true : habVar instanceof wic)) {
                                throw new ks2();
                            }
                            vrb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                e9f.b(obj3);
                                return qjcVar;
                            }
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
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
                return ((jb3Var.h.Q() instanceof tl4) || (g = jb3Var.g(true, qz2Var)) != m03Var) ? qjcVar : g;
            default:
                wia wiaVar = (wia) obj;
                lta ltaVar = (lta) obj2;
                wiaVar.getClass();
                ltaVar.h = wiaVar;
                if (ltaVar.j) {
                    ltaVar.j = false;
                    ltaVar.b();
                }
                Object e = ltaVar.e(wiaVar.a.a, ita.a, qz2Var);
                return e == m03Var ? e : qjcVar;
        }
    }
}
