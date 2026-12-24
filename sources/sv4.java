// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sv4 implements jv4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jv4 b;
    public final /* synthetic */ Serializable c;

    public sv4(jv4 jv4Var, fq9 fq9Var) {
        this.b = jv4Var;
        this.c = fq9Var;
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
    @Override // jv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, x13 x13Var) {
        rv4 rv4Var;
        int i;
        wv4 wv4Var;
        Object obj2;
        int i2;
        ?? r9;
        sv4 sv4Var;
        byte b = this.a;
        Object obj3 = nuc.a;
        Object obj4 = t23.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (x13Var instanceof rv4) {
                        rv4Var = (rv4) x13Var;
                        int i3 = rv4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            rv4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = rv4Var.b;
                            i = rv4Var.d;
                            if (i != 0) {
                                jmf.b(obj5);
                                jv4 jv4Var = this.b;
                                rv4Var.a = this;
                                rv4Var.d = 1;
                                Object c = jv4Var.c(obj, rv4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                sv4 sv4Var2 = rv4Var.a;
                                jmf.b(obj5);
                                this = sv4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((fq9) this.c).a = th;
                    throw th;
                }
                rv4Var = new rv4(this, x13Var);
                Object obj52 = rv4Var.b;
                i = rv4Var.d;
            default:
                if (x13Var instanceof wv4) {
                    wv4Var = (wv4) x13Var;
                    int i4 = wv4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        wv4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = wv4Var.b;
                        i2 = wv4Var.c;
                        if (i2 != 0) {
                            jmf.b(obj2);
                            ad3 ad3Var = (ad3) this.c;
                            wv4Var.a = this;
                            wv4Var.e = obj;
                            wv4Var.c = 1;
                            obj2 = ad3Var.invoke(obj, wv4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                sv4 sv4Var3 = wv4Var.a;
                                jmf.b(obj2);
                                sv4Var = sv4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(sv4Var);
                            }
                            obj = wv4Var.e;
                            sv4 sv4Var4 = wv4Var.a;
                            jmf.b(obj2);
                            r9 = sv4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            jv4 jv4Var2 = r9.b;
                            wv4Var.a = r9;
                            wv4Var.e = null;
                            wv4Var.c = 2;
                            sv4Var = r9;
                            break;
                        } else {
                            z = false;
                            sv4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                wv4Var = new wv4(this, x13Var);
                obj2 = wv4Var.b;
                i2 = wv4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public sv4(ad3 ad3Var, jv4 jv4Var) {
        this.c = ad3Var;
        this.b = jv4Var;
    }
}
