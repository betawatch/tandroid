// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bq4 implements rp4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rp4 b;
    public final /* synthetic */ Serializable c;

    public bq4(rp4 rp4Var, of9 of9Var) {
        this.b = rp4Var;
        this.c = of9Var;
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
    @Override // rp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, bz2 bz2Var) {
        aq4 aq4Var;
        int i;
        fq4 fq4Var;
        Object obj2;
        int i2;
        ?? r9;
        bq4 bq4Var;
        byte b = this.a;
        Object obj3 = chc.a;
        Object obj4 = xz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (bz2Var instanceof aq4) {
                        aq4Var = (aq4) bz2Var;
                        int i3 = aq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            aq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = aq4Var.b;
                            i = aq4Var.d;
                            if (i != 0) {
                                i6f.b(obj5);
                                rp4 rp4Var = this.b;
                                aq4Var.a = this;
                                aq4Var.d = 1;
                                Object c = rp4Var.c(obj, aq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                bq4 bq4Var2 = aq4Var.a;
                                i6f.b(obj5);
                                this = bq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((of9) this.c).a = th;
                    throw th;
                }
                aq4Var = new aq4(this, bz2Var);
                Object obj52 = aq4Var.b;
                i = aq4Var.d;
            default:
                if (bz2Var instanceof fq4) {
                    fq4Var = (fq4) bz2Var;
                    int i4 = fq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        fq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = fq4Var.b;
                        i2 = fq4Var.c;
                        if (i2 != 0) {
                            i6f.b(obj2);
                            z93 z93Var = (z93) this.c;
                            fq4Var.a = this;
                            fq4Var.e = obj;
                            fq4Var.c = 1;
                            obj2 = z93Var.invoke(obj, fq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                bq4 bq4Var3 = fq4Var.a;
                                i6f.b(obj2);
                                bq4Var = bq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(bq4Var);
                            }
                            obj = fq4Var.e;
                            bq4 bq4Var4 = fq4Var.a;
                            i6f.b(obj2);
                            r9 = bq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            rp4 rp4Var2 = r9.b;
                            fq4Var.a = r9;
                            fq4Var.e = null;
                            fq4Var.c = 2;
                            bq4Var = r9;
                            break;
                        } else {
                            z = false;
                            bq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                fq4Var = new fq4(this, bz2Var);
                obj2 = fq4Var.b;
                i2 = fq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public bq4(z93 z93Var, rp4 rp4Var) {
        this.c = z93Var;
        this.b = rp4Var;
    }
}
