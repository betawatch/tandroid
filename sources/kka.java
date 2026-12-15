// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kka {
    public final jla a;
    public final jla b;

    public kka(jla jlaVar, jla jlaVar2) {
        jlaVar.getClass();
        jlaVar2.getClass();
        this.a = jlaVar;
        this.b = jlaVar2;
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
        jka jkaVar;
        int i;
        if (rz2Var instanceof jka) {
            jkaVar = (jka) rz2Var;
            int i2 = jkaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jkaVar.c = i2 - TLObject.FLAG_31;
                Object obj = jkaVar.a;
                i = jkaVar.c;
                m03 m03Var = m03.a;
                if (i != 0) {
                    e9f.b(obj);
                    jkaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            e9f.b(obj);
                            return qjc.a;
                        }
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                jkaVar.c = 2;
            }
        }
        jkaVar = new jka(this, rz2Var);
        Object obj2 = jkaVar.a;
        i = jkaVar.c;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        jkaVar.c = 2;
    }
}
