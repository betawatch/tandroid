// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hma {
    public final ina a;
    public final ina b;

    public hma(ina inaVar, ina inaVar2) {
        inaVar.getClass();
        inaVar2.getClass();
        this.a = inaVar;
        this.b = inaVar2;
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
    public final Object b(oz2 oz2Var) {
        gma gmaVar;
        int i;
        if (oz2Var instanceof gma) {
            gmaVar = (gma) oz2Var;
            int i2 = gmaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gmaVar.c = i2 - TLObject.FLAG_31;
                Object obj = gmaVar.a;
                i = gmaVar.c;
                j03 j03Var = j03.a;
                if (i != 0) {
                    icf.b(obj);
                    gmaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            icf.b(obj);
                            return emc.a;
                        }
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                gmaVar.c = 2;
            }
        }
        gmaVar = new gma(this, oz2Var);
        Object obj2 = gmaVar.a;
        i = gmaVar.c;
        j03 j03Var2 = j03.a;
        if (i != 0) {
        }
        gmaVar.c = 2;
    }
}
