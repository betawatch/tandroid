// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gsa {
    public final hta a;
    public final hta b;

    public gsa(hta htaVar, hta htaVar2) {
        htaVar.getClass();
        htaVar2.getClass();
        this.a = htaVar;
        this.b = htaVar2;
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
    public final Object b(w03 w03Var) {
        fsa fsaVar;
        int i;
        if (w03Var instanceof fsa) {
            fsaVar = (fsa) w03Var;
            int i2 = fsaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fsaVar.c = i2 - TLObject.FLAG_31;
                Object obj = fsaVar.a;
                i = fsaVar.c;
                r13 r13Var = r13.a;
                if (i != 0) {
                    wjf.b(obj);
                    fsaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            wjf.b(obj);
                            return fsc.a;
                        }
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                fsaVar.c = 2;
            }
        }
        fsaVar = new fsa(this, w03Var);
        Object obj2 = fsaVar.a;
        i = fsaVar.c;
        r13 r13Var2 = r13.a;
        if (i != 0) {
        }
        fsaVar.c = 2;
    }
}
