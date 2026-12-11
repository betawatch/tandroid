// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fq4 implements vp4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vp4 b;
    public final /* synthetic */ Serializable c;

    public fq4(vp4 vp4Var, jg9 jg9Var) {
        this.b = vp4Var;
        this.c = jg9Var;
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
    @Override // vp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dz2 dz2Var) {
        eq4 eq4Var;
        int i;
        jq4 jq4Var;
        Object obj2;
        int i2;
        ?? r9;
        fq4 fq4Var;
        byte b = this.a;
        Object obj3 = mhc.a;
        Object obj4 = zz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (dz2Var instanceof eq4) {
                        eq4Var = (eq4) dz2Var;
                        int i3 = eq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            eq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = eq4Var.b;
                            i = eq4Var.d;
                            if (i != 0) {
                                w6f.b(obj5);
                                vp4 vp4Var = this.b;
                                eq4Var.a = this;
                                eq4Var.d = 1;
                                Object c = vp4Var.c(obj, eq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                fq4 fq4Var2 = eq4Var.a;
                                w6f.b(obj5);
                                this = fq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((jg9) this.c).a = th;
                    throw th;
                }
                eq4Var = new eq4(this, dz2Var);
                Object obj52 = eq4Var.b;
                i = eq4Var.d;
            default:
                if (dz2Var instanceof jq4) {
                    jq4Var = (jq4) dz2Var;
                    int i4 = jq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        jq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = jq4Var.b;
                        i2 = jq4Var.c;
                        if (i2 != 0) {
                            w6f.b(obj2);
                            ca3 ca3Var = (ca3) this.c;
                            jq4Var.a = this;
                            jq4Var.e = obj;
                            jq4Var.c = 1;
                            obj2 = ca3Var.invoke(obj, jq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                fq4 fq4Var3 = jq4Var.a;
                                w6f.b(obj2);
                                fq4Var = fq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(fq4Var);
                            }
                            obj = jq4Var.e;
                            fq4 fq4Var4 = jq4Var.a;
                            w6f.b(obj2);
                            r9 = fq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            vp4 vp4Var2 = r9.b;
                            jq4Var.a = r9;
                            jq4Var.e = null;
                            jq4Var.c = 2;
                            fq4Var = r9;
                            break;
                        } else {
                            z = false;
                            fq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                jq4Var = new jq4(this, dz2Var);
                obj2 = jq4Var.b;
                i2 = jq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public fq4(ca3 ca3Var, vp4 vp4Var) {
        this.c = ca3Var;
        this.b = vp4Var;
    }
}
