// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uea {
    public final tfa a;
    public final tfa b;

    public uea(tfa tfaVar, tfa tfaVar2) {
        tfaVar.getClass();
        tfaVar2.getClass();
        this.a = tfaVar;
        this.b = tfaVar2;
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
    public final Object b(lx2 lx2Var) {
        tea teaVar;
        int i;
        if (lx2Var instanceof tea) {
            teaVar = (tea) lx2Var;
            int i2 = teaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                teaVar.c = i2 - TLObject.FLAG_31;
                Object obj = teaVar.a;
                i = teaVar.c;
                gy2 gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    teaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            e2f.b(obj);
                            return edc.a;
                        }
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                teaVar.c = 2;
            }
        }
        teaVar = new tea(this, lx2Var);
        Object obj2 = teaVar.a;
        i = teaVar.c;
        gy2 gy2Var2 = gy2.a;
        if (i != 0) {
        }
        teaVar.c = 2;
    }
}
