// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bja {
    public final aka a;
    public final aka b;

    public bja(aka akaVar, aka akaVar2) {
        akaVar.getClass();
        akaVar2.getClass();
        this.a = akaVar;
        this.b = akaVar2;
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
    public final Object b(hz2 hz2Var) {
        aja ajaVar;
        int i;
        if (hz2Var instanceof aja) {
            ajaVar = (aja) hz2Var;
            int i2 = ajaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ajaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ajaVar.a;
                i = ajaVar.c;
                c03 c03Var = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    ajaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            f7f.b(obj);
                            return whc.a;
                        }
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                ajaVar.c = 2;
            }
        }
        ajaVar = new aja(this, hz2Var);
        Object obj2 = ajaVar.a;
        i = ajaVar.c;
        c03 c03Var2 = c03.a;
        if (i != 0) {
        }
        ajaVar.c = 2;
    }
}
