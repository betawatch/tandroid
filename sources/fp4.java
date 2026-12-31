// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fp4 implements uo4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final ajb d;

    public fp4(uo4 uo4Var, ux2 ux2Var) {
        this.b = ux2Var;
        this.c = hrg.b(ux2Var);
        this.d = new gj1(uo4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // uo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, hx2 hx2Var) {
        ep4 ep4Var;
        Object obj2;
        int i;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        dy2 dy2Var = dy2.a;
        ajb ajbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (hx2Var instanceof ep4) {
                    ep4Var = (ep4) hx2Var;
                    int i2 = ep4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ep4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = ep4Var.c;
                        i = ep4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = ep4Var.b;
                                    this = ep4Var.a;
                                    x7i.b(obj2);
                                } else if (i != 3) {
                                    une.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            x7i.b(obj2);
                            return fgfVar;
                        }
                        x7i.b(obj2);
                        if (!((zc9) obj4).a) {
                            ep4Var.a = this;
                            ep4Var.b = obj;
                            ep4Var.e = 2;
                            obj2 = ((i83) ajbVar).invoke(obj, ep4Var);
                            break;
                        } else {
                            ep4Var.e = 1;
                            if (((uo4) obj3).c(obj, ep4Var) != dy2Var) {
                                return fgfVar;
                            }
                        }
                        return dy2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return fgfVar;
                        }
                        ((zc9) this.b).a = true;
                        uo4 uo4Var = (uo4) this.c;
                        ep4Var.a = null;
                        ep4Var.b = null;
                        ep4Var.e = 3;
                        if (uo4Var.c(obj, ep4Var) != dy2Var) {
                            return fgfVar;
                        }
                        return dy2Var;
                    }
                }
                ep4Var = new ep4(this, hx2Var);
                obj2 = ep4Var.c;
                i = ep4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = w7h.a((ux2) obj4, obj, obj3, (gj1) ajbVar, hx2Var);
                return a == dy2Var ? a : fgfVar;
        }
    }

    public fp4(zc9 zc9Var, uo4 uo4Var, i83 i83Var) {
        this.b = zc9Var;
        this.c = uo4Var;
        this.d = i83Var;
    }
}
