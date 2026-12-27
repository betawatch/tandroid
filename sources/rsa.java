// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rsa {
    public final qta a;
    public final qta b;

    public rsa(qta qtaVar, qta qtaVar2) {
        qtaVar.getClass();
        qtaVar2.getClass();
        this.a = qtaVar;
        this.b = qtaVar2;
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
    public final Object b(p13 p13Var) {
        qsa qsaVar;
        int i;
        if (p13Var instanceof qsa) {
            qsaVar = (qsa) p13Var;
            int i2 = qsaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qsaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qsaVar.a;
                i = qsaVar.c;
                k23 k23Var = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    qsaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            c4h.b(obj);
                            return fce.a;
                        }
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                qsaVar.c = 2;
            }
        }
        qsaVar = new qsa(this, p13Var);
        Object obj2 = qsaVar.a;
        i = qsaVar.c;
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
        qsaVar.c = 2;
    }
}
