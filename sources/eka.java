// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class eka {
    public final dla a;
    public final dla b;

    public eka(dla dlaVar, dla dlaVar2) {
        dlaVar.getClass();
        dlaVar2.getClass();
        this.a = dlaVar;
        this.b = dlaVar2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double doubleValue = d.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double doubleValue2 = d2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r5.b.a(r0) != r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5.a.a(r0) != r4) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(rz2 rz2Var) {
        dka dkaVar;
        int i;
        if (rz2Var instanceof dka) {
            dkaVar = (dka) rz2Var;
            int i2 = dkaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dkaVar.c = i2 - TLObject.FLAG_31;
                Object obj = dkaVar.a;
                i = dkaVar.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    q8f.b(obj);
                    dkaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            q8f.b(obj);
                            return fjc.a;
                        }
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                dkaVar.c = 2;
            }
        }
        dkaVar = new dka(this, rz2Var);
        Object obj2 = dkaVar.a;
        i = dkaVar.c;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        dkaVar.c = 2;
    }
}
