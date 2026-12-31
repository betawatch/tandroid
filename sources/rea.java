// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rea {
    public final qfa a;
    public final qfa b;

    public rea(qfa qfaVar, qfa qfaVar2) {
        qfaVar.getClass();
        qfaVar2.getClass();
        this.a = qfaVar;
        this.b = qfaVar2;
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
    public final Object b(ix2 ix2Var) {
        qea qeaVar;
        int i;
        if (ix2Var instanceof qea) {
            qeaVar = (qea) ix2Var;
            int i2 = qeaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qeaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qeaVar.a;
                i = qeaVar.c;
                dy2 dy2Var = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    qeaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            x7i.b(obj);
                            return fgf.a;
                        }
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                qeaVar.c = 2;
            }
        }
        qeaVar = new qea(this, ix2Var);
        Object obj2 = qeaVar.a;
        i = qeaVar.c;
        dy2 dy2Var2 = dy2.a;
        if (i != 0) {
        }
        qeaVar.c = 2;
    }
}
