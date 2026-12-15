// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jb3 implements ja3 {
    public final ch4 a;
    public final lx8 b;
    public final l03 c;
    public final a09 d;
    public int f;
    public m0b g;
    public final aia i;
    public final yqb k;
    public final aia l;
    public final kq7 e = new kq7();
    public final pv2 h = new pv2((byte) 22);
    public final yqb j = new yqb(new oa3(this, 1));

    public jb3(ch4 ch4Var, List list, lx8 lx8Var, l03 l03Var) {
        this.a = ch4Var;
        this.b = lx8Var;
        this.c = l03Var;
        qz2 qz2Var = null;
        byte b = 0;
        this.d = new a09(new va3(this, qz2Var, b), (byte) 9);
        this.i = new aia(this, list);
        this.k = new yqb(new oa3(this, b));
        this.l = new aia(l03Var, new gb3(this, b), new uj1(this, qz2Var, (byte) 5));
    }

    @Override // ja3
    public final Object a(hw4 hw4Var, rz2 rz2Var) {
        ukc ukcVar = (ukc) rz2Var.getContext().get(in7.d);
        if (ukcVar != null) {
            ukcVar.a(this);
        }
        return u5e.c(new ukc(ukcVar, this), new tj1(this, hw4Var, null, (byte) 1), rz2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(rz2 rz2Var) {
        wa3 wa3Var;
        int i;
        kq7 kq7Var;
        int i2;
        try {
            if (rz2Var instanceof wa3) {
                wa3Var = (wa3) rz2Var;
                int i3 = wa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    wa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = wa3Var.c;
                    i = wa3Var.e;
                    if (i != 0) {
                        c9f.b(obj);
                        wa3Var.a = this;
                        kq7Var = this.e;
                        wa3Var.b = kq7Var;
                        wa3Var.e = 1;
                        Object d = kq7Var.d(wa3Var);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kq7 kq7Var2 = wa3Var.b;
                        jb3 jb3Var = wa3Var.a;
                        c9f.b(obj);
                        kq7Var = kq7Var2;
                        this = jb3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        m0b m0bVar = this.g;
                        if (m0bVar != null) {
                            m0bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    kq7Var.f(null);
                    return ojc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            kq7Var.f(null);
            return ojc.a;
        } catch (Throwable th) {
            kq7Var.f(null);
            throw th;
        }
        wa3Var = new wa3(this, rz2Var);
        Object obj2 = wa3Var.c;
        i = wa3Var.e;
        if (i != 0) {
        }
    }

    public final xx5 c() {
        return (xx5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [gs2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [bn9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [jb3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [jb3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [g26, gs2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [fs2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(q97 q97Var, rz2 rz2Var) {
        xa3 xa3Var;
        int i;
        Throwable th;
        Throwable a;
        gs2 gs2Var;
        ?? r9;
        Object c;
        gs2 gs2Var2;
        if (rz2Var instanceof xa3) {
            xa3Var = (xa3) rz2Var;
            int i2 = xa3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xa3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = xa3Var.d;
                i = xa3Var.f;
                m03 m03Var = m03.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                gs2 gs2Var3 = xa3Var.c;
                                jb3 jb3Var = xa3Var.b;
                                q97 q97Var2 = (q97) xa3Var.a;
                                c9f.b(r11);
                                gs2Var = gs2Var3;
                                r9 = jb3Var;
                                q97Var = q97Var2;
                            } else if (i != 3) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (fs2) xa3Var.a;
                        c9f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new bn9(th);
                        a = dn9.a(r11);
                        ?? r92 = (gs2) this;
                        if (a == null) {
                        }
                        return ojc.a;
                    }
                    a = dn9.a(r11);
                    ?? r922 = (gs2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return ojc.a;
                }
                c9f.b(r11);
                r11 = q97Var.b;
                try {
                    fab Q = this.h.Q();
                    if (Q instanceof f93) {
                        hw4 hw4Var = q97Var.a;
                        d03 d03Var = q97Var.d;
                        xa3Var.a = r11;
                        xa3Var.f = 1;
                        c = c().c(new fb3((jb3) this, d03Var, hw4Var, (qz2) null), xa3Var);
                        gs2Var2 = r11;
                    } else {
                        if (!(Q instanceof ce9 ? true : Q instanceof uic)) {
                            if (Q instanceof tl4) {
                                throw ((tl4) Q).b;
                            }
                            throw new ks2();
                        }
                        if (Q != q97Var.c) {
                            Q.getClass();
                            throw ((ce9) Q).b;
                        }
                        xa3Var.a = q97Var;
                        xa3Var.b = this;
                        xa3Var.c = r11;
                        xa3Var.f = 2;
                        Object f = f(xa3Var);
                        this = this;
                        gs2Var = r11;
                    }
                    return m03Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new bn9(th);
                    a = dn9.a(r11);
                    ?? r9222 = (gs2) this;
                    if (a == null) {
                    }
                    return ojc.a;
                }
                hw4 hw4Var2 = q97Var.a;
                d03 d03Var2 = q97Var.d;
                xa3Var.a = gs2Var;
                xa3Var.b = null;
                xa3Var.c = null;
                xa3Var.f = 3;
                c = r9.c().c(new fb3((jb3) r9, d03Var2, hw4Var2, (qz2) null), xa3Var);
                gs2Var2 = gs2Var;
            }
        }
        xa3Var = new xa3(this, rz2Var);
        ?? r112 = xa3Var.d;
        i = xa3Var.f;
        m03 m03Var2 = m03.a;
        if (i == 0) {
        }
        hw4 hw4Var22 = q97Var.a;
        d03 d03Var22 = q97Var.d;
        xa3Var.a = gs2Var;
        xa3Var.b = null;
        xa3Var.c = null;
        xa3Var.f = 3;
        c = r9.c().c(new fb3((jb3) r9, d03Var22, hw4Var22, (qz2) null), xa3Var);
        gs2Var2 = gs2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(rz2 rz2Var) {
        ya3 ya3Var;
        int i;
        kq7 kq7Var;
        int i2;
        try {
            if (rz2Var instanceof ya3) {
                ya3Var = (ya3) rz2Var;
                int i3 = ya3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ya3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ya3Var.c;
                    i = ya3Var.e;
                    qz2 qz2Var = null;
                    if (i != 0) {
                        c9f.b(obj);
                        ya3Var.a = this;
                        kq7Var = this.e;
                        ya3Var.b = kq7Var;
                        ya3Var.e = 1;
                        Object d = kq7Var.d(ya3Var);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kq7 kq7Var2 = ya3Var.b;
                        jb3 jb3Var = ya3Var.a;
                        c9f.b(obj);
                        kq7Var = kq7Var2;
                        this = jb3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = u5e.b(this.c, new za3(this, qz2Var, (byte) 0));
                    }
                    kq7Var.f(null);
                    return ojc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            kq7Var.f(null);
            return ojc.a;
        } catch (Throwable th) {
            kq7Var.f(null);
            throw th;
        }
        ya3Var = new ya3(this, rz2Var);
        Object obj2 = ya3Var.c;
        i = ya3Var.e;
        qz2 qz2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.a0(r0) != r4) goto L26;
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
    public final Object f(rz2 rz2Var) {
        ab3 ab3Var;
        int i;
        int intValue;
        jb3 jb3Var;
        int i2;
        Throwable th;
        try {
            if (rz2Var instanceof ab3) {
                ab3Var = (ab3) rz2Var;
                int i3 = ab3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ab3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ab3Var.c;
                    i = ab3Var.e;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        c9f.b(obj);
                        xx5 c = c();
                        ab3Var.a = this;
                        ab3Var.e = 1;
                        obj = c.b(ab3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ab3Var.b;
                            jb3Var = ab3Var.a;
                            try {
                                c9f.b(obj);
                                return ojc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                jb3Var.h.W(new ce9(i2, th));
                                throw th;
                            }
                        }
                        this = ab3Var.a;
                        c9f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    aia aiaVar = this.i;
                    ab3Var.a = this;
                    ab3Var.b = intValue;
                    ab3Var.e = 2;
                }
            }
            aia aiaVar2 = this.i;
            ab3Var.a = this;
            ab3Var.b = intValue;
            ab3Var.e = 2;
        } catch (Throwable th3) {
            jb3Var = this;
            i2 = intValue;
            th = th3;
            jb3Var.h.W(new ce9(i2, th));
            throw th;
        }
        ab3Var = new ab3(this, rz2Var);
        Object obj2 = ab3Var.c;
        i = ab3Var.e;
        m03 m03Var2 = m03.a;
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
    public final Object g(boolean z, qz2 qz2Var) {
        bb3 bb3Var;
        int i;
        m03 m03Var;
        jb3 jb3Var;
        fab fabVar;
        boolean z2;
        jb3 jb3Var2;
        g68 g68Var;
        if (qz2Var instanceof bb3) {
            bb3Var = (bb3) qz2Var;
            int i2 = bb3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bb3Var.f = i2 - TLObject.FLAG_31;
                Object obj = bb3Var.d;
                i = bb3Var.f;
                qz2 qz2Var2 = null;
                m03Var = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    fab Q = this.h.Q();
                    if (Q instanceof uic) {
                        trb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    xx5 c = c();
                    bb3Var.a = this;
                    bb3Var.b = Q;
                    bb3Var.c = z;
                    bb3Var.f = 1;
                    Object b = c.b(bb3Var);
                    if (b != m03Var) {
                        jb3Var = this;
                        fabVar = Q;
                        obj = b;
                    }
                    return m03Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        jb3Var2 = bb3Var.a;
                        c9f.b(obj);
                        g68Var = (g68) obj;
                        fab fabVar2 = (fab) g68Var.a;
                        if (((Boolean) g68Var.b).booleanValue()) {
                        }
                        return fabVar2;
                    }
                    if (i != 3) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jb3Var2 = bb3Var.a;
                    c9f.b(obj);
                    g68Var = (g68) obj;
                    fab fabVar22 = (fab) g68Var.a;
                    if (((Boolean) g68Var.b).booleanValue()) {
                        jb3Var2.h.W(fabVar22);
                    }
                    return fabVar22;
                }
                z = bb3Var.c;
                fabVar = bb3Var.b;
                jb3Var = bb3Var.a;
                c9f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = fabVar instanceof f93;
                int i3 = !z2 ? fabVar.a : -1;
                if (!z2 && intValue == i3) {
                    return fabVar;
                }
                if (z) {
                    xx5 c2 = jb3Var.c();
                    db3 db3Var = new db3(jb3Var, i3, qz2Var2, (byte) 0);
                    bb3Var.a = jb3Var;
                    bb3Var.b = null;
                    bb3Var.f = 3;
                    obj = c2.e(db3Var, bb3Var);
                    if (obj != m03Var) {
                        jb3Var2 = jb3Var;
                        g68Var = (g68) obj;
                        fab fabVar222 = (fab) g68Var.a;
                        if (((Boolean) g68Var.b).booleanValue()) {
                        }
                        return fabVar222;
                    }
                } else {
                    xx5 c3 = jb3Var.c();
                    cb3 cb3Var = new cb3(jb3Var, null);
                    bb3Var.a = jb3Var;
                    bb3Var.b = null;
                    bb3Var.f = 2;
                    obj = c3.c(cb3Var, bb3Var);
                    if (obj != m03Var) {
                        jb3Var2 = jb3Var;
                        g68Var = (g68) obj;
                        fab fabVar2222 = (fab) g68Var.a;
                        if (((Boolean) g68Var.b).booleanValue()) {
                        }
                        return fabVar2222;
                    }
                }
                return m03Var;
            }
        }
        bb3Var = new bb3(this, qz2Var);
        Object obj2 = bb3Var.d;
        i = bb3Var.f;
        qz2 qz2Var22 = null;
        m03Var = m03.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = fabVar instanceof f93;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return m03Var;
    }

    @Override // ja3
    public final kq4 getData() {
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
    public final Object h(boolean z, rz2 rz2Var) {
        eb3 eb3Var;
        int i;
        ph9 ph9Var;
        q03 q03Var;
        jb3 jb3Var;
        boolean z2;
        ph9 ph9Var2;
        q03 q03Var2;
        Object c;
        nh9 nh9Var;
        ph9 ph9Var3;
        jb3 jb3Var2;
        int i2;
        Object obj;
        if (rz2Var instanceof eb3) {
            eb3Var = (eb3) rz2Var;
            int i3 = eb3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                eb3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = eb3Var.h;
                i = eb3Var.r;
                byte b = 1;
                qz2 qz2Var = null;
                m03 m03Var = m03.a;
                switch (i) {
                    case 0:
                        c9f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            xx5 c2 = c();
                            eb3Var.a = this;
                            eb3Var.e = z;
                            eb3Var.r = 3;
                            obj2 = c2.b(eb3Var);
                            break;
                        } else {
                            eb3Var.a = this;
                            eb3Var.e = z;
                            eb3Var.r = 1;
                            obj2 = ((fh4) this.j.getValue()).a(new sa3(i4, qz2Var), eb3Var);
                            break;
                        }
                        return m03Var;
                    case 1:
                        z = eb3Var.e;
                        this = (jb3) eb3Var.a;
                        c9f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        xx5 c3 = this.c();
                        eb3Var.a = this;
                        eb3Var.b = obj2;
                        eb3Var.e = z;
                        eb3Var.f = hashCode;
                        eb3Var.r = 2;
                        Object b2 = c3.b(eb3Var);
                        if (b2 != m03Var) {
                            jb3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new f93(i2, ((Number) obj2).intValue(), obj);
                        }
                        return m03Var;
                    case 2:
                        i2 = eb3Var.f;
                        z = eb3Var.e;
                        obj = eb3Var.b;
                        jb3Var2 = (jb3) eb3Var.a;
                        try {
                            c9f.b(obj2);
                            return new f93(i2, ((Number) obj2).intValue(), obj);
                        } catch (q03 e) {
                            e = e;
                            this = jb3Var2;
                            ph9Var = new ph9();
                            lx8 lx8Var = this.b;
                            eb3Var.a = this;
                            eb3Var.b = e;
                            eb3Var.c = ph9Var;
                            eb3Var.d = ph9Var;
                            eb3Var.e = z;
                            eb3Var.r = 5;
                            Object invoke = ((tv4) lx8Var.b).invoke(e);
                            if (invoke != m03Var) {
                                q03Var = e;
                                obj2 = invoke;
                                jb3Var = this;
                                z2 = z;
                                ph9Var2 = ph9Var;
                                ph9Var2.a = obj2;
                                nh9 nh9Var2 = new nh9();
                                try {
                                    fb3 fb3Var = new fb3(ph9Var, jb3Var, nh9Var2, (qz2) null);
                                    eb3Var.a = q03Var;
                                    eb3Var.b = ph9Var;
                                    eb3Var.c = nh9Var2;
                                    eb3Var.d = null;
                                    eb3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != m03Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    q03Var2 = q03Var;
                                    wve.a(q03Var2, th);
                                    throw q03Var2;
                                }
                            }
                            return m03Var;
                        }
                    case 3:
                        z = eb3Var.e;
                        this = (jb3) eb3Var.a;
                        c9f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        xx5 c4 = this.c();
                        db3 db3Var = new db3(this, intValue, qz2Var, b);
                        eb3Var.a = this;
                        eb3Var.e = z;
                        eb3Var.r = 4;
                        obj2 = c4.e(db3Var, eb3Var);
                        break;
                    case 4:
                        boolean z3 = eb3Var.e;
                        c9f.b(obj2);
                        return (f93) obj2;
                    case 5:
                        z2 = eb3Var.e;
                        ph9Var2 = eb3Var.d;
                        ph9Var = (ph9) eb3Var.c;
                        q03Var = (q03) eb3Var.b;
                        jb3Var = (jb3) eb3Var.a;
                        c9f.b(obj2);
                        ph9Var2.a = obj2;
                        nh9 nh9Var22 = new nh9();
                        fb3 fb3Var2 = new fb3(ph9Var, jb3Var, nh9Var22, (qz2) null);
                        eb3Var.a = q03Var;
                        eb3Var.b = ph9Var;
                        eb3Var.c = nh9Var22;
                        eb3Var.d = null;
                        eb3Var.r = 6;
                        if (z2) {
                            c = jb3Var.c().c(new s93(fb3Var2, qz2Var, b), eb3Var);
                        } else {
                            jb3Var.getClass();
                            c = fb3Var2.invoke(eb3Var);
                        }
                        if (c != m03Var) {
                            nh9Var = nh9Var22;
                            ph9Var3 = ph9Var;
                            Object obj3 = ph9Var3.a;
                            return new f93(obj3 != null ? obj3.hashCode() : 0, nh9Var.a, obj3);
                        }
                        return m03Var;
                    case 6:
                        nh9Var = (nh9) eb3Var.c;
                        ph9Var3 = (ph9) eb3Var.b;
                        q03Var2 = (q03) eb3Var.a;
                        try {
                            c9f.b(obj2);
                            Object obj32 = ph9Var3.a;
                            return new f93(obj32 != null ? obj32.hashCode() : 0, nh9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            wve.a(q03Var2, th);
                            throw q03Var2;
                        }
                    default:
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        eb3Var = new eb3(this, rz2Var);
        Object obj22 = eb3Var.h;
        i = eb3Var.r;
        byte b3 = 1;
        qz2 qz2Var2 = null;
        m03 m03Var2 = m03.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, rz2 rz2Var) {
        hb3 hb3Var;
        int i;
        nh9 nh9Var;
        if (rz2Var instanceof hb3) {
            hb3Var = (hb3) rz2Var;
            int i2 = hb3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hb3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = hb3Var.b;
                i = hb3Var.d;
                if (i != 0) {
                    c9f.b(obj2);
                    nh9 nh9Var2 = new nh9();
                    fh4 fh4Var = (fh4) this.j.getValue();
                    ib3 ib3Var = new ib3(nh9Var2, this, obj, z, null);
                    hb3Var.a = nh9Var2;
                    hb3Var.d = 1;
                    Object b = fh4Var.b(ib3Var, hb3Var);
                    m03 m03Var = m03.a;
                    if (b == m03Var) {
                        return m03Var;
                    }
                    nh9Var = nh9Var2;
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nh9Var = hb3Var.a;
                    c9f.b(obj2);
                }
                return new Integer(nh9Var.a);
            }
        }
        hb3Var = new hb3(this, rz2Var);
        Object obj22 = hb3Var.b;
        i = hb3Var.d;
        if (i != 0) {
        }
        return new Integer(nh9Var.a);
    }
}
