// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kd3 implements kc3 {
    public final nl4 a;
    public final jc5 b;
    public final j23 c;
    public final zk8 d;
    public int f;
    public x8b g;
    public final jqa i;
    public final pzb k;
    public final jqa l;
    public final ex7 e = new ex7();
    public final xef h = new xef((byte) 27);
    public final pzb j = new pzb(new pc3(this, 1));

    public kd3(nl4 nl4Var, List list, jc5 jc5Var, j23 j23Var) {
        this.a = nl4Var;
        this.b = jc5Var;
        this.c = j23Var;
        o13 o13Var = null;
        byte b = 0;
        this.d = new zk8(new wc3(this, o13Var, b), (byte) 16);
        this.i = new jqa(this, list);
        this.k = new pzb(new pc3(this, b));
        this.l = new jqa(j23Var, new hd3(this, b), new gl1(this, o13Var, (byte) 5));
    }

    @Override // kc3
    public final Object a(j15 j15Var, p13 p13Var) {
        pde pdeVar = (pde) p13Var.getContext().get(m9h.e);
        if (pdeVar != null) {
            pdeVar.a(this);
        }
        return z0g.c(new pde(pdeVar, this), new fl1(this, j15Var, null, (byte) 1), p13Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(p13 p13Var) {
        xc3 xc3Var;
        int i;
        ex7 ex7Var;
        int i2;
        try {
            if (p13Var instanceof xc3) {
                xc3Var = (xc3) p13Var;
                int i3 = xc3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    xc3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = xc3Var.c;
                    i = xc3Var.e;
                    if (i != 0) {
                        c4h.b(obj);
                        xc3Var.a = this;
                        ex7Var = this.e;
                        xc3Var.b = ex7Var;
                        xc3Var.e = 1;
                        Object d = ex7Var.d(xc3Var);
                        k23 k23Var = k23.a;
                        if (d == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ex7 ex7Var2 = xc3Var.b;
                        kd3 kd3Var = xc3Var.a;
                        c4h.b(obj);
                        ex7Var = ex7Var2;
                        this = kd3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        x8b x8bVar = this.g;
                        if (x8bVar != null) {
                            x8bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    ex7Var.f(null);
                    return fce.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            ex7Var.f(null);
            return fce.a;
        } catch (Throwable th) {
            ex7Var.f(null);
            throw th;
        }
        xc3Var = new xc3(this, p13Var);
        Object obj2 = xc3Var.c;
        i = xc3Var.e;
        if (i != 0) {
        }
    }

    public final z36 c() {
        return (z36) this.k.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(8:49|(1:(1:(2:53|54))(3:55|56|57))|58|59|18|(1:20)(1:24)|21|22)(5:9|10|11|(2:13|14)(3:27|(1:29)|(2:31|(1:33)(2:38|39))(2:40|(2:42|43)(2:44|45)))|26)|35|36))|63|6|7|(0)(0)|35|36|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
    
        if (r9 == r6) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a8, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (r1 != r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a5, code lost:
    
        if (r9 != r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:
    
        r10 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [fu2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [pu9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kd3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [kd3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [fu2, l86] */
    /* JADX WARN: Type inference failed for: r9v8, types: [eu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(yf7 yf7Var, p13 p13Var) {
        yc3 yc3Var;
        int i;
        Throwable th;
        Throwable a;
        fu2 fu2Var;
        ?? r9;
        Object c;
        fu2 fu2Var2;
        if (p13Var instanceof yc3) {
            yc3Var = (yc3) p13Var;
            int i2 = yc3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yc3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = yc3Var.d;
                i = yc3Var.f;
                k23 k23Var = k23.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                fu2 fu2Var3 = yc3Var.c;
                                kd3 kd3Var = yc3Var.b;
                                yf7 yf7Var2 = (yf7) yc3Var.a;
                                c4h.b(r11);
                                fu2Var = fu2Var3;
                                r9 = kd3Var;
                                yf7Var = yf7Var2;
                            } else if (i != 3) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (eu2) yc3Var.a;
                        c4h.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new pu9(th);
                        a = qu9.a(r11);
                        ?? r92 = (fu2) this;
                        if (a == null) {
                        }
                        return fce.a;
                    }
                    a = qu9.a(r11);
                    ?? r922 = (fu2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return fce.a;
                }
                c4h.b(r11);
                r11 = yf7Var.b;
                try {
                    sib h = this.h.h();
                    if (h instanceof gb3) {
                        j15 j15Var = yf7Var.a;
                        b23 b23Var = yf7Var.d;
                        yc3Var.a = r11;
                        yc3Var.f = 1;
                        c = c().c(new gd3((kd3) this, b23Var, j15Var, (o13) null), yc3Var);
                        fu2Var2 = r11;
                    } else {
                        if (!(h instanceof ol9 ? true : h instanceof lbe)) {
                            if (h instanceof gq4) {
                                throw ((gq4) h).b;
                            }
                            throw new ju2();
                        }
                        if (h != yf7Var.c) {
                            h.getClass();
                            throw ((ol9) h).b;
                        }
                        yc3Var.a = yf7Var;
                        yc3Var.b = this;
                        yc3Var.c = r11;
                        yc3Var.f = 2;
                        Object f = f(yc3Var);
                        this = this;
                        fu2Var = r11;
                    }
                    return k23Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new pu9(th);
                    a = qu9.a(r11);
                    ?? r9222 = (fu2) this;
                    if (a == null) {
                    }
                    return fce.a;
                }
                j15 j15Var2 = yf7Var.a;
                b23 b23Var2 = yf7Var.d;
                yc3Var.a = fu2Var;
                yc3Var.b = null;
                yc3Var.c = null;
                yc3Var.f = 3;
                c = r9.c().c(new gd3((kd3) r9, b23Var2, j15Var2, (o13) null), yc3Var);
                fu2Var2 = fu2Var;
            }
        }
        yc3Var = new yc3(this, p13Var);
        ?? r112 = yc3Var.d;
        i = yc3Var.f;
        k23 k23Var2 = k23.a;
        if (i == 0) {
        }
        j15 j15Var22 = yf7Var.a;
        b23 b23Var22 = yf7Var.d;
        yc3Var.a = fu2Var;
        yc3Var.b = null;
        yc3Var.c = null;
        yc3Var.f = 3;
        c = r9.c().c(new gd3((kd3) r9, b23Var22, j15Var22, (o13) null), yc3Var);
        fu2Var2 = fu2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(p13 p13Var) {
        zc3 zc3Var;
        int i;
        ex7 ex7Var;
        int i2;
        try {
            if (p13Var instanceof zc3) {
                zc3Var = (zc3) p13Var;
                int i3 = zc3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    zc3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = zc3Var.c;
                    i = zc3Var.e;
                    o13 o13Var = null;
                    if (i != 0) {
                        c4h.b(obj);
                        zc3Var.a = this;
                        ex7Var = this.e;
                        zc3Var.b = ex7Var;
                        zc3Var.e = 1;
                        Object d = ex7Var.d(zc3Var);
                        k23 k23Var = k23.a;
                        if (d == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ex7 ex7Var2 = zc3Var.b;
                        kd3 kd3Var = zc3Var.a;
                        c4h.b(obj);
                        ex7Var = ex7Var2;
                        this = kd3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = z0g.b(this.c, new ad3(this, o13Var, (byte) 0));
                    }
                    ex7Var.f(null);
                    return fce.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            ex7Var.f(null);
            return fce.a;
        } catch (Throwable th) {
            ex7Var.f(null);
            throw th;
        }
        zc3Var = new zc3(this, p13Var);
        Object obj2 = zc3Var.c;
        i = zc3Var.e;
        o13 o13Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.E(r0) != r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r7 != r4) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(p13 p13Var) {
        bd3 bd3Var;
        int i;
        int intValue;
        kd3 kd3Var;
        int i2;
        Throwable th;
        try {
            if (p13Var instanceof bd3) {
                bd3Var = (bd3) p13Var;
                int i3 = bd3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    bd3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = bd3Var.c;
                    i = bd3Var.e;
                    k23 k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj);
                        z36 c = c();
                        bd3Var.a = this;
                        bd3Var.e = 1;
                        obj = c.b(bd3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = bd3Var.b;
                            kd3Var = bd3Var.a;
                            try {
                                c4h.b(obj);
                                return fce.a;
                            } catch (Throwable th2) {
                                th = th2;
                                kd3Var.h.c1(new ol9(i2, th));
                                throw th;
                            }
                        }
                        this = bd3Var.a;
                        c4h.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    jqa jqaVar = this.i;
                    bd3Var.a = this;
                    bd3Var.b = intValue;
                    bd3Var.e = 2;
                }
            }
            jqa jqaVar2 = this.i;
            bd3Var.a = this;
            bd3Var.b = intValue;
            bd3Var.e = 2;
        } catch (Throwable th3) {
            kd3Var = this;
            i2 = intValue;
            th = th3;
            kd3Var.h.c1(new ol9(i2, th));
            throw th;
        }
        bd3Var = new bd3(this, p13Var);
        Object obj2 = bd3Var.c;
        i = bd3Var.e;
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, o13 o13Var) {
        cd3 cd3Var;
        int i;
        k23 k23Var;
        kd3 kd3Var;
        sib sibVar;
        boolean z2;
        kd3 kd3Var2;
        gd8 gd8Var;
        if (o13Var instanceof cd3) {
            cd3Var = (cd3) o13Var;
            int i2 = cd3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cd3Var.f = i2 - TLObject.FLAG_31;
                Object obj = cd3Var.d;
                i = cd3Var.f;
                o13 o13Var2 = null;
                k23Var = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    sib h = this.h.h();
                    if (h instanceof lbe) {
                        ujd.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    z36 c = c();
                    cd3Var.a = this;
                    cd3Var.b = h;
                    cd3Var.c = z;
                    cd3Var.f = 1;
                    Object b = c.b(cd3Var);
                    if (b != k23Var) {
                        kd3Var = this;
                        sibVar = h;
                        obj = b;
                    }
                    return k23Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        kd3Var2 = cd3Var.a;
                        c4h.b(obj);
                        gd8Var = (gd8) obj;
                        sib sibVar2 = (sib) gd8Var.a;
                        if (((Boolean) gd8Var.b).booleanValue()) {
                        }
                        return sibVar2;
                    }
                    if (i != 3) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kd3Var2 = cd3Var.a;
                    c4h.b(obj);
                    gd8Var = (gd8) obj;
                    sib sibVar22 = (sib) gd8Var.a;
                    if (((Boolean) gd8Var.b).booleanValue()) {
                        kd3Var2.h.c1(sibVar22);
                    }
                    return sibVar22;
                }
                z = cd3Var.c;
                sibVar = cd3Var.b;
                kd3Var = cd3Var.a;
                c4h.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = sibVar instanceof gb3;
                int i3 = !z2 ? sibVar.a : -1;
                if (!z2 && intValue == i3) {
                    return sibVar;
                }
                if (z) {
                    z36 c2 = kd3Var.c();
                    ed3 ed3Var = new ed3(kd3Var, i3, o13Var2, (byte) 0);
                    cd3Var.a = kd3Var;
                    cd3Var.b = null;
                    cd3Var.f = 3;
                    obj = c2.e(ed3Var, cd3Var);
                    if (obj != k23Var) {
                        kd3Var2 = kd3Var;
                        gd8Var = (gd8) obj;
                        sib sibVar222 = (sib) gd8Var.a;
                        if (((Boolean) gd8Var.b).booleanValue()) {
                        }
                        return sibVar222;
                    }
                } else {
                    z36 c3 = kd3Var.c();
                    dd3 dd3Var = new dd3(kd3Var, null);
                    cd3Var.a = kd3Var;
                    cd3Var.b = null;
                    cd3Var.f = 2;
                    obj = c3.c(dd3Var, cd3Var);
                    if (obj != k23Var) {
                        kd3Var2 = kd3Var;
                        gd8Var = (gd8) obj;
                        sib sibVar2222 = (sib) gd8Var.a;
                        if (((Boolean) gd8Var.b).booleanValue()) {
                        }
                        return sibVar2222;
                    }
                }
                return k23Var;
            }
        }
        cd3Var = new cd3(this, o13Var);
        Object obj2 = cd3Var.d;
        i = cd3Var.f;
        o13 o13Var22 = null;
        k23Var = k23.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = sibVar instanceof gb3;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return k23Var;
    }

    @Override // kc3
    public final bv4 getData() {
        return this.d;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|70|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:
    
        if (r12 != r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009e, code lost:
    
        if (r12 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00df, code lost:
    
        if (r12 != r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, p13 p13Var) {
        fd3 fd3Var;
        int i;
        ap9 ap9Var;
        o23 o23Var;
        kd3 kd3Var;
        boolean z2;
        ap9 ap9Var2;
        o23 o23Var2;
        Object c;
        yo9 yo9Var;
        ap9 ap9Var3;
        kd3 kd3Var2;
        int i2;
        Object obj;
        if (p13Var instanceof fd3) {
            fd3Var = (fd3) p13Var;
            int i3 = fd3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                fd3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = fd3Var.h;
                i = fd3Var.r;
                byte b = 1;
                o13 o13Var = null;
                k23 k23Var = k23.a;
                switch (i) {
                    case 0:
                        c4h.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            z36 c2 = c();
                            fd3Var.a = this;
                            fd3Var.e = z;
                            fd3Var.r = 3;
                            obj2 = c2.b(fd3Var);
                            break;
                        } else {
                            fd3Var.a = this;
                            fd3Var.e = z;
                            fd3Var.r = 1;
                            obj2 = ((ql4) this.j.getValue()).a(new tc3(i4, o13Var), fd3Var);
                            break;
                        }
                        return k23Var;
                    case 1:
                        z = fd3Var.e;
                        this = (kd3) fd3Var.a;
                        c4h.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        z36 c3 = this.c();
                        fd3Var.a = this;
                        fd3Var.b = obj2;
                        fd3Var.e = z;
                        fd3Var.f = hashCode;
                        fd3Var.r = 2;
                        Object b2 = c3.b(fd3Var);
                        if (b2 != k23Var) {
                            kd3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new gb3(i2, ((Number) obj2).intValue(), obj);
                        }
                        return k23Var;
                    case 2:
                        i2 = fd3Var.f;
                        z = fd3Var.e;
                        obj = fd3Var.b;
                        kd3Var2 = (kd3) fd3Var.a;
                        try {
                            c4h.b(obj2);
                            return new gb3(i2, ((Number) obj2).intValue(), obj);
                        } catch (o23 e) {
                            e = e;
                            this = kd3Var2;
                            ap9Var = new ap9();
                            jc5 jc5Var = this.b;
                            fd3Var.a = this;
                            fd3Var.b = e;
                            fd3Var.c = ap9Var;
                            fd3Var.d = ap9Var;
                            fd3Var.e = z;
                            fd3Var.r = 5;
                            Object invoke = ((v05) jc5Var.b).invoke(e);
                            if (invoke != k23Var) {
                                o23Var = e;
                                obj2 = invoke;
                                kd3Var = this;
                                z2 = z;
                                ap9Var2 = ap9Var;
                                ap9Var2.a = obj2;
                                yo9 yo9Var2 = new yo9();
                                try {
                                    gd3 gd3Var = new gd3(ap9Var, kd3Var, yo9Var2, (o13) null);
                                    fd3Var.a = o23Var;
                                    fd3Var.b = ap9Var;
                                    fd3Var.c = yo9Var2;
                                    fd3Var.d = null;
                                    fd3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != k23Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    o23Var2 = o23Var;
                                    hrg.a(o23Var2, th);
                                    throw o23Var2;
                                }
                            }
                            return k23Var;
                        }
                    case 3:
                        z = fd3Var.e;
                        this = (kd3) fd3Var.a;
                        c4h.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        z36 c4 = this.c();
                        ed3 ed3Var = new ed3(this, intValue, o13Var, b);
                        fd3Var.a = this;
                        fd3Var.e = z;
                        fd3Var.r = 4;
                        obj2 = c4.e(ed3Var, fd3Var);
                        break;
                    case 4:
                        boolean z3 = fd3Var.e;
                        c4h.b(obj2);
                        return (gb3) obj2;
                    case 5:
                        z2 = fd3Var.e;
                        ap9Var2 = fd3Var.d;
                        ap9Var = (ap9) fd3Var.c;
                        o23Var = (o23) fd3Var.b;
                        kd3Var = (kd3) fd3Var.a;
                        c4h.b(obj2);
                        ap9Var2.a = obj2;
                        yo9 yo9Var22 = new yo9();
                        gd3 gd3Var2 = new gd3(ap9Var, kd3Var, yo9Var22, (o13) null);
                        fd3Var.a = o23Var;
                        fd3Var.b = ap9Var;
                        fd3Var.c = yo9Var22;
                        fd3Var.d = null;
                        fd3Var.r = 6;
                        if (z2) {
                            c = kd3Var.c().c(new tb3(gd3Var2, o13Var, b), fd3Var);
                        } else {
                            kd3Var.getClass();
                            c = gd3Var2.invoke(fd3Var);
                        }
                        if (c != k23Var) {
                            yo9Var = yo9Var22;
                            ap9Var3 = ap9Var;
                            Object obj3 = ap9Var3.a;
                            return new gb3(obj3 != null ? obj3.hashCode() : 0, yo9Var.a, obj3);
                        }
                        return k23Var;
                    case 6:
                        yo9Var = (yo9) fd3Var.c;
                        ap9Var3 = (ap9) fd3Var.b;
                        o23Var2 = (o23) fd3Var.a;
                        try {
                            c4h.b(obj2);
                            Object obj32 = ap9Var3.a;
                            return new gb3(obj32 != null ? obj32.hashCode() : 0, yo9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            hrg.a(o23Var2, th);
                            throw o23Var2;
                        }
                    default:
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        fd3Var = new fd3(this, p13Var);
        Object obj22 = fd3Var.h;
        i = fd3Var.r;
        byte b3 = 1;
        o13 o13Var2 = null;
        k23 k23Var2 = k23.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, p13 p13Var) {
        id3 id3Var;
        int i;
        yo9 yo9Var;
        if (p13Var instanceof id3) {
            id3Var = (id3) p13Var;
            int i2 = id3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                id3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = id3Var.b;
                i = id3Var.d;
                if (i != 0) {
                    c4h.b(obj2);
                    yo9 yo9Var2 = new yo9();
                    ql4 ql4Var = (ql4) this.j.getValue();
                    jd3 jd3Var = new jd3(yo9Var2, this, obj, z, null);
                    id3Var.a = yo9Var2;
                    id3Var.d = 1;
                    Object b = ql4Var.b(jd3Var, id3Var);
                    k23 k23Var = k23.a;
                    if (b == k23Var) {
                        return k23Var;
                    }
                    yo9Var = yo9Var2;
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yo9Var = id3Var.a;
                    c4h.b(obj2);
                }
                return new Integer(yo9Var.a);
            }
        }
        id3Var = new id3(this, p13Var);
        Object obj22 = id3Var.b;
        i = id3Var.d;
        if (i != 0) {
        }
        return new Integer(yo9Var.a);
    }
}
