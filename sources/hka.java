// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hka {
    public final gla a;
    public final gla b;

    public hka(gla glaVar, gla glaVar2) {
        glaVar.getClass();
        glaVar2.getClass();
        this.a = glaVar;
        this.b = glaVar2;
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
        gka gkaVar;
        int i;
        if (rz2Var instanceof gka) {
            gkaVar = (gka) rz2Var;
            int i2 = gkaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gkaVar.c = i2 - TLObject.FLAG_31;
                Object obj = gkaVar.a;
                i = gkaVar.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    a9f.b(obj);
                    gkaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            a9f.b(obj);
                            return mjc.a;
                        }
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                gkaVar.c = 2;
            }
        }
        gkaVar = new gka(this, rz2Var);
        Object obj2 = gkaVar.a;
        i = gkaVar.c;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        gkaVar.c = 2;
    }
}
