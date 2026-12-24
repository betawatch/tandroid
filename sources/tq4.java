// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tq4 implements kq4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kq4 b;
    public final /* synthetic */ Serializable c;

    public tq4(kq4 kq4Var, mj9 mj9Var) {
        this.b = kq4Var;
        this.c = mj9Var;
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
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, nz2 nz2Var) {
        sq4 sq4Var;
        int i;
        yq4 yq4Var;
        Object obj2;
        int i2;
        ?? r9;
        tq4 tq4Var;
        byte b = this.a;
        Object obj3 = emc.a;
        Object obj4 = j03.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (nz2Var instanceof sq4) {
                        sq4Var = (sq4) nz2Var;
                        int i3 = sq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            sq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = sq4Var.b;
                            i = sq4Var.d;
                            if (i != 0) {
                                icf.b(obj5);
                                kq4 kq4Var = this.b;
                                sq4Var.a = this;
                                sq4Var.d = 1;
                                Object c = kq4Var.c(obj, sq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    cub.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                tq4 tq4Var2 = sq4Var.a;
                                icf.b(obj5);
                                this = tq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((mj9) this.c).a = th;
                    throw th;
                }
                sq4Var = new sq4(this, nz2Var);
                Object obj52 = sq4Var.b;
                i = sq4Var.d;
            default:
                if (nz2Var instanceof yq4) {
                    yq4Var = (yq4) nz2Var;
                    int i4 = yq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        yq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = yq4Var.b;
                        i2 = yq4Var.c;
                        if (i2 != 0) {
                            icf.b(obj2);
                            la3 la3Var = (la3) this.c;
                            yq4Var.a = this;
                            yq4Var.e = obj;
                            yq4Var.c = 1;
                            obj2 = la3Var.invoke(obj, yq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    cub.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                tq4 tq4Var3 = yq4Var.a;
                                icf.b(obj2);
                                tq4Var = tq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(tq4Var);
                            }
                            obj = yq4Var.e;
                            tq4 tq4Var4 = yq4Var.a;
                            icf.b(obj2);
                            r9 = tq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            kq4 kq4Var2 = r9.b;
                            yq4Var.a = r9;
                            yq4Var.e = null;
                            yq4Var.c = 2;
                            tq4Var = r9;
                            break;
                        } else {
                            z = false;
                            tq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                yq4Var = new yq4(this, nz2Var);
                obj2 = yq4Var.b;
                i2 = yq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public tq4(la3 la3Var, kq4 kq4Var) {
        this.c = la3Var;
        this.b = kq4Var;
    }
}
