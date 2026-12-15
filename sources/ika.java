// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ika {
    public final hla a;
    public final hla b;

    public ika(hla hlaVar, hla hlaVar2) {
        hlaVar.getClass();
        hlaVar2.getClass();
        this.a = hlaVar;
        this.b = hlaVar2;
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
        hka hkaVar;
        int i;
        if (rz2Var instanceof hka) {
            hkaVar = (hka) rz2Var;
            int i2 = hkaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hkaVar.c = i2 - TLObject.FLAG_31;
                Object obj = hkaVar.a;
                i = hkaVar.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    hkaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            c9f.b(obj);
                            return ojc.a;
                        }
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                hkaVar.c = 2;
            }
        }
        hkaVar = new hka(this, rz2Var);
        Object obj2 = hkaVar.a;
        i = hkaVar.c;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        hkaVar.c = 2;
    }
}
