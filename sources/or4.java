// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class or4 implements fr4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fr4 b;
    public final /* synthetic */ Serializable c;

    public or4(fr4 fr4Var, ug9 ug9Var) {
        this.b = fr4Var;
        this.c = ug9Var;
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
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, uy2 uy2Var) {
        nr4 nr4Var;
        int i;
        sr4 sr4Var;
        Object obj2;
        int i2;
        ?? r9;
        or4 or4Var;
        byte b = this.a;
        Object obj3 = j4f.a;
        Object obj4 = qz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (uy2Var instanceof nr4) {
                        nr4Var = (nr4) uy2Var;
                        int i3 = nr4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            nr4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = nr4Var.b;
                            i = nr4Var.d;
                            if (i != 0) {
                                gwh.b(obj5);
                                fr4 fr4Var = this.b;
                                nr4Var.a = this;
                                nr4Var.d = 1;
                                Object c = fr4Var.c(obj, nr4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    vce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                or4 or4Var2 = nr4Var.a;
                                gwh.b(obj5);
                                this = or4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((ug9) this.c).a = th;
                    throw th;
                }
                nr4Var = new nr4(this, uy2Var);
                Object obj52 = nr4Var.b;
                i = nr4Var.d;
            default:
                if (uy2Var instanceof sr4) {
                    sr4Var = (sr4) uy2Var;
                    int i4 = sr4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        sr4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = sr4Var.b;
                        i2 = sr4Var.c;
                        if (i2 != 0) {
                            gwh.b(obj2);
                            v93 v93Var = (v93) this.c;
                            sr4Var.a = this;
                            sr4Var.e = obj;
                            sr4Var.c = 1;
                            obj2 = v93Var.invoke(obj, sr4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    vce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                or4 or4Var3 = sr4Var.a;
                                gwh.b(obj2);
                                or4Var = or4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(or4Var);
                            }
                            obj = sr4Var.e;
                            or4 or4Var4 = sr4Var.a;
                            gwh.b(obj2);
                            r9 = or4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            fr4 fr4Var2 = r9.b;
                            sr4Var.a = r9;
                            sr4Var.e = null;
                            sr4Var.c = 2;
                            or4Var = r9;
                            break;
                        } else {
                            z = false;
                            or4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                sr4Var = new sr4(this, uy2Var);
                obj2 = sr4Var.b;
                i2 = sr4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public or4(v93 v93Var, fr4 fr4Var) {
        this.c = v93Var;
        this.b = fr4Var;
    }
}
