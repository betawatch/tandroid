// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nv4 implements cv4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final uyb d;

    public nv4(cv4 cv4Var, b23 b23Var) {
        this.b = b23Var;
        this.c = bof.b(b23Var);
        this.d = new gl1(cv4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, o13 o13Var) {
        mv4 mv4Var;
        Object obj2;
        int i;
        byte b = this.a;
        fce fceVar = fce.a;
        k23 k23Var = k23.a;
        uyb uybVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (o13Var instanceof mv4) {
                    mv4Var = (mv4) o13Var;
                    int i2 = mv4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        mv4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = mv4Var.c;
                        i = mv4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = mv4Var.b;
                                    this = mv4Var.a;
                                    c4h.b(obj2);
                                } else if (i != 3) {
                                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            c4h.b(obj2);
                            return fceVar;
                        }
                        c4h.b(obj2);
                        if (!((xo9) obj4).a) {
                            mv4Var.a = this;
                            mv4Var.b = obj;
                            mv4Var.e = 2;
                            obj2 = ((sc3) uybVar).invoke(obj, mv4Var);
                            break;
                        } else {
                            mv4Var.e = 1;
                            if (((cv4) obj3).c(obj, mv4Var) != k23Var) {
                                return fceVar;
                            }
                        }
                        return k23Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return fceVar;
                        }
                        ((xo9) this.b).a = true;
                        cv4 cv4Var = (cv4) this.c;
                        mv4Var.a = null;
                        mv4Var.b = null;
                        mv4Var.e = 3;
                        if (cv4Var.c(obj, mv4Var) != k23Var) {
                            return fceVar;
                        }
                        return k23Var;
                    }
                }
                mv4Var = new mv4(this, o13Var);
                obj2 = mv4Var.c;
                i = mv4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = d2g.a((b23) obj4, obj, obj3, (gl1) uybVar, o13Var);
                return a == k23Var ? a : fceVar;
        }
    }

    public nv4(xo9 xo9Var, cv4 cv4Var, sc3 sc3Var) {
        this.b = xo9Var;
        this.c = cv4Var;
        this.d = sc3Var;
    }
}
