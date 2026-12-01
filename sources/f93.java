// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f93 implements mo4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        e93 e93Var;
        int i;
        Object g;
        byte b = this.a;
        lec lecVar = lec.a;
        zy2 zy2Var = zy2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (dy2Var instanceof e93) {
                    e93Var = (e93) dy2Var;
                    int i2 = e93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        e93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = e93Var.a;
                        i = e93Var.b;
                        if (i != 0) {
                            m3f.b(obj3);
                            mo4 mo4Var = (mo4) obj2;
                            h5b h5bVar = (h5b) obj;
                            if (h5bVar instanceof s99) {
                                throw ((s99) h5bVar).b;
                            }
                            if (h5bVar instanceof q73) {
                                Object obj4 = ((q73) h5bVar).b;
                                e93Var.b = 1;
                                return mo4Var.c(obj4, e93Var) == zy2Var ? zy2Var : lecVar;
                            }
                            if (!(h5bVar instanceof tj4 ? true : h5bVar instanceof tdc)) {
                                throw new cr2();
                            }
                            rmb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                m3f.b(obj3);
                                return lecVar;
                            }
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                e93Var = new e93(this, dy2Var);
                Object obj32 = e93Var.a;
                i = e93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                u93 u93Var = (u93) obj2;
                return ((u93Var.h.v() instanceof tj4) || (g = u93Var.g(true, dy2Var)) != zy2Var) ? lecVar : g;
            default:
                mea meaVar = (mea) obj;
                yoa yoaVar = (yoa) obj2;
                meaVar.getClass();
                yoaVar.h = meaVar;
                if (yoaVar.j) {
                    yoaVar.j = false;
                    yoaVar.b();
                }
                Object e = yoaVar.e(meaVar.a.a, voa.a, dy2Var);
                return e == zy2Var ? e : lecVar;
        }
    }
}
