// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uq4 implements kq4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kq4 b;
    public final /* synthetic */ Serializable c;

    public uq4(kq4 kq4Var, oh9 oh9Var) {
        this.b = kq4Var;
        this.c = oh9Var;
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
    public final Object c(Object obj, qz2 qz2Var) {
        tq4 tq4Var;
        int i;
        yq4 yq4Var;
        Object obj2;
        int i2;
        ?? r9;
        uq4 uq4Var;
        byte b = this.a;
        Object obj3 = mjc.a;
        Object obj4 = m03.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (qz2Var instanceof tq4) {
                        tq4Var = (tq4) qz2Var;
                        int i3 = tq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            tq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = tq4Var.b;
                            i = tq4Var.d;
                            if (i != 0) {
                                a9f.b(obj5);
                                kq4 kq4Var = this.b;
                                tq4Var.a = this;
                                tq4Var.d = 1;
                                Object c = kq4Var.c(obj, tq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    prb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                uq4 uq4Var2 = tq4Var.a;
                                a9f.b(obj5);
                                this = uq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((oh9) this.c).a = th;
                    throw th;
                }
                tq4Var = new tq4(this, qz2Var);
                Object obj52 = tq4Var.b;
                i = tq4Var.d;
            default:
                if (qz2Var instanceof yq4) {
                    yq4Var = (yq4) qz2Var;
                    int i4 = yq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        yq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = yq4Var.b;
                        i2 = yq4Var.c;
                        if (i2 != 0) {
                            a9f.b(obj2);
                            qa3 qa3Var = (qa3) this.c;
                            yq4Var.a = this;
                            yq4Var.e = obj;
                            yq4Var.c = 1;
                            obj2 = qa3Var.invoke(obj, yq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    prb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                uq4 uq4Var3 = yq4Var.a;
                                a9f.b(obj2);
                                uq4Var = uq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(uq4Var);
                            }
                            obj = yq4Var.e;
                            uq4 uq4Var4 = yq4Var.a;
                            a9f.b(obj2);
                            r9 = uq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            kq4 kq4Var2 = r9.b;
                            yq4Var.a = r9;
                            yq4Var.e = null;
                            yq4Var.c = 2;
                            uq4Var = r9;
                            break;
                        } else {
                            z = false;
                            uq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                yq4Var = new yq4(this, qz2Var);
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

    public uq4(qa3 qa3Var, kq4 kq4Var) {
        this.c = qa3Var;
        this.b = kq4Var;
    }
}
