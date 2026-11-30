// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oda {
    public final nea a;
    public final nea b;

    public oda(nea neaVar, nea neaVar2) {
        neaVar.getClass();
        neaVar2.getClass();
        this.a = neaVar;
        this.b = neaVar2;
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
    public final Object b(jx2 jx2Var) {
        nda ndaVar;
        int i;
        if (jx2Var instanceof nda) {
            ndaVar = (nda) jx2Var;
            int i2 = ndaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ndaVar.c = i2 - TLObject.FLAG_31;
                Object obj = ndaVar.a;
                i = ndaVar.c;
                ey2 ey2Var = ey2.a;
                if (i != 0) {
                    k0f.b(obj);
                    ndaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            k0f.b(obj);
                            return xbc.a;
                        }
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                ndaVar.c = 2;
            }
        }
        ndaVar = new nda(this, jx2Var);
        Object obj2 = ndaVar.a;
        i = ndaVar.c;
        ey2 ey2Var2 = ey2.a;
        if (i != 0) {
        }
        ndaVar.c = 2;
    }
}
