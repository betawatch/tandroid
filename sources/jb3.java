// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jb3 implements ja3 {
    public final bh4 a;
    public final kx8 b;
    public final l03 c;
    public final zz8 d;
    public int f;
    public l0b g;
    public final zha i;
    public final uqb k;
    public final zha l;
    public final jq7 e = new jq7();
    public final pv2 h = new pv2((byte) 22);
    public final uqb j = new uqb(new oa3(this, 1));

    public jb3(bh4 bh4Var, List list, kx8 kx8Var, l03 l03Var) {
        this.a = bh4Var;
        this.b = kx8Var;
        this.c = l03Var;
        qz2 qz2Var = null;
        byte b = 0;
        this.d = new zz8(new va3(this, qz2Var, b), (byte) 9);
        this.i = new zha(this, list);
        this.k = new uqb(new oa3(this, b));
        this.l = new zha(l03Var, new gb3(this, b), new uj1(this, qz2Var, (byte) 5));
    }

    @Override // ja3
    public final Object a(gw4 gw4Var, rz2 rz2Var) {
        skc skcVar = (skc) rz2Var.getContext().get(hn7.d);
        if (skcVar != null) {
            skcVar.a(this);
        }
        return s5e.c(new skc(skcVar, this), new tj1(this, gw4Var, null, (byte) 1), rz2Var);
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
        jq7 jq7Var;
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
                        a9f.b(obj);
                        wa3Var.a = this;
                        jq7Var = this.e;
                        wa3Var.b = jq7Var;
                        wa3Var.e = 1;
                        Object d = jq7Var.d(wa3Var);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jq7 jq7Var2 = wa3Var.b;
                        jb3 jb3Var = wa3Var.a;
                        a9f.b(obj);
                        jq7Var = jq7Var2;
                        this = jb3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        l0b l0bVar = this.g;
                        if (l0bVar != null) {
                            l0bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    jq7Var.f(null);
                    return mjc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            jq7Var.f(null);
            return mjc.a;
        } catch (Throwable th) {
            jq7Var.f(null);
            throw th;
        }
        wa3Var = new wa3(this, rz2Var);
        Object obj2 = wa3Var.c;
        i = wa3Var.e;
        if (i != 0) {
        }
    }

    public final wx5 c() {
        return (wx5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v3, types: [an9] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [f26, gs2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [fs2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(p97 p97Var, rz2 rz2Var) {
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
                                p97 p97Var2 = (p97) xa3Var.a;
                                a9f.b(r11);
                                gs2Var = gs2Var3;
                                r9 = jb3Var;
                                p97Var = p97Var2;
                            } else if (i != 3) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (fs2) xa3Var.a;
                        a9f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new an9(th);
                        a = cn9.a(r11);
                        ?? r92 = (gs2) this;
                        if (a == null) {
                        }
                        return mjc.a;
                    }
                    a = cn9.a(r11);
                    ?? r922 = (gs2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return mjc.a;
                }
                a9f.b(r11);
                r11 = p97Var.b;
                try {
                    eab Q = this.h.Q();
                    if (Q instanceof f93) {
                        gw4 gw4Var = p97Var.a;
                        d03 d03Var = p97Var.d;
                        xa3Var.a = r11;
                        xa3Var.f = 1;
                        c = c().c(new fb3((jb3) this, d03Var, gw4Var, (qz2) null), xa3Var);
                        gs2Var2 = r11;
                    } else {
                        if (!(Q instanceof be9 ? true : Q instanceof sic)) {
                            if (Q instanceof sl4) {
                                throw ((sl4) Q).b;
                            }
                            throw new ks2();
                        }
                        if (Q != p97Var.c) {
                            Q.getClass();
                            throw ((be9) Q).b;
                        }
                        xa3Var.a = p97Var;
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
                    r11 = new an9(th);
                    a = cn9.a(r11);
                    ?? r9222 = (gs2) this;
                    if (a == null) {
                    }
                    return mjc.a;
                }
                gw4 gw4Var2 = p97Var.a;
                d03 d03Var2 = p97Var.d;
                xa3Var.a = gs2Var;
                xa3Var.b = null;
                xa3Var.c = null;
                xa3Var.f = 3;
                c = r9.c().c(new fb3((jb3) r9, d03Var2, gw4Var2, (qz2) null), xa3Var);
                gs2Var2 = gs2Var;
            }
        }
        xa3Var = new xa3(this, rz2Var);
        ?? r112 = xa3Var.d;
        i = xa3Var.f;
        m03 m03Var2 = m03.a;
        if (i == 0) {
        }
        gw4 gw4Var22 = p97Var.a;
        d03 d03Var22 = p97Var.d;
        xa3Var.a = gs2Var;
        xa3Var.b = null;
        xa3Var.c = null;
        xa3Var.f = 3;
        c = r9.c().c(new fb3((jb3) r9, d03Var22, gw4Var22, (qz2) null), xa3Var);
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
        jq7 jq7Var;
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
                        a9f.b(obj);
                        ya3Var.a = this;
                        jq7Var = this.e;
                        ya3Var.b = jq7Var;
                        ya3Var.e = 1;
                        Object d = jq7Var.d(ya3Var);
                        m03 m03Var = m03.a;
                        if (d == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jq7 jq7Var2 = ya3Var.b;
                        jb3 jb3Var = ya3Var.a;
                        a9f.b(obj);
                        jq7Var = jq7Var2;
                        this = jb3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = s5e.b(this.c, new za3(this, qz2Var, (byte) 0));
                    }
                    jq7Var.f(null);
                    return mjc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            jq7Var.f(null);
            return mjc.a;
        } catch (Throwable th) {
            jq7Var.f(null);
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
                        a9f.b(obj);
                        wx5 c = c();
                        ab3Var.a = this;
                        ab3Var.e = 1;
                        obj = c.b(ab3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ab3Var.b;
                            jb3Var = ab3Var.a;
                            try {
                                a9f.b(obj);
                                return mjc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                jb3Var.h.W(new be9(i2, th));
                                throw th;
                            }
                        }
                        this = ab3Var.a;
                        a9f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    zha zhaVar = this.i;
                    ab3Var.a = this;
                    ab3Var.b = intValue;
                    ab3Var.e = 2;
                }
            }
            zha zhaVar2 = this.i;
            ab3Var.a = this;
            ab3Var.b = intValue;
            ab3Var.e = 2;
        } catch (Throwable th3) {
            jb3Var = this;
            i2 = intValue;
            th = th3;
            jb3Var.h.W(new be9(i2, th));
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
        eab eabVar;
        boolean z2;
        jb3 jb3Var2;
        f68 f68Var;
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
                    a9f.b(obj);
                    eab Q = this.h.Q();
                    if (Q instanceof sic) {
                        prb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    wx5 c = c();
                    bb3Var.a = this;
                    bb3Var.b = Q;
                    bb3Var.c = z;
                    bb3Var.f = 1;
                    Object b = c.b(bb3Var);
                    if (b != m03Var) {
                        jb3Var = this;
                        eabVar = Q;
                        obj = b;
                    }
                    return m03Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        jb3Var2 = bb3Var.a;
                        a9f.b(obj);
                        f68Var = (f68) obj;
                        eab eabVar2 = (eab) f68Var.a;
                        if (((Boolean) f68Var.b).booleanValue()) {
                        }
                        return eabVar2;
                    }
                    if (i != 3) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jb3Var2 = bb3Var.a;
                    a9f.b(obj);
                    f68Var = (f68) obj;
                    eab eabVar22 = (eab) f68Var.a;
                    if (((Boolean) f68Var.b).booleanValue()) {
                        jb3Var2.h.W(eabVar22);
                    }
                    return eabVar22;
                }
                z = bb3Var.c;
                eabVar = bb3Var.b;
                jb3Var = bb3Var.a;
                a9f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = eabVar instanceof f93;
                int i3 = !z2 ? eabVar.a : -1;
                if (!z2 && intValue == i3) {
                    return eabVar;
                }
                if (z) {
                    wx5 c2 = jb3Var.c();
                    db3 db3Var = new db3(jb3Var, i3, qz2Var2, (byte) 0);
                    bb3Var.a = jb3Var;
                    bb3Var.b = null;
                    bb3Var.f = 3;
                    obj = c2.e(db3Var, bb3Var);
                    if (obj != m03Var) {
                        jb3Var2 = jb3Var;
                        f68Var = (f68) obj;
                        eab eabVar222 = (eab) f68Var.a;
                        if (((Boolean) f68Var.b).booleanValue()) {
                        }
                        return eabVar222;
                    }
                } else {
                    wx5 c3 = jb3Var.c();
                    cb3 cb3Var = new cb3(jb3Var, null);
                    bb3Var.a = jb3Var;
                    bb3Var.b = null;
                    bb3Var.f = 2;
                    obj = c3.c(cb3Var, bb3Var);
                    if (obj != m03Var) {
                        jb3Var2 = jb3Var;
                        f68Var = (f68) obj;
                        eab eabVar2222 = (eab) f68Var.a;
                        if (((Boolean) f68Var.b).booleanValue()) {
                        }
                        return eabVar2222;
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
        z2 = eabVar instanceof f93;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return m03Var;
    }

    @Override // ja3
    public final jq4 getData() {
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
        oh9 oh9Var;
        q03 q03Var;
        jb3 jb3Var;
        boolean z2;
        oh9 oh9Var2;
        q03 q03Var2;
        Object c;
        mh9 mh9Var;
        oh9 oh9Var3;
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
                        a9f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            wx5 c2 = c();
                            eb3Var.a = this;
                            eb3Var.e = z;
                            eb3Var.r = 3;
                            obj2 = c2.b(eb3Var);
                            break;
                        } else {
                            eb3Var.a = this;
                            eb3Var.e = z;
                            eb3Var.r = 1;
                            obj2 = ((eh4) this.j.getValue()).a(new sa3(i4, qz2Var), eb3Var);
                            break;
                        }
                        return m03Var;
                    case 1:
                        z = eb3Var.e;
                        this = (jb3) eb3Var.a;
                        a9f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        wx5 c3 = this.c();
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
                            a9f.b(obj2);
                            return new f93(i2, ((Number) obj2).intValue(), obj);
                        } catch (q03 e) {
                            e = e;
                            this = jb3Var2;
                            oh9Var = new oh9();
                            kx8 kx8Var = this.b;
                            eb3Var.a = this;
                            eb3Var.b = e;
                            eb3Var.c = oh9Var;
                            eb3Var.d = oh9Var;
                            eb3Var.e = z;
                            eb3Var.r = 5;
                            Object invoke = ((sv4) kx8Var.b).invoke(e);
                            if (invoke != m03Var) {
                                q03Var = e;
                                obj2 = invoke;
                                jb3Var = this;
                                z2 = z;
                                oh9Var2 = oh9Var;
                                oh9Var2.a = obj2;
                                mh9 mh9Var2 = new mh9();
                                try {
                                    fb3 fb3Var = new fb3(oh9Var, jb3Var, mh9Var2, (qz2) null);
                                    eb3Var.a = q03Var;
                                    eb3Var.b = oh9Var;
                                    eb3Var.c = mh9Var2;
                                    eb3Var.d = null;
                                    eb3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != m03Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    q03Var2 = q03Var;
                                    uve.a(q03Var2, th);
                                    throw q03Var2;
                                }
                            }
                            return m03Var;
                        }
                    case 3:
                        z = eb3Var.e;
                        this = (jb3) eb3Var.a;
                        a9f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        wx5 c4 = this.c();
                        db3 db3Var = new db3(this, intValue, qz2Var, b);
                        eb3Var.a = this;
                        eb3Var.e = z;
                        eb3Var.r = 4;
                        obj2 = c4.e(db3Var, eb3Var);
                        break;
                    case 4:
                        boolean z3 = eb3Var.e;
                        a9f.b(obj2);
                        return (f93) obj2;
                    case 5:
                        z2 = eb3Var.e;
                        oh9Var2 = eb3Var.d;
                        oh9Var = (oh9) eb3Var.c;
                        q03Var = (q03) eb3Var.b;
                        jb3Var = (jb3) eb3Var.a;
                        a9f.b(obj2);
                        oh9Var2.a = obj2;
                        mh9 mh9Var22 = new mh9();
                        fb3 fb3Var2 = new fb3(oh9Var, jb3Var, mh9Var22, (qz2) null);
                        eb3Var.a = q03Var;
                        eb3Var.b = oh9Var;
                        eb3Var.c = mh9Var22;
                        eb3Var.d = null;
                        eb3Var.r = 6;
                        if (z2) {
                            c = jb3Var.c().c(new s93(fb3Var2, qz2Var, b), eb3Var);
                        } else {
                            jb3Var.getClass();
                            c = fb3Var2.invoke(eb3Var);
                        }
                        if (c != m03Var) {
                            mh9Var = mh9Var22;
                            oh9Var3 = oh9Var;
                            Object obj3 = oh9Var3.a;
                            return new f93(obj3 != null ? obj3.hashCode() : 0, mh9Var.a, obj3);
                        }
                        return m03Var;
                    case 6:
                        mh9Var = (mh9) eb3Var.c;
                        oh9Var3 = (oh9) eb3Var.b;
                        q03Var2 = (q03) eb3Var.a;
                        try {
                            a9f.b(obj2);
                            Object obj32 = oh9Var3.a;
                            return new f93(obj32 != null ? obj32.hashCode() : 0, mh9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            uve.a(q03Var2, th);
                            throw q03Var2;
                        }
                    default:
                        prb.b("call to 'resume' before 'invoke' with coroutine");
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
        mh9 mh9Var;
        if (rz2Var instanceof hb3) {
            hb3Var = (hb3) rz2Var;
            int i2 = hb3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hb3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = hb3Var.b;
                i = hb3Var.d;
                if (i != 0) {
                    a9f.b(obj2);
                    mh9 mh9Var2 = new mh9();
                    eh4 eh4Var = (eh4) this.j.getValue();
                    ib3 ib3Var = new ib3(mh9Var2, this, obj, z, null);
                    hb3Var.a = mh9Var2;
                    hb3Var.d = 1;
                    Object b = eh4Var.b(ib3Var, hb3Var);
                    m03 m03Var = m03.a;
                    if (b == m03Var) {
                        return m03Var;
                    }
                    mh9Var = mh9Var2;
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mh9Var = hb3Var.a;
                    a9f.b(obj2);
                }
                return new Integer(mh9Var.a);
            }
        }
        hb3Var = new hb3(this, rz2Var);
        Object obj22 = hb3Var.b;
        i = hb3Var.d;
        if (i != 0) {
        }
        return new Integer(mh9Var.a);
    }
}
