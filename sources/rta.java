// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rta {
    public final qua a;
    public final qua b;

    public rta(qua quaVar, qua quaVar2) {
        quaVar.getClass();
        quaVar2.getClass();
        this.a = quaVar;
        this.b = quaVar2;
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
    public final Object b(q13 q13Var) {
        qta qtaVar;
        int i;
        if (q13Var instanceof qta) {
            qtaVar = (qta) q13Var;
            int i2 = qtaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qtaVar.c = i2 - TLObject.FLAG_31;
                Object obj = qtaVar.a;
                i = qtaVar.c;
                l23 l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    qtaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            q5h.b(obj);
                            return rde.a;
                        }
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                qtaVar.c = 2;
            }
        }
        qtaVar = new qta(this, q13Var);
        Object obj2 = qtaVar.a;
        i = qtaVar.c;
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
        qtaVar.c = 2;
    }
}
