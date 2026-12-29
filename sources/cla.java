// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cla {
    public final bma a;
    public final bma b;

    public cla(bma bmaVar, bma bmaVar2) {
        bmaVar.getClass();
        bmaVar2.getClass();
        this.a = bmaVar;
        this.b = bmaVar2;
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
    public final Object b(xy2 xy2Var) {
        bla blaVar;
        int i;
        if (xy2Var instanceof bla) {
            blaVar = (bla) xy2Var;
            int i2 = blaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                blaVar.c = i2 - TLObject.FLAG_31;
                Object obj = blaVar.a;
                i = blaVar.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    wzh.b(obj);
                    blaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            wzh.b(obj);
                            return a8f.a;
                        }
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                blaVar.c = 2;
            }
        }
        blaVar = new bla(this, xy2Var);
        Object obj2 = blaVar.a;
        i = blaVar.c;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        blaVar.c = 2;
    }
}
