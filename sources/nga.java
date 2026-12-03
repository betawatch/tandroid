// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nga {
    public final mha a;
    public final mha b;

    public nga(mha mhaVar, mha mhaVar2) {
        mhaVar.getClass();
        mhaVar2.getClass();
        this.a = mhaVar;
        this.b = mhaVar2;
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
        mga mgaVar;
        int i;
        if (xy2Var instanceof mga) {
            mgaVar = (mga) xy2Var;
            int i2 = mgaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mgaVar.c = i2 - TLObject.FLAG_31;
                Object obj = mgaVar.a;
                i = mgaVar.c;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    mgaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j4f.b(obj);
                            return ffc.a;
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                mgaVar.c = 2;
            }
        }
        mgaVar = new mga(this, xy2Var);
        Object obj2 = mgaVar.a;
        i = mgaVar.c;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        mgaVar.c = 2;
    }
}
