// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qv4 implements hv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hv4 b;
    public final /* synthetic */ Serializable c;

    public qv4(hv4 hv4Var, fp9 fp9Var) {
        this.b = hv4Var;
        this.c = fp9Var;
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
    @Override // hv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v13 v13Var) {
        pv4 pv4Var;
        int i;
        uv4 uv4Var;
        Object obj2;
        int i2;
        ?? r9;
        qv4 qv4Var;
        byte b = this.a;
        Object obj3 = etc.a;
        Object obj4 = r23.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (v13Var instanceof pv4) {
                        pv4Var = (pv4) v13Var;
                        int i3 = pv4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            pv4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = pv4Var.b;
                            i = pv4Var.d;
                            if (i != 0) {
                                blf.b(obj5);
                                hv4 hv4Var = this.b;
                                pv4Var.a = this;
                                pv4Var.d = 1;
                                Object c = hv4Var.c(obj, pv4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    qac.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                qv4 qv4Var2 = pv4Var.a;
                                blf.b(obj5);
                                this = qv4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((fp9) this.c).a = th;
                    throw th;
                }
                pv4Var = new pv4(this, v13Var);
                Object obj52 = pv4Var.b;
                i = pv4Var.d;
            default:
                if (v13Var instanceof uv4) {
                    uv4Var = (uv4) v13Var;
                    int i4 = uv4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        uv4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = uv4Var.b;
                        i2 = uv4Var.c;
                        if (i2 != 0) {
                            blf.b(obj2);
                            yc3 yc3Var = (yc3) this.c;
                            uv4Var.a = this;
                            uv4Var.e = obj;
                            uv4Var.c = 1;
                            obj2 = yc3Var.invoke(obj, uv4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    qac.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                qv4 qv4Var3 = uv4Var.a;
                                blf.b(obj2);
                                qv4Var = qv4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(qv4Var);
                            }
                            obj = uv4Var.e;
                            qv4 qv4Var4 = uv4Var.a;
                            blf.b(obj2);
                            r9 = qv4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            hv4 hv4Var2 = r9.b;
                            uv4Var.a = r9;
                            uv4Var.e = null;
                            uv4Var.c = 2;
                            qv4Var = r9;
                            break;
                        } else {
                            z = false;
                            qv4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                uv4Var = new uv4(this, v13Var);
                obj2 = uv4Var.b;
                i2 = uv4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public qv4(yc3 yc3Var, hv4 hv4Var) {
        this.c = yc3Var;
        this.b = hv4Var;
    }
}
