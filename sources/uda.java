// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uda {
    public final tea a;
    public final tea b;

    public uda(tea teaVar, tea teaVar2) {
        teaVar.getClass();
        teaVar2.getClass();
        this.a = teaVar;
        this.b = teaVar2;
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
    public final Object b(gy2 gy2Var) {
        tda tdaVar;
        int i;
        if (gy2Var instanceof tda) {
            tdaVar = (tda) gy2Var;
            int i2 = tdaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tdaVar.c = i2 - TLObject.FLAG_31;
                Object obj = tdaVar.a;
                i = tdaVar.c;
                bz2 bz2Var = bz2.a;
                if (i != 0) {
                    w0f.b(obj);
                    tdaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            w0f.b(obj);
                            return icc.a;
                        }
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                tdaVar.c = 2;
            }
        }
        tdaVar = new tda(this, gy2Var);
        Object obj2 = tdaVar.a;
        i = tdaVar.c;
        bz2 bz2Var2 = bz2.a;
        if (i != 0) {
        }
        tdaVar.c = 2;
    }
}
