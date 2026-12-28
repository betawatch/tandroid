// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hja {
    public final gka a;
    public final gka b;

    public hja(gka gkaVar, gka gkaVar2) {
        gkaVar.getClass();
        gkaVar2.getClass();
        this.a = gkaVar;
        this.b = gkaVar2;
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
    public final Object b(vy2 vy2Var) {
        gja gjaVar;
        int i;
        if (vy2Var instanceof gja) {
            gjaVar = (gja) vy2Var;
            int i2 = gjaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gjaVar.c = i2 - TLObject.FLAG_31;
                Object obj = gjaVar.a;
                i = gjaVar.c;
                qz2 qz2Var = qz2.a;
                if (i != 0) {
                    gwh.b(obj);
                    gjaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            gwh.b(obj);
                            return j4f.a;
                        }
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                gjaVar.c = 2;
            }
        }
        gjaVar = new gja(this, vy2Var);
        Object obj2 = gjaVar.a;
        i = gjaVar.c;
        qz2 qz2Var2 = qz2.a;
        if (i != 0) {
        }
        gjaVar.c = 2;
    }
}
