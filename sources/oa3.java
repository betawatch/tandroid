// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oa3 implements o93 {
    public final vh4 a;
    public final f98 b;
    public final pz2 c;
    public final f98 d;
    public int f;
    public uya g;
    public final ewf i;
    public final yob k;
    public final fha l;
    public final oq7 e = new oq7();
    public final pp6 h = new pp6((byte) 28);
    public final yob j = new yob(new t93(this, 1));

    public oa3(vh4 vh4Var, List list, f98 f98Var, pz2 pz2Var) {
        this.a = vh4Var;
        this.b = f98Var;
        this.c = pz2Var;
        uy2 uy2Var = null;
        byte b = 0;
        this.d = new f98((Object) new aa3(this, uy2Var, b), (byte) 19);
        this.i = new ewf(this, list);
        this.k = new yob(new t93(this, b));
        this.l = new fha(pz2Var, new la3(this, b), new wj1(this, uy2Var, (byte) 5));
    }

    @Override // o93
    public final Object a(kx4 kx4Var, vy2 vy2Var) {
        r5f r5fVar = (r5f) vy2Var.getContext().get(k1i.e);
        if (r5fVar != null) {
            r5fVar.a(this);
        }
        return atg.c(new r5f(r5fVar, this), new vj1(this, kx4Var, null, (byte) 1), vy2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(vy2 vy2Var) {
        ba3 ba3Var;
        int i;
        oq7 oq7Var;
        int i2;
        try {
            if (vy2Var instanceof ba3) {
                ba3Var = (ba3) vy2Var;
                int i3 = ba3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ba3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ba3Var.c;
                    i = ba3Var.e;
                    if (i != 0) {
                        gwh.b(obj);
                        ba3Var.a = this;
                        oq7Var = this.e;
                        ba3Var.b = oq7Var;
                        ba3Var.e = 1;
                        Object d = oq7Var.d(ba3Var);
                        qz2 qz2Var = qz2.a;
                        if (d == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oq7 oq7Var2 = ba3Var.b;
                        oa3 oa3Var = ba3Var.a;
                        gwh.b(obj);
                        oq7Var = oq7Var2;
                        this = oa3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        uya uyaVar = this.g;
                        if (uyaVar != null) {
                            uyaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    oq7Var.f(null);
                    return j4f.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            oq7Var.f(null);
            return j4f.a;
        } catch (Throwable th) {
            oq7Var.f(null);
            throw th;
        }
        ba3Var = new ba3(this, vy2Var);
        Object obj2 = ba3Var.c;
        i = ba3Var.e;
        if (i != 0) {
        }
    }

    public final ny5 c() {
        return (ny5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, rr2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [im9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [oa3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [oa3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [rr2, v26] */
    /* JADX WARN: Type inference failed for: r9v8, types: [qr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(o97 o97Var, vy2 vy2Var) {
        ca3 ca3Var;
        int i;
        Throwable th;
        Throwable a;
        rr2 rr2Var;
        ?? r9;
        Object c;
        rr2 rr2Var2;
        if (vy2Var instanceof ca3) {
            ca3Var = (ca3) vy2Var;
            int i2 = ca3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ca3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = ca3Var.d;
                i = ca3Var.f;
                qz2 qz2Var = qz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                rr2 rr2Var3 = ca3Var.c;
                                oa3 oa3Var = ca3Var.b;
                                o97 o97Var2 = (o97) ca3Var.a;
                                gwh.b(r11);
                                rr2Var = rr2Var3;
                                r9 = oa3Var;
                                o97Var = o97Var2;
                            } else if (i != 3) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (qr2) ca3Var.a;
                        gwh.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new im9(th);
                        a = jm9.a(r11);
                        ?? r92 = (rr2) this;
                        if (a == null) {
                        }
                        return j4f.a;
                    }
                    a = jm9.a(r11);
                    ?? r922 = (rr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return j4f.a;
                }
                gwh.b(r11);
                r11 = o97Var.b;
                try {
                    n8b j = this.h.j();
                    if (j instanceof k83) {
                        kx4 kx4Var = o97Var.a;
                        hz2 hz2Var = o97Var.d;
                        ca3Var.a = r11;
                        ca3Var.f = 1;
                        c = c().c(new ka3((oa3) this, hz2Var, kx4Var, (uy2) null), ca3Var);
                        rr2Var2 = r11;
                    } else {
                        if (!(j instanceof md9 ? true : j instanceof p3f)) {
                            if (j instanceof nm4) {
                                throw ((nm4) j).b;
                            }
                            throw new vr2();
                        }
                        if (j != o97Var.c) {
                            j.getClass();
                            throw ((md9) j).b;
                        }
                        ca3Var.a = o97Var;
                        ca3Var.b = this;
                        ca3Var.c = r11;
                        ca3Var.f = 2;
                        Object f = f(ca3Var);
                        this = this;
                        rr2Var = r11;
                    }
                    return qz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new im9(th);
                    a = jm9.a(r11);
                    ?? r9222 = (rr2) this;
                    if (a == null) {
                    }
                    return j4f.a;
                }
                kx4 kx4Var2 = o97Var.a;
                hz2 hz2Var2 = o97Var.d;
                ca3Var.a = rr2Var;
                ca3Var.b = null;
                ca3Var.c = null;
                ca3Var.f = 3;
                c = r9.c().c(new ka3((oa3) r9, hz2Var2, kx4Var2, (uy2) null), ca3Var);
                rr2Var2 = rr2Var;
            }
        }
        ca3Var = new ca3(this, vy2Var);
        ?? r112 = ca3Var.d;
        i = ca3Var.f;
        qz2 qz2Var2 = qz2.a;
        if (i == 0) {
        }
        kx4 kx4Var22 = o97Var.a;
        hz2 hz2Var22 = o97Var.d;
        ca3Var.a = rr2Var;
        ca3Var.b = null;
        ca3Var.c = null;
        ca3Var.f = 3;
        c = r9.c().c(new ka3((oa3) r9, hz2Var22, kx4Var22, (uy2) null), ca3Var);
        rr2Var2 = rr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vy2 vy2Var) {
        da3 da3Var;
        int i;
        oq7 oq7Var;
        int i2;
        try {
            if (vy2Var instanceof da3) {
                da3Var = (da3) vy2Var;
                int i3 = da3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    da3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = da3Var.c;
                    i = da3Var.e;
                    uy2 uy2Var = null;
                    if (i != 0) {
                        gwh.b(obj);
                        da3Var.a = this;
                        oq7Var = this.e;
                        da3Var.b = oq7Var;
                        da3Var.e = 1;
                        Object d = oq7Var.d(da3Var);
                        qz2 qz2Var = qz2.a;
                        if (d == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oq7 oq7Var2 = da3Var.b;
                        oa3 oa3Var = da3Var.a;
                        gwh.b(obj);
                        oq7Var = oq7Var2;
                        this = oa3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = atg.b(this.c, new ea3(this, uy2Var, (byte) 0));
                    }
                    oq7Var.f(null);
                    return j4f.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            oq7Var.f(null);
            return j4f.a;
        } catch (Throwable th) {
            oq7Var.f(null);
            throw th;
        }
        da3Var = new da3(this, vy2Var);
        Object obj2 = da3Var.c;
        i = da3Var.e;
        uy2 uy2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.C(r0) != r4) goto L26;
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
    public final Object f(vy2 vy2Var) {
        fa3 fa3Var;
        int i;
        int intValue;
        oa3 oa3Var;
        int i2;
        Throwable th;
        try {
            if (vy2Var instanceof fa3) {
                fa3Var = (fa3) vy2Var;
                int i3 = fa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    fa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = fa3Var.c;
                    i = fa3Var.e;
                    qz2 qz2Var = qz2.a;
                    if (i != 0) {
                        gwh.b(obj);
                        ny5 c = c();
                        fa3Var.a = this;
                        fa3Var.e = 1;
                        obj = c.b(fa3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = fa3Var.b;
                            oa3Var = fa3Var.a;
                            try {
                                gwh.b(obj);
                                return j4f.a;
                            } catch (Throwable th2) {
                                th = th2;
                                oa3Var.h.G(new md9(i2, th));
                                throw th;
                            }
                        }
                        this = fa3Var.a;
                        gwh.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    ewf ewfVar = this.i;
                    fa3Var.a = this;
                    fa3Var.b = intValue;
                    fa3Var.e = 2;
                }
            }
            ewf ewfVar2 = this.i;
            fa3Var.a = this;
            fa3Var.b = intValue;
            fa3Var.e = 2;
        } catch (Throwable th3) {
            oa3Var = this;
            i2 = intValue;
            th = th3;
            oa3Var.h.G(new md9(i2, th));
            throw th;
        }
        fa3Var = new fa3(this, vy2Var);
        Object obj2 = fa3Var.c;
        i = fa3Var.e;
        qz2 qz2Var2 = qz2.a;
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
    public final Object g(boolean z, uy2 uy2Var) {
        ga3 ga3Var;
        int i;
        qz2 qz2Var;
        oa3 oa3Var;
        n8b n8bVar;
        boolean z2;
        oa3 oa3Var2;
        m68 m68Var;
        if (uy2Var instanceof ga3) {
            ga3Var = (ga3) uy2Var;
            int i2 = ga3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ga3Var.f = i2 - TLObject.FLAG_31;
                Object obj = ga3Var.d;
                i = ga3Var.f;
                uy2 uy2Var2 = null;
                qz2Var = qz2.a;
                if (i != 0) {
                    gwh.b(obj);
                    n8b j = this.h.j();
                    if (j instanceof p3f) {
                        vce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ny5 c = c();
                    ga3Var.a = this;
                    ga3Var.b = j;
                    ga3Var.c = z;
                    ga3Var.f = 1;
                    Object b = c.b(ga3Var);
                    if (b != qz2Var) {
                        oa3Var = this;
                        n8bVar = j;
                        obj = b;
                    }
                    return qz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        oa3Var2 = ga3Var.a;
                        gwh.b(obj);
                        m68Var = (m68) obj;
                        n8b n8bVar2 = (n8b) m68Var.a;
                        if (((Boolean) m68Var.b).booleanValue()) {
                        }
                        return n8bVar2;
                    }
                    if (i != 3) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa3Var2 = ga3Var.a;
                    gwh.b(obj);
                    m68Var = (m68) obj;
                    n8b n8bVar22 = (n8b) m68Var.a;
                    if (((Boolean) m68Var.b).booleanValue()) {
                        oa3Var2.h.G(n8bVar22);
                    }
                    return n8bVar22;
                }
                z = ga3Var.c;
                n8bVar = ga3Var.b;
                oa3Var = ga3Var.a;
                gwh.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = n8bVar instanceof k83;
                int i3 = !z2 ? n8bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return n8bVar;
                }
                if (z) {
                    ny5 c2 = oa3Var.c();
                    ia3 ia3Var = new ia3(oa3Var, i3, uy2Var2, (byte) 0);
                    ga3Var.a = oa3Var;
                    ga3Var.b = null;
                    ga3Var.f = 3;
                    obj = c2.e(ia3Var, ga3Var);
                    if (obj != qz2Var) {
                        oa3Var2 = oa3Var;
                        m68Var = (m68) obj;
                        n8b n8bVar222 = (n8b) m68Var.a;
                        if (((Boolean) m68Var.b).booleanValue()) {
                        }
                        return n8bVar222;
                    }
                } else {
                    ny5 c3 = oa3Var.c();
                    ha3 ha3Var = new ha3(oa3Var, null);
                    ga3Var.a = oa3Var;
                    ga3Var.b = null;
                    ga3Var.f = 2;
                    obj = c3.c(ha3Var, ga3Var);
                    if (obj != qz2Var) {
                        oa3Var2 = oa3Var;
                        m68Var = (m68) obj;
                        n8b n8bVar2222 = (n8b) m68Var.a;
                        if (((Boolean) m68Var.b).booleanValue()) {
                        }
                        return n8bVar2222;
                    }
                }
                return qz2Var;
            }
        }
        ga3Var = new ga3(this, uy2Var);
        Object obj2 = ga3Var.d;
        i = ga3Var.f;
        uy2 uy2Var22 = null;
        qz2Var = qz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = n8bVar instanceof k83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return qz2Var;
    }

    @Override // o93
    public final er4 getData() {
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
    public final Object h(boolean z, vy2 vy2Var) {
        ja3 ja3Var;
        int i;
        ug9 ug9Var;
        uz2 uz2Var;
        oa3 oa3Var;
        boolean z2;
        ug9 ug9Var2;
        uz2 uz2Var2;
        Object c;
        sg9 sg9Var;
        ug9 ug9Var3;
        oa3 oa3Var2;
        int i2;
        Object obj;
        if (vy2Var instanceof ja3) {
            ja3Var = (ja3) vy2Var;
            int i3 = ja3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ja3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = ja3Var.h;
                i = ja3Var.r;
                byte b = 1;
                uy2 uy2Var = null;
                qz2 qz2Var = qz2.a;
                switch (i) {
                    case 0:
                        gwh.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ny5 c2 = c();
                            ja3Var.a = this;
                            ja3Var.e = z;
                            ja3Var.r = 3;
                            obj2 = c2.b(ja3Var);
                            break;
                        } else {
                            ja3Var.a = this;
                            ja3Var.e = z;
                            ja3Var.r = 1;
                            obj2 = ((yh4) this.j.getValue()).a(new x93(i4, uy2Var), ja3Var);
                            break;
                        }
                        return qz2Var;
                    case 1:
                        z = ja3Var.e;
                        this = (oa3) ja3Var.a;
                        gwh.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ny5 c3 = this.c();
                        ja3Var.a = this;
                        ja3Var.b = obj2;
                        ja3Var.e = z;
                        ja3Var.f = hashCode;
                        ja3Var.r = 2;
                        Object b2 = c3.b(ja3Var);
                        if (b2 != qz2Var) {
                            oa3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new k83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return qz2Var;
                    case 2:
                        i2 = ja3Var.f;
                        z = ja3Var.e;
                        obj = ja3Var.b;
                        oa3Var2 = (oa3) ja3Var.a;
                        try {
                            gwh.b(obj2);
                            return new k83(i2, ((Number) obj2).intValue(), obj);
                        } catch (uz2 e) {
                            e = e;
                            this = oa3Var2;
                            ug9Var = new ug9();
                            f98 f98Var = this.b;
                            ja3Var.a = this;
                            ja3Var.b = e;
                            ja3Var.c = ug9Var;
                            ja3Var.d = ug9Var;
                            ja3Var.e = z;
                            ja3Var.r = 5;
                            Object invoke = ((ww4) f98Var.b).invoke(e);
                            if (invoke != qz2Var) {
                                uz2Var = e;
                                obj2 = invoke;
                                oa3Var = this;
                                z2 = z;
                                ug9Var2 = ug9Var;
                                ug9Var2.a = obj2;
                                sg9 sg9Var2 = new sg9();
                                try {
                                    ka3 ka3Var = new ka3(ug9Var, oa3Var, sg9Var2, (uy2) null);
                                    ja3Var.a = uz2Var;
                                    ja3Var.b = ug9Var;
                                    ja3Var.c = sg9Var2;
                                    ja3Var.d = null;
                                    ja3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != qz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    uz2Var2 = uz2Var;
                                    dkh.a(uz2Var2, th);
                                    throw uz2Var2;
                                }
                            }
                            return qz2Var;
                        }
                    case 3:
                        z = ja3Var.e;
                        this = (oa3) ja3Var.a;
                        gwh.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ny5 c4 = this.c();
                        ia3 ia3Var = new ia3(this, intValue, uy2Var, b);
                        ja3Var.a = this;
                        ja3Var.e = z;
                        ja3Var.r = 4;
                        obj2 = c4.e(ia3Var, ja3Var);
                        break;
                    case 4:
                        boolean z3 = ja3Var.e;
                        gwh.b(obj2);
                        return (k83) obj2;
                    case 5:
                        z2 = ja3Var.e;
                        ug9Var2 = ja3Var.d;
                        ug9Var = (ug9) ja3Var.c;
                        uz2Var = (uz2) ja3Var.b;
                        oa3Var = (oa3) ja3Var.a;
                        gwh.b(obj2);
                        ug9Var2.a = obj2;
                        sg9 sg9Var22 = new sg9();
                        ka3 ka3Var2 = new ka3(ug9Var, oa3Var, sg9Var22, (uy2) null);
                        ja3Var.a = uz2Var;
                        ja3Var.b = ug9Var;
                        ja3Var.c = sg9Var22;
                        ja3Var.d = null;
                        ja3Var.r = 6;
                        if (z2) {
                            c = oa3Var.c().c(new x83(ka3Var2, uy2Var, b), ja3Var);
                        } else {
                            oa3Var.getClass();
                            c = ka3Var2.invoke(ja3Var);
                        }
                        if (c != qz2Var) {
                            sg9Var = sg9Var22;
                            ug9Var3 = ug9Var;
                            Object obj3 = ug9Var3.a;
                            return new k83(obj3 != null ? obj3.hashCode() : 0, sg9Var.a, obj3);
                        }
                        return qz2Var;
                    case 6:
                        sg9Var = (sg9) ja3Var.c;
                        ug9Var3 = (ug9) ja3Var.b;
                        uz2Var2 = (uz2) ja3Var.a;
                        try {
                            gwh.b(obj2);
                            Object obj32 = ug9Var3.a;
                            return new k83(obj32 != null ? obj32.hashCode() : 0, sg9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            dkh.a(uz2Var2, th);
                            throw uz2Var2;
                        }
                    default:
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        ja3Var = new ja3(this, vy2Var);
        Object obj22 = ja3Var.h;
        i = ja3Var.r;
        byte b3 = 1;
        uy2 uy2Var2 = null;
        qz2 qz2Var2 = qz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, vy2 vy2Var) {
        ma3 ma3Var;
        int i;
        sg9 sg9Var;
        if (vy2Var instanceof ma3) {
            ma3Var = (ma3) vy2Var;
            int i2 = ma3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ma3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ma3Var.b;
                i = ma3Var.d;
                if (i != 0) {
                    gwh.b(obj2);
                    sg9 sg9Var2 = new sg9();
                    yh4 yh4Var = (yh4) this.j.getValue();
                    na3 na3Var = new na3(sg9Var2, this, obj, z, null);
                    ma3Var.a = sg9Var2;
                    ma3Var.d = 1;
                    Object b = yh4Var.b(na3Var, ma3Var);
                    qz2 qz2Var = qz2.a;
                    if (b == qz2Var) {
                        return qz2Var;
                    }
                    sg9Var = sg9Var2;
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    sg9Var = ma3Var.a;
                    gwh.b(obj2);
                }
                return new Integer(sg9Var.a);
            }
        }
        ma3Var = new ma3(this, vy2Var);
        Object obj22 = ma3Var.b;
        i = ma3Var.d;
        if (i != 0) {
        }
        return new Integer(sg9Var.a);
    }
}
