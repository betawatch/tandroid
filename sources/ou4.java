// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ou4 implements eu4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eu4 b;
    public final /* synthetic */ Serializable c;

    public ou4(eu4 eu4Var, mo9 mo9Var) {
        this.b = eu4Var;
        this.c = mo9Var;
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
    @Override // eu4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v03 v03Var) {
        nu4 nu4Var;
        int i;
        su4 su4Var;
        Object obj2;
        int i2;
        ?? r9;
        ou4 ou4Var;
        byte b = this.a;
        Object obj3 = fsc.a;
        Object obj4 = r13.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (v03Var instanceof nu4) {
                        nu4Var = (nu4) v03Var;
                        int i3 = nu4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            nu4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = nu4Var.b;
                            i = nu4Var.d;
                            if (i != 0) {
                                wjf.b(obj5);
                                eu4 eu4Var = this.b;
                                nu4Var.a = this;
                                nu4Var.d = 1;
                                Object c = eu4Var.c(obj, nu4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ou4 ou4Var2 = nu4Var.a;
                                wjf.b(obj5);
                                this = ou4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((mo9) this.c).a = th;
                    throw th;
                }
                nu4Var = new nu4(this, v03Var);
                Object obj52 = nu4Var.b;
                i = nu4Var.d;
            default:
                if (v03Var instanceof su4) {
                    su4Var = (su4) v03Var;
                    int i4 = su4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        su4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = su4Var.b;
                        i2 = su4Var.c;
                        if (i2 != 0) {
                            wjf.b(obj2);
                            wb3 wb3Var = (wb3) this.c;
                            su4Var.a = this;
                            su4Var.e = obj;
                            su4Var.c = 1;
                            obj2 = wb3Var.invoke(obj, su4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ou4 ou4Var3 = su4Var.a;
                                wjf.b(obj2);
                                ou4Var = ou4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(ou4Var);
                            }
                            obj = su4Var.e;
                            ou4 ou4Var4 = su4Var.a;
                            wjf.b(obj2);
                            r9 = ou4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            eu4 eu4Var2 = r9.b;
                            su4Var.a = r9;
                            su4Var.e = null;
                            su4Var.c = 2;
                            ou4Var = r9;
                            break;
                        } else {
                            z = false;
                            ou4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                su4Var = new su4(this, v03Var);
                obj2 = su4Var.b;
                i2 = su4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public ou4(wb3 wb3Var, eu4 eu4Var) {
        this.c = wb3Var;
        this.b = eu4Var;
    }
}
