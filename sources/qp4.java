// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qp4 implements fp4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final tlb d;

    public qp4(fp4 fp4Var, jz2 jz2Var) {
        this.b = jz2Var;
        this.c = wod.b(jz2Var);
        this.d = new jj1(fp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // fp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        pp4 pp4Var;
        Object obj2;
        int i;
        byte b = this.a;
        ffc ffcVar = ffc.a;
        sz2 sz2Var = sz2.a;
        tlb tlbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof pp4) {
                    pp4Var = (pp4) wy2Var;
                    int i2 = pp4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        pp4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = pp4Var.c;
                        i = pp4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = pp4Var.b;
                                    this = pp4Var.a;
                                    j4f.b(obj2);
                                } else if (i != 3) {
                                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            j4f.b(obj2);
                            return ffcVar;
                        }
                        j4f.b(obj2);
                        if (!((vd9) obj4).a) {
                            pp4Var.a = this;
                            pp4Var.b = obj;
                            pp4Var.e = 2;
                            obj2 = ((v93) tlbVar).invoke(obj, pp4Var);
                            break;
                        } else {
                            pp4Var.e = 1;
                            if (((fp4) obj3).c(obj, pp4Var) != sz2Var) {
                                return ffcVar;
                            }
                        }
                        return sz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return ffcVar;
                        }
                        ((vd9) this.b).a = true;
                        fp4 fp4Var = (fp4) this.c;
                        pp4Var.a = null;
                        pp4Var.b = null;
                        pp4Var.e = 3;
                        if (fp4Var.c(obj, pp4Var) != sz2Var) {
                            return ffcVar;
                        }
                        return sz2Var;
                    }
                }
                pp4Var = new pp4(this, wy2Var);
                obj2 = pp4Var.c;
                i = pp4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = l2e.a((jz2) obj4, obj, obj3, (jj1) tlbVar, wy2Var);
                return a == sz2Var ? a : ffcVar;
        }
    }

    public qp4(vd9 vd9Var, fp4 fp4Var, v93 v93Var) {
        this.b = vd9Var;
        this.c = fp4Var;
        this.d = v93Var;
    }
}
