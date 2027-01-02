// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jn4 implements an4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ an4 b;
    public final /* synthetic */ Serializable c;

    public jn4(an4 an4Var, j99 j99Var) {
        this.b = an4Var;
        this.c = j99Var;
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
    @Override // an4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, iw2 iw2Var) {
        in4 in4Var;
        int i;
        nn4 nn4Var;
        Object obj2;
        int i2;
        ?? r9;
        jn4 jn4Var;
        byte b = this.a;
        Object obj3 = egf.a;
        Object obj4 = dx2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (iw2Var instanceof in4) {
                        in4Var = (in4) iw2Var;
                        int i3 = in4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            in4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = in4Var.b;
                            i = in4Var.d;
                            if (i != 0) {
                                d8i.b(obj5);
                                an4 an4Var = this.b;
                                in4Var.a = this;
                                in4Var.d = 1;
                                Object c = an4Var.c(obj, in4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    fce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                jn4 jn4Var2 = in4Var.a;
                                d8i.b(obj5);
                                this = jn4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((j99) this.c).a = th;
                    throw th;
                }
                in4Var = new in4(this, iw2Var);
                Object obj52 = in4Var.b;
                i = in4Var.d;
            default:
                if (iw2Var instanceof nn4) {
                    nn4Var = (nn4) iw2Var;
                    int i4 = nn4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        nn4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = nn4Var.b;
                        i2 = nn4Var.c;
                        if (i2 != 0) {
                            d8i.b(obj2);
                            d73 d73Var = (d73) this.c;
                            nn4Var.a = this;
                            nn4Var.e = obj;
                            nn4Var.c = 1;
                            obj2 = d73Var.invoke(obj, nn4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    fce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                jn4 jn4Var3 = nn4Var.a;
                                d8i.b(obj2);
                                jn4Var = jn4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(jn4Var);
                            }
                            obj = nn4Var.e;
                            jn4 jn4Var4 = nn4Var.a;
                            d8i.b(obj2);
                            r9 = jn4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            an4 an4Var2 = r9.b;
                            nn4Var.a = r9;
                            nn4Var.e = null;
                            nn4Var.c = 2;
                            jn4Var = r9;
                            break;
                        } else {
                            z = false;
                            jn4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                nn4Var = new nn4(this, iw2Var);
                obj2 = nn4Var.b;
                i2 = nn4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public jn4(d73 d73Var, an4 an4Var) {
        this.c = d73Var;
        this.b = an4Var;
    }
}
