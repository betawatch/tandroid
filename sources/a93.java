// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a93 implements a83 {
    public final sf4 a;
    public final fx6 b;
    public final cy2 c;
    public final fx6 d;
    public int f;
    public xta g;
    public final r7g i;
    public final vjb j;
    public final vjb k;
    public final r7g l;
    public final on7 e = new on7();
    public final b93 h = new b93((byte) 0);

    public a93(sf4 sf4Var, List list, fx6 fx6Var, cy2 cy2Var) {
        this.a = sf4Var;
        this.b = fx6Var;
        this.c = cy2Var;
        hx2 hx2Var = null;
        byte b = 0;
        this.d = new fx6((Object) new m83(this, hx2Var, b), (byte) 25);
        r7g r7gVar = new r7g();
        r7gVar.d = this;
        r7gVar.a = new on7();
        r7gVar.b = eph.a();
        r7gVar.c = zl2.k(list);
        this.i = r7gVar;
        byte b2 = 1;
        this.j = new vjb(new f83(this, b2));
        this.k = new vjb(new f83(this, b));
        x83 x83Var = new x83(this, b);
        gj1 gj1Var = new gj1(this, hx2Var, (byte) 5);
        r7g r7gVar2 = new r7g();
        r7gVar2.a = cy2Var;
        r7gVar2.b = gj1Var;
        r7gVar2.c = cdh.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        r7gVar2.d = new tq9((byte) 7);
        xy5 xy5Var = (xy5) cy2Var.c().get(fk7.c);
        if (xy5Var != null) {
            xy5Var.invokeOnCompletion(new om7(x83Var, r7gVar2, b2));
        }
        this.l = r7gVar2;
    }

    @Override // a83
    public final Object a(vu4 vu4Var, ix2 ix2Var) {
        nhf nhfVar = (nhf) ix2Var.getContext().get(qci.e);
        if (nhfVar != null) {
            nhfVar.a(this);
        }
        return w4h.c(new nhf(nhfVar, this), new fj1(this, vu4Var, null, (byte) 1), ix2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ix2 ix2Var) {
        n83 n83Var;
        int i;
        on7 on7Var;
        int i2;
        try {
            if (ix2Var instanceof n83) {
                n83Var = (n83) ix2Var;
                int i3 = n83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    n83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = n83Var.c;
                    i = n83Var.e;
                    if (i != 0) {
                        x7i.b(obj);
                        n83Var.a = this;
                        on7Var = this.e;
                        n83Var.b = on7Var;
                        n83Var.e = 1;
                        Object d = on7Var.d(n83Var);
                        dy2 dy2Var = dy2.a;
                        if (d == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        on7 on7Var2 = n83Var.b;
                        a93 a93Var = n83Var.a;
                        x7i.b(obj);
                        on7Var = on7Var2;
                        this = a93Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        xta xtaVar = this.g;
                        if (xtaVar != null) {
                            xtaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    on7Var.f(null);
                    return fgf.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            on7Var.f(null);
            return fgf.a;
        } catch (Throwable th) {
            on7Var.f(null);
            throw th;
        }
        n83Var = new n83(this, ix2Var);
        Object obj2 = n83Var.c;
        i = n83Var.e;
        if (i != 0) {
        }
    }

    public final ev5 c() {
        return (ev5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [cq2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [oi9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [a93] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [a93] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [cq2, lz5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [bq2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(u67 u67Var, ix2 ix2Var) {
        o83 o83Var;
        int i;
        Throwable th;
        Throwable a;
        cq2 cq2Var;
        ?? r9;
        Object c;
        cq2 cq2Var2;
        if (ix2Var instanceof o83) {
            o83Var = (o83) ix2Var;
            int i2 = o83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o83Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = o83Var.d;
                i = o83Var.f;
                dy2 dy2Var = dy2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                cq2 cq2Var3 = o83Var.c;
                                a93 a93Var = o83Var.b;
                                u67 u67Var2 = (u67) o83Var.a;
                                x7i.b(r11);
                                cq2Var = cq2Var3;
                                r9 = a93Var;
                                u67Var = u67Var2;
                            } else if (i != 3) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (bq2) o83Var.a;
                        x7i.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new oi9(th);
                        a = pi9.a(r11);
                        ?? r92 = (cq2) this;
                        if (a == null) {
                        }
                        return fgf.a;
                    }
                    a = pi9.a(r11);
                    ?? r922 = (cq2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return fgf.a;
                }
                x7i.b(r11);
                r11 = u67Var.b;
                try {
                    i3b j = this.h.j();
                    if (j instanceof w63) {
                        vu4 vu4Var = u67Var.a;
                        ux2 ux2Var = u67Var.d;
                        o83Var.a = r11;
                        o83Var.f = 1;
                        c = c().c(new w83((a93) this, ux2Var, vu4Var, (hx2) null), o83Var);
                        cq2Var2 = r11;
                    } else {
                        if (!(j instanceof t99 ? true : j instanceof mff)) {
                            if (j instanceof bk4) {
                                throw ((bk4) j).b;
                            }
                            throw new gq2();
                        }
                        if (j != u67Var.c) {
                            j.getClass();
                            throw ((t99) j).b;
                        }
                        o83Var.a = u67Var;
                        o83Var.b = this;
                        o83Var.c = r11;
                        o83Var.f = 2;
                        Object f = f(o83Var);
                        this = this;
                        cq2Var = r11;
                    }
                    return dy2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new oi9(th);
                    a = pi9.a(r11);
                    ?? r9222 = (cq2) this;
                    if (a == null) {
                    }
                    return fgf.a;
                }
                vu4 vu4Var2 = u67Var.a;
                ux2 ux2Var2 = u67Var.d;
                o83Var.a = cq2Var;
                o83Var.b = null;
                o83Var.c = null;
                o83Var.f = 3;
                c = r9.c().c(new w83((a93) r9, ux2Var2, vu4Var2, (hx2) null), o83Var);
                cq2Var2 = cq2Var;
            }
        }
        o83Var = new o83(this, ix2Var);
        ?? r112 = o83Var.d;
        i = o83Var.f;
        dy2 dy2Var2 = dy2.a;
        if (i == 0) {
        }
        vu4 vu4Var22 = u67Var.a;
        ux2 ux2Var22 = u67Var.d;
        o83Var.a = cq2Var;
        o83Var.b = null;
        o83Var.c = null;
        o83Var.f = 3;
        c = r9.c().c(new w83((a93) r9, ux2Var22, vu4Var22, (hx2) null), o83Var);
        cq2Var2 = cq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ix2 ix2Var) {
        p83 p83Var;
        int i;
        on7 on7Var;
        int i2;
        try {
            if (ix2Var instanceof p83) {
                p83Var = (p83) ix2Var;
                int i3 = p83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    p83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = p83Var.c;
                    i = p83Var.e;
                    hx2 hx2Var = null;
                    if (i != 0) {
                        x7i.b(obj);
                        p83Var.a = this;
                        on7Var = this.e;
                        p83Var.b = on7Var;
                        p83Var.e = 1;
                        Object d = on7Var.d(p83Var);
                        dy2 dy2Var = dy2.a;
                        if (d == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        on7 on7Var2 = p83Var.b;
                        a93 a93Var = p83Var.a;
                        x7i.b(obj);
                        on7Var = on7Var2;
                        this = a93Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = w4h.b(this.c, new q83(this, hx2Var, (byte) 0));
                    }
                    on7Var.f(null);
                    return fgf.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            on7Var.f(null);
            return fgf.a;
        } catch (Throwable th) {
            on7Var.f(null);
            throw th;
        }
        p83Var = new p83(this, ix2Var);
        Object obj2 = p83Var.c;
        i = p83Var.e;
        hx2 hx2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.Q(r0) != r4) goto L26;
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
    public final Object f(ix2 ix2Var) {
        r83 r83Var;
        int i;
        int intValue;
        a93 a93Var;
        int i2;
        Throwable th;
        try {
            if (ix2Var instanceof r83) {
                r83Var = (r83) ix2Var;
                int i3 = r83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    r83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = r83Var.c;
                    i = r83Var.e;
                    dy2 dy2Var = dy2.a;
                    if (i != 0) {
                        x7i.b(obj);
                        ev5 c = c();
                        r83Var.a = this;
                        r83Var.e = 1;
                        obj = c.b(r83Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = r83Var.b;
                            a93Var = r83Var.a;
                            try {
                                x7i.b(obj);
                                return fgf.a;
                            } catch (Throwable th2) {
                                th = th2;
                                a93Var.h.K(new t99(i2, th));
                                throw th;
                            }
                        }
                        this = r83Var.a;
                        x7i.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    r7g r7gVar = this.i;
                    r83Var.a = this;
                    r83Var.b = intValue;
                    r83Var.e = 2;
                }
            }
            r7g r7gVar2 = this.i;
            r83Var.a = this;
            r83Var.b = intValue;
            r83Var.e = 2;
        } catch (Throwable th3) {
            a93Var = this;
            i2 = intValue;
            th = th3;
            a93Var.h.K(new t99(i2, th));
            throw th;
        }
        r83Var = new r83(this, ix2Var);
        Object obj2 = r83Var.c;
        i = r83Var.e;
        dy2 dy2Var2 = dy2.a;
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
    public final Object g(boolean z, hx2 hx2Var) {
        s83 s83Var;
        int i;
        dy2 dy2Var;
        a93 a93Var;
        i3b i3bVar;
        boolean z2;
        a93 a93Var2;
        u38 u38Var;
        if (hx2Var instanceof s83) {
            s83Var = (s83) hx2Var;
            int i2 = s83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                s83Var.f = i2 - TLObject.FLAG_31;
                Object obj = s83Var.d;
                i = s83Var.f;
                hx2 hx2Var2 = null;
                dy2Var = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    i3b j = this.h.j();
                    if (j instanceof mff) {
                        une.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ev5 c = c();
                    s83Var.a = this;
                    s83Var.b = j;
                    s83Var.c = z;
                    s83Var.f = 1;
                    Object b = c.b(s83Var);
                    if (b != dy2Var) {
                        a93Var = this;
                        i3bVar = j;
                        obj = b;
                    }
                    return dy2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        a93Var2 = s83Var.a;
                        x7i.b(obj);
                        u38Var = (u38) obj;
                        i3b i3bVar2 = (i3b) u38Var.a;
                        if (((Boolean) u38Var.b).booleanValue()) {
                        }
                        return i3bVar2;
                    }
                    if (i != 3) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a93Var2 = s83Var.a;
                    x7i.b(obj);
                    u38Var = (u38) obj;
                    i3b i3bVar22 = (i3b) u38Var.a;
                    if (((Boolean) u38Var.b).booleanValue()) {
                        a93Var2.h.K(i3bVar22);
                    }
                    return i3bVar22;
                }
                z = s83Var.c;
                i3bVar = s83Var.b;
                a93Var = s83Var.a;
                x7i.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = i3bVar instanceof w63;
                int i3 = !z2 ? i3bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return i3bVar;
                }
                if (z) {
                    ev5 c2 = a93Var.c();
                    u83 u83Var = new u83(a93Var, i3, hx2Var2, (byte) 0);
                    s83Var.a = a93Var;
                    s83Var.b = null;
                    s83Var.f = 3;
                    obj = c2.e(u83Var, s83Var);
                    if (obj != dy2Var) {
                        a93Var2 = a93Var;
                        u38Var = (u38) obj;
                        i3b i3bVar222 = (i3b) u38Var.a;
                        if (((Boolean) u38Var.b).booleanValue()) {
                        }
                        return i3bVar222;
                    }
                } else {
                    ev5 c3 = a93Var.c();
                    t83 t83Var = new t83(a93Var, null);
                    s83Var.a = a93Var;
                    s83Var.b = null;
                    s83Var.f = 2;
                    obj = c3.c(t83Var, s83Var);
                    if (obj != dy2Var) {
                        a93Var2 = a93Var;
                        u38Var = (u38) obj;
                        i3b i3bVar2222 = (i3b) u38Var.a;
                        if (((Boolean) u38Var.b).booleanValue()) {
                        }
                        return i3bVar2222;
                    }
                }
                return dy2Var;
            }
        }
        s83Var = new s83(this, hx2Var);
        Object obj2 = s83Var.d;
        i = s83Var.f;
        hx2 hx2Var22 = null;
        dy2Var = dy2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = i3bVar instanceof w63;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return dy2Var;
    }

    @Override // a83
    public final to4 getData() {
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
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #1 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #1 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, ix2 ix2Var) {
        v83 v83Var;
        int i;
        cd9 cd9Var;
        hy2 hy2Var;
        a93 a93Var;
        boolean z2;
        cd9 cd9Var2;
        hy2 hy2Var2;
        Object c;
        ad9 ad9Var;
        cd9 cd9Var3;
        a93 a93Var2;
        int i2;
        Object obj;
        if (ix2Var instanceof v83) {
            v83Var = (v83) ix2Var;
            int i3 = v83Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                v83Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = v83Var.h;
                i = v83Var.r;
                byte b = 1;
                hx2 hx2Var = null;
                dy2 dy2Var = dy2.a;
                switch (i) {
                    case 0:
                        x7i.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ev5 c2 = c();
                            v83Var.a = this;
                            v83Var.e = z;
                            v83Var.r = 3;
                            obj2 = c2.b(v83Var);
                            break;
                        } else {
                            v83Var.a = this;
                            v83Var.e = z;
                            v83Var.r = 1;
                            obj2 = ((vf4) this.j.getValue()).a(new j83(i4, hx2Var), v83Var);
                            break;
                        }
                        return dy2Var;
                    case 1:
                        z = v83Var.e;
                        this = (a93) v83Var.a;
                        x7i.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ev5 c3 = this.c();
                        v83Var.a = this;
                        v83Var.b = obj2;
                        v83Var.e = z;
                        v83Var.f = hashCode;
                        v83Var.r = 2;
                        Object b2 = c3.b(v83Var);
                        if (b2 != dy2Var) {
                            a93Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new w63(i2, ((Number) obj2).intValue(), obj);
                        }
                        return dy2Var;
                    case 2:
                        i2 = v83Var.f;
                        z = v83Var.e;
                        obj = v83Var.b;
                        a93Var2 = (a93) v83Var.a;
                        try {
                            x7i.b(obj2);
                            return new w63(i2, ((Number) obj2).intValue(), obj);
                        } catch (hy2 e) {
                            e = e;
                            this = a93Var2;
                            cd9Var = new cd9();
                            fx6 fx6Var = this.b;
                            v83Var.a = this;
                            v83Var.b = e;
                            v83Var.c = cd9Var;
                            v83Var.d = cd9Var;
                            v83Var.e = z;
                            v83Var.r = 5;
                            Object invoke = ((hu4) fx6Var.b).invoke(e);
                            if (invoke != dy2Var) {
                                hy2Var = e;
                                obj2 = invoke;
                                a93Var = this;
                                z2 = z;
                                cd9Var2 = cd9Var;
                                cd9Var2.a = obj2;
                                ad9 ad9Var2 = new ad9();
                                try {
                                    w83 w83Var = new w83(cd9Var, a93Var, ad9Var2, (hx2) null);
                                    v83Var.a = hy2Var;
                                    v83Var.b = cd9Var;
                                    v83Var.c = ad9Var2;
                                    v83Var.d = null;
                                    v83Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != dy2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    hy2Var2 = hy2Var;
                                    gwh.a(hy2Var2, th);
                                    throw hy2Var2;
                                }
                            }
                            return dy2Var;
                        }
                    case 3:
                        z = v83Var.e;
                        this = (a93) v83Var.a;
                        x7i.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ev5 c4 = this.c();
                        u83 u83Var = new u83(this, intValue, hx2Var, b);
                        v83Var.a = this;
                        v83Var.e = z;
                        v83Var.r = 4;
                        obj2 = c4.e(u83Var, v83Var);
                        break;
                    case 4:
                        boolean z3 = v83Var.e;
                        x7i.b(obj2);
                        return (w63) obj2;
                    case 5:
                        z2 = v83Var.e;
                        cd9Var2 = v83Var.d;
                        cd9Var = (cd9) v83Var.c;
                        hy2Var = (hy2) v83Var.b;
                        a93Var = (a93) v83Var.a;
                        x7i.b(obj2);
                        cd9Var2.a = obj2;
                        ad9 ad9Var22 = new ad9();
                        w83 w83Var2 = new w83(cd9Var, a93Var, ad9Var22, (hx2) null);
                        v83Var.a = hy2Var;
                        v83Var.b = cd9Var;
                        v83Var.c = ad9Var22;
                        v83Var.d = null;
                        v83Var.r = 6;
                        if (z2) {
                            c = a93Var.c().c(new j73(w83Var2, hx2Var, b), v83Var);
                        } else {
                            a93Var.getClass();
                            c = w83Var2.invoke(v83Var);
                        }
                        if (c != dy2Var) {
                            ad9Var = ad9Var22;
                            cd9Var3 = cd9Var;
                            Object obj3 = cd9Var3.a;
                            return new w63(obj3 != null ? obj3.hashCode() : 0, ad9Var.a, obj3);
                        }
                        return dy2Var;
                    case 6:
                        ad9Var = (ad9) v83Var.c;
                        cd9Var3 = (cd9) v83Var.b;
                        hy2Var2 = (hy2) v83Var.a;
                        try {
                            x7i.b(obj2);
                            Object obj32 = cd9Var3.a;
                            return new w63(obj32 != null ? obj32.hashCode() : 0, ad9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            gwh.a(hy2Var2, th);
                            throw hy2Var2;
                        }
                    default:
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        v83Var = new v83(this, ix2Var);
        Object obj22 = v83Var.h;
        i = v83Var.r;
        byte b3 = 1;
        hx2 hx2Var2 = null;
        dy2 dy2Var2 = dy2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, ix2 ix2Var) {
        y83 y83Var;
        int i;
        ad9 ad9Var;
        if (ix2Var instanceof y83) {
            y83Var = (y83) ix2Var;
            int i2 = y83Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y83Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = y83Var.b;
                i = y83Var.d;
                if (i != 0) {
                    x7i.b(obj2);
                    ad9 ad9Var2 = new ad9();
                    vf4 vf4Var = (vf4) this.j.getValue();
                    z83 z83Var = new z83(ad9Var2, this, obj, z, null);
                    y83Var.a = ad9Var2;
                    y83Var.d = 1;
                    Object b = vf4Var.b(z83Var, y83Var);
                    dy2 dy2Var = dy2.a;
                    if (b == dy2Var) {
                        return dy2Var;
                    }
                    ad9Var = ad9Var2;
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad9Var = y83Var.a;
                    x7i.b(obj2);
                }
                return new Integer(ad9Var.a);
            }
        }
        y83Var = new y83(this, ix2Var);
        Object obj22 = y83Var.b;
        i = y83Var.d;
        if (i != 0) {
        }
        return new Integer(ad9Var.a);
    }
}
