// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sq4 implements iq4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ iq4 b;
    public final /* synthetic */ Serializable c;

    public sq4(iq4 iq4Var, lh9 lh9Var) {
        this.b = iq4Var;
        this.c = lh9Var;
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
    @Override // iq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        rq4 rq4Var;
        int i;
        wq4 wq4Var;
        Object obj2;
        int i2;
        ?? r9;
        sq4 sq4Var;
        byte b = this.a;
        Object obj3 = fjc.a;
        Object obj4 = m03.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (qz2Var instanceof rq4) {
                        rq4Var = (rq4) qz2Var;
                        int i3 = rq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            rq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = rq4Var.b;
                            i = rq4Var.d;
                            if (i != 0) {
                                q8f.b(obj5);
                                iq4 iq4Var = this.b;
                                rq4Var.a = this;
                                rq4Var.d = 1;
                                Object c = iq4Var.c(obj, rq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    irb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                sq4 sq4Var2 = rq4Var.a;
                                q8f.b(obj5);
                                this = sq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((lh9) this.c).a = th;
                    throw th;
                }
                rq4Var = new rq4(this, qz2Var);
                Object obj52 = rq4Var.b;
                i = rq4Var.d;
            default:
                if (qz2Var instanceof wq4) {
                    wq4Var = (wq4) qz2Var;
                    int i4 = wq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        wq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = wq4Var.b;
                        i2 = wq4Var.c;
                        if (i2 != 0) {
                            q8f.b(obj2);
                            qa3 qa3Var = (qa3) this.c;
                            wq4Var.a = this;
                            wq4Var.e = obj;
                            wq4Var.c = 1;
                            obj2 = qa3Var.invoke(obj, wq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    irb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                sq4 sq4Var3 = wq4Var.a;
                                q8f.b(obj2);
                                sq4Var = sq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(sq4Var);
                            }
                            obj = wq4Var.e;
                            sq4 sq4Var4 = wq4Var.a;
                            q8f.b(obj2);
                            r9 = sq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            iq4 iq4Var2 = r9.b;
                            wq4Var.a = r9;
                            wq4Var.e = null;
                            wq4Var.c = 2;
                            sq4Var = r9;
                            break;
                        } else {
                            z = false;
                            sq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                wq4Var = new wq4(this, qz2Var);
                obj2 = wq4Var.b;
                i2 = wq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public sq4(qa3 qa3Var, iq4 iq4Var) {
        this.c = qa3Var;
        this.b = iq4Var;
    }
}
