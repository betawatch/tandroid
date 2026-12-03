// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qp4 implements hp4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hp4 b;
    public final /* synthetic */ Serializable c;

    public qp4(hp4 hp4Var, zd9 zd9Var) {
        this.b = hp4Var;
        this.c = zd9Var;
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
    @Override // hp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, xy2 xy2Var) {
        pp4 pp4Var;
        int i;
        vp4 vp4Var;
        Object obj2;
        int i2;
        ?? r9;
        qp4 qp4Var;
        byte b = this.a;
        Object obj3 = gfc.a;
        Object obj4 = tz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (xy2Var instanceof pp4) {
                        pp4Var = (pp4) xy2Var;
                        int i3 = pp4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            pp4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = pp4Var.b;
                            i = pp4Var.d;
                            if (i != 0) {
                                j4f.b(obj5);
                                hp4 hp4Var = this.b;
                                pp4Var.a = this;
                                pp4Var.d = 1;
                                Object c = hp4Var.c(obj, pp4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                qp4 qp4Var2 = pp4Var.a;
                                j4f.b(obj5);
                                this = qp4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((zd9) this.c).a = th;
                    throw th;
                }
                pp4Var = new pp4(this, xy2Var);
                Object obj52 = pp4Var.b;
                i = pp4Var.d;
            default:
                if (xy2Var instanceof vp4) {
                    vp4Var = (vp4) xy2Var;
                    int i4 = vp4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        vp4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = vp4Var.b;
                        i2 = vp4Var.c;
                        if (i2 != 0) {
                            j4f.b(obj2);
                            v93 v93Var = (v93) this.c;
                            vp4Var.a = this;
                            vp4Var.e = obj;
                            vp4Var.c = 1;
                            obj2 = v93Var.invoke(obj, vp4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                qp4 qp4Var3 = vp4Var.a;
                                j4f.b(obj2);
                                qp4Var = qp4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(qp4Var);
                            }
                            obj = vp4Var.e;
                            qp4 qp4Var4 = vp4Var.a;
                            j4f.b(obj2);
                            r9 = qp4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            hp4 hp4Var2 = r9.b;
                            vp4Var.a = r9;
                            vp4Var.e = null;
                            vp4Var.c = 2;
                            qp4Var = r9;
                            break;
                        } else {
                            z = false;
                            qp4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                vp4Var = new vp4(this, xy2Var);
                obj2 = vp4Var.b;
                i2 = vp4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public qp4(v93 v93Var, hp4 hp4Var) {
        this.c = v93Var;
        this.b = hp4Var;
    }
}
