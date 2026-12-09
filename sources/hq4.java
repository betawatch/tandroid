// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hq4 implements xp4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xp4 b;
    public final /* synthetic */ Serializable c;

    public hq4(xp4 xp4Var, sg9 sg9Var) {
        this.b = xp4Var;
        this.c = sg9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r11.c(r10, r0) == r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r11 != r3) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // xp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, gz2 gz2Var) {
        gq4 gq4Var;
        int i;
        lq4 lq4Var;
        Object obj2;
        int i2;
        ?? r9;
        hq4 hq4Var;
        byte b = this.a;
        Object obj3 = whc.a;
        Object obj4 = c03.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (gz2Var instanceof gq4) {
                        gq4Var = (gq4) gz2Var;
                        int i3 = gq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            gq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = gq4Var.b;
                            i = gq4Var.d;
                            if (i != 0) {
                                f7f.b(obj5);
                                xp4 xp4Var = this.b;
                                gq4Var.a = this;
                                gq4Var.d = 1;
                                Object c = xp4Var.c(obj, gq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                hq4 hq4Var2 = gq4Var.a;
                                f7f.b(obj5);
                                this = hq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((sg9) this.c).a = th;
                    throw th;
                }
                gq4Var = new gq4(this, gz2Var);
                Object obj52 = gq4Var.b;
                i = gq4Var.d;
            default:
                if (gz2Var instanceof lq4) {
                    lq4Var = (lq4) gz2Var;
                    int i4 = lq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        lq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = lq4Var.b;
                        i2 = lq4Var.c;
                        if (i2 != 0) {
                            f7f.b(obj2);
                            ea3 ea3Var = (ea3) this.c;
                            lq4Var.a = this;
                            lq4Var.e = obj;
                            lq4Var.c = 1;
                            obj2 = ea3Var.invoke(obj, lq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                hq4 hq4Var3 = lq4Var.a;
                                f7f.b(obj2);
                                hq4Var = hq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(hq4Var);
                            }
                            obj = lq4Var.e;
                            hq4 hq4Var4 = lq4Var.a;
                            f7f.b(obj2);
                            r9 = hq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            xp4 xp4Var2 = r9.b;
                            lq4Var.a = r9;
                            lq4Var.e = null;
                            lq4Var.c = 2;
                            hq4Var = r9;
                            break;
                        } else {
                            z = false;
                            hq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                lq4Var = new lq4(this, gz2Var);
                obj2 = lq4Var.b;
                i2 = lq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public hq4(ea3 ea3Var, xp4 xp4Var) {
        this.c = ea3Var;
        this.b = xp4Var;
    }
}
