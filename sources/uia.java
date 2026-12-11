// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uia {
    public final tja a;
    public final tja b;

    public uia(tja tjaVar, tja tjaVar2) {
        tjaVar.getClass();
        tjaVar2.getClass();
        this.a = tjaVar;
        this.b = tjaVar2;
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
    public final Object b(ez2 ez2Var) {
        tia tiaVar;
        int i;
        if (ez2Var instanceof tia) {
            tiaVar = (tia) ez2Var;
            int i2 = tiaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tiaVar.c = i2 - TLObject.FLAG_31;
                Object obj = tiaVar.a;
                i = tiaVar.c;
                zz2 zz2Var = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    tiaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            w6f.b(obj);
                            return mhc.a;
                        }
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                tiaVar.c = 2;
            }
        }
        tiaVar = new tia(this, ez2Var);
        Object obj2 = tiaVar.a;
        i = tiaVar.c;
        zz2 zz2Var2 = zz2.a;
        if (i != 0) {
        }
        tiaVar.c = 2;
    }
}
