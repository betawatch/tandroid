// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class op4 implements fp4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fp4 b;
    public final /* synthetic */ Serializable c;

    public op4(fp4 fp4Var, yd9 yd9Var) {
        this.b = fp4Var;
        this.c = yd9Var;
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
    @Override // fp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        np4 np4Var;
        int i;
        tp4 tp4Var;
        Object obj2;
        int i2;
        ?? r9;
        op4 op4Var;
        byte b = this.a;
        Object obj3 = ffc.a;
        Object obj4 = sz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (wy2Var instanceof np4) {
                        np4Var = (np4) wy2Var;
                        int i3 = np4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            np4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = np4Var.b;
                            i = np4Var.d;
                            if (i != 0) {
                                j4f.b(obj5);
                                fp4 fp4Var = this.b;
                                np4Var.a = this;
                                np4Var.d = 1;
                                Object c = fp4Var.c(obj, np4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                op4 op4Var2 = np4Var.a;
                                j4f.b(obj5);
                                this = op4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((yd9) this.c).a = th;
                    throw th;
                }
                np4Var = new np4(this, wy2Var);
                Object obj52 = np4Var.b;
                i = np4Var.d;
            default:
                if (wy2Var instanceof tp4) {
                    tp4Var = (tp4) wy2Var;
                    int i4 = tp4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        tp4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = tp4Var.b;
                        i2 = tp4Var.c;
                        if (i2 != 0) {
                            j4f.b(obj2);
                            u93 u93Var = (u93) this.c;
                            tp4Var.a = this;
                            tp4Var.e = obj;
                            tp4Var.c = 1;
                            obj2 = u93Var.invoke(obj, tp4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                op4 op4Var3 = tp4Var.a;
                                j4f.b(obj2);
                                op4Var = op4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(op4Var);
                            }
                            obj = tp4Var.e;
                            op4 op4Var4 = tp4Var.a;
                            j4f.b(obj2);
                            r9 = op4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            fp4 fp4Var2 = r9.b;
                            tp4Var.a = r9;
                            tp4Var.e = null;
                            tp4Var.c = 2;
                            op4Var = r9;
                            break;
                        } else {
                            z = false;
                            op4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                tp4Var = new tp4(this, wy2Var);
                obj2 = tp4Var.b;
                i2 = tp4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public op4(u93 u93Var, fp4 fp4Var) {
        this.c = u93Var;
        this.b = fp4Var;
    }
}
