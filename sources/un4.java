// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class un4 implements kn4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kn4 b;
    public final /* synthetic */ Serializable c;

    public un4(kn4 kn4Var, xa9 xa9Var) {
        this.b = kn4Var;
        this.c = xa9Var;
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
    @Override // kn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, ix2 ix2Var) {
        tn4 tn4Var;
        int i;
        zn4 zn4Var;
        Object obj2;
        int i2;
        ?? r9;
        un4 un4Var;
        byte b = this.a;
        Object obj3 = xbc.a;
        Object obj4 = ey2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (ix2Var instanceof tn4) {
                        tn4Var = (tn4) ix2Var;
                        int i3 = tn4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            tn4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = tn4Var.b;
                            i = tn4Var.d;
                            if (i != 0) {
                                k0f.b(obj5);
                                kn4 kn4Var = this.b;
                                tn4Var.a = this;
                                tn4Var.d = 1;
                                Object c = kn4Var.c(obj, tn4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                un4 un4Var2 = tn4Var.a;
                                k0f.b(obj5);
                                this = un4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((xa9) this.c).a = th;
                    throw th;
                }
                tn4Var = new tn4(this, ix2Var);
                Object obj52 = tn4Var.b;
                i = tn4Var.d;
            default:
                if (ix2Var instanceof zn4) {
                    zn4Var = (zn4) ix2Var;
                    int i4 = zn4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        zn4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = zn4Var.b;
                        i2 = zn4Var.c;
                        if (i2 != 0) {
                            k0f.b(obj2);
                            e83 e83Var = (e83) this.c;
                            zn4Var.a = this;
                            zn4Var.e = obj;
                            zn4Var.c = 1;
                            obj2 = e83Var.invoke(obj, zn4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                un4 un4Var3 = zn4Var.a;
                                k0f.b(obj2);
                                un4Var = un4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(un4Var);
                            }
                            obj = zn4Var.e;
                            un4 un4Var4 = zn4Var.a;
                            k0f.b(obj2);
                            r9 = un4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            kn4 kn4Var2 = r9.b;
                            zn4Var.a = r9;
                            zn4Var.e = null;
                            zn4Var.c = 2;
                            un4Var = r9;
                            break;
                        } else {
                            z = false;
                            un4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                zn4Var = new zn4(this, ix2Var);
                obj2 = zn4Var.b;
                i2 = zn4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public un4(e83 e83Var, kn4 kn4Var) {
        this.c = e83Var;
        this.b = kn4Var;
    }
}
