// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mv4 implements dv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dv4 b;
    public final /* synthetic */ Serializable c;

    public mv4(dv4 dv4Var, zp9 zp9Var) {
        this.b = dv4Var;
        this.c = zp9Var;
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
    @Override // dv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, p13 p13Var) {
        lv4 lv4Var;
        int i;
        qv4 qv4Var;
        Object obj2;
        int i2;
        ?? r9;
        mv4 mv4Var;
        byte b = this.a;
        Object obj3 = rde.a;
        Object obj4 = l23.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (p13Var instanceof lv4) {
                        lv4Var = (lv4) p13Var;
                        int i3 = lv4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            lv4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = lv4Var.b;
                            i = lv4Var.d;
                            if (i != 0) {
                                q5h.b(obj5);
                                dv4 dv4Var = this.b;
                                lv4Var.a = this;
                                lv4Var.d = 1;
                                Object c = dv4Var.c(obj, lv4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    dld.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mv4 mv4Var2 = lv4Var.a;
                                q5h.b(obj5);
                                this = mv4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((zp9) this.c).a = th;
                    throw th;
                }
                lv4Var = new lv4(this, p13Var);
                Object obj52 = lv4Var.b;
                i = lv4Var.d;
            default:
                if (p13Var instanceof qv4) {
                    qv4Var = (qv4) p13Var;
                    int i4 = qv4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        qv4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = qv4Var.b;
                        i2 = qv4Var.c;
                        if (i2 != 0) {
                            q5h.b(obj2);
                            sc3 sc3Var = (sc3) this.c;
                            qv4Var.a = this;
                            qv4Var.e = obj;
                            qv4Var.c = 1;
                            obj2 = sc3Var.invoke(obj, qv4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    dld.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mv4 mv4Var3 = qv4Var.a;
                                q5h.b(obj2);
                                mv4Var = mv4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(mv4Var);
                            }
                            obj = qv4Var.e;
                            mv4 mv4Var4 = qv4Var.a;
                            q5h.b(obj2);
                            r9 = mv4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            dv4 dv4Var2 = r9.b;
                            qv4Var.a = r9;
                            qv4Var.e = null;
                            qv4Var.c = 2;
                            mv4Var = r9;
                            break;
                        } else {
                            z = false;
                            mv4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                qv4Var = new qv4(this, p13Var);
                obj2 = qv4Var.b;
                i2 = qv4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public mv4(sc3 sc3Var, dv4 dv4Var) {
        this.c = sc3Var;
        this.b = dv4Var;
    }
}
