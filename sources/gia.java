// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gia {
    public final fja a;
    public final fja b;

    public gia(fja fjaVar, fja fjaVar2) {
        fjaVar.getClass();
        fjaVar2.getClass();
        this.a = fjaVar;
        this.b = fjaVar2;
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
    public final Object b(cz2 cz2Var) {
        fia fiaVar;
        int i;
        if (cz2Var instanceof fia) {
            fiaVar = (fia) cz2Var;
            int i2 = fiaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fiaVar.c = i2 - TLObject.FLAG_31;
                Object obj = fiaVar.a;
                i = fiaVar.c;
                xz2 xz2Var = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    fiaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            i6f.b(obj);
                            return chc.a;
                        }
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                fiaVar.c = 2;
            }
        }
        fiaVar = new fia(this, cz2Var);
        Object obj2 = fiaVar.a;
        i = fiaVar.c;
        xz2 xz2Var2 = xz2.a;
        if (i != 0) {
        }
        fiaVar.c = 2;
    }
}
