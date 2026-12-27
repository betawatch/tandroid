// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lv4 implements cv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cv4 b;
    public final /* synthetic */ Serializable c;

    public lv4(cv4 cv4Var, ap9 ap9Var) {
        this.b = cv4Var;
        this.c = ap9Var;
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
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, o13 o13Var) {
        kv4 kv4Var;
        int i;
        pv4 pv4Var;
        Object obj2;
        int i2;
        ?? r9;
        lv4 lv4Var;
        byte b = this.a;
        Object obj3 = fce.a;
        Object obj4 = k23.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (o13Var instanceof kv4) {
                        kv4Var = (kv4) o13Var;
                        int i3 = kv4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            kv4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = kv4Var.b;
                            i = kv4Var.d;
                            if (i != 0) {
                                c4h.b(obj5);
                                cv4 cv4Var = this.b;
                                kv4Var.a = this;
                                kv4Var.d = 1;
                                Object c = cv4Var.c(obj, kv4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                lv4 lv4Var2 = kv4Var.a;
                                c4h.b(obj5);
                                this = lv4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((ap9) this.c).a = th;
                    throw th;
                }
                kv4Var = new kv4(this, o13Var);
                Object obj52 = kv4Var.b;
                i = kv4Var.d;
            default:
                if (o13Var instanceof pv4) {
                    pv4Var = (pv4) o13Var;
                    int i4 = pv4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        pv4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = pv4Var.b;
                        i2 = pv4Var.c;
                        if (i2 != 0) {
                            c4h.b(obj2);
                            rc3 rc3Var = (rc3) this.c;
                            pv4Var.a = this;
                            pv4Var.e = obj;
                            pv4Var.c = 1;
                            obj2 = rc3Var.invoke(obj, pv4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                lv4 lv4Var3 = pv4Var.a;
                                c4h.b(obj2);
                                lv4Var = lv4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(lv4Var);
                            }
                            obj = pv4Var.e;
                            lv4 lv4Var4 = pv4Var.a;
                            c4h.b(obj2);
                            r9 = lv4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            cv4 cv4Var2 = r9.b;
                            pv4Var.a = r9;
                            pv4Var.e = null;
                            pv4Var.c = 2;
                            lv4Var = r9;
                            break;
                        } else {
                            z = false;
                            lv4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                pv4Var = new pv4(this, o13Var);
                obj2 = pv4Var.b;
                i2 = pv4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public lv4(rc3 rc3Var, cv4 cv4Var) {
        this.c = rc3Var;
        this.b = cv4Var;
    }
}
