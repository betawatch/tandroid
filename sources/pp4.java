// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pp4 implements gp4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gp4 b;
    public final /* synthetic */ Serializable c;

    public pp4(gp4 gp4Var, zd9 zd9Var) {
        this.b = gp4Var;
        this.c = zd9Var;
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
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        op4 op4Var;
        int i;
        up4 up4Var;
        Object obj2;
        int i2;
        ?? r9;
        pp4 pp4Var;
        byte b = this.a;
        Object obj3 = gfc.a;
        Object obj4 = sz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (wy2Var instanceof op4) {
                        op4Var = (op4) wy2Var;
                        int i3 = op4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            op4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = op4Var.b;
                            i = op4Var.d;
                            if (i != 0) {
                                k4f.b(obj5);
                                gp4 gp4Var = this.b;
                                op4Var.a = this;
                                op4Var.d = 1;
                                Object c = gp4Var.c(obj, op4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                pp4 pp4Var2 = op4Var.a;
                                k4f.b(obj5);
                                this = pp4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((zd9) this.c).a = th;
                    throw th;
                }
                op4Var = new op4(this, wy2Var);
                Object obj52 = op4Var.b;
                i = op4Var.d;
            default:
                if (wy2Var instanceof up4) {
                    up4Var = (up4) wy2Var;
                    int i4 = up4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        up4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = up4Var.b;
                        i2 = up4Var.c;
                        if (i2 != 0) {
                            k4f.b(obj2);
                            u93 u93Var = (u93) this.c;
                            up4Var.a = this;
                            up4Var.e = obj;
                            up4Var.c = 1;
                            obj2 = u93Var.invoke(obj, up4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                pp4 pp4Var3 = up4Var.a;
                                k4f.b(obj2);
                                pp4Var = pp4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(pp4Var);
                            }
                            obj = up4Var.e;
                            pp4 pp4Var4 = up4Var.a;
                            k4f.b(obj2);
                            r9 = pp4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            gp4 gp4Var2 = r9.b;
                            up4Var.a = r9;
                            up4Var.e = null;
                            up4Var.c = 2;
                            pp4Var = r9;
                            break;
                        } else {
                            z = false;
                            pp4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                up4Var = new up4(this, wy2Var);
                obj2 = up4Var.b;
                i2 = up4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public pp4(u93 u93Var, gp4 gp4Var) {
        this.c = u93Var;
        this.b = gp4Var;
    }
}
