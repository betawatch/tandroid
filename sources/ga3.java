// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ga3 implements vp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ga3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // vp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dz2 dz2Var) {
        fa3 fa3Var;
        int i;
        Object g;
        byte b = this.a;
        mhc mhcVar = mhc.a;
        zz2 zz2Var = zz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (dz2Var instanceof fa3) {
                    fa3Var = (fa3) dz2Var;
                    int i2 = fa3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        fa3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = fa3Var.a;
                        i = fa3Var.b;
                        if (i != 0) {
                            w6f.b(obj3);
                            vp4 vp4Var = (vp4) obj2;
                            o8b o8bVar = (o8b) obj;
                            if (o8bVar instanceof wc9) {
                                throw ((wc9) o8bVar).b;
                            }
                            if (o8bVar instanceof r83) {
                                Object obj4 = ((r83) o8bVar).b;
                                fa3Var.b = 1;
                                return vp4Var.c(obj4, fa3Var) == zz2Var ? zz2Var : mhcVar;
                            }
                            if (!(o8bVar instanceof el4 ? true : o8bVar instanceof sgc)) {
                                throw new yr2();
                            }
                            xpb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                w6f.b(obj3);
                                return mhcVar;
                            }
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                fa3Var = new fa3(this, dz2Var);
                Object obj32 = fa3Var.a;
                i = fa3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                va3 va3Var = (va3) obj2;
                return ((va3Var.h.A() instanceof el4) || (g = va3Var.g(true, dz2Var)) != zz2Var) ? mhcVar : g;
            default:
                gha ghaVar = (gha) obj;
                wra wraVar = (wra) obj2;
                ghaVar.getClass();
                wraVar.h = ghaVar;
                if (wraVar.j) {
                    wraVar.j = false;
                    wraVar.b();
                }
                Object e = wraVar.e(ghaVar.a.a, tra.a, dz2Var);
                return e == zz2Var ? e : mhcVar;
        }
    }
}
