// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a93 implements a83 {
    public final de4 a;
    public final eb9 b;
    public final fy2 c;
    public final d39 d;
    public int f;
    public oua g;
    public final nca i;
    public final qkb j;
    public final qkb k;
    public final a3d l;
    public final jm7 e = new jm7();
    public final al6 h = new al6((byte) 23);

    public a93(de4 de4Var, List list, eb9 eb9Var, fy2 fy2Var) {
        this.a = de4Var;
        this.b = eb9Var;
        this.c = fy2Var;
        kx2 kx2Var = null;
        byte b = 0;
        this.d = new d39(new m83(this, kx2Var, b), (byte) 7);
        nca ncaVar = new nca();
        ncaVar.d = this;
        ncaVar.a = new jm7();
        ncaVar.b = x2e.a();
        ncaVar.c = cm2.k(list);
        this.i = ncaVar;
        this.j = new qkb(new f83(this, (byte) 1));
        this.k = new qkb(new f83(this, b));
        this.l = new a3d(fy2Var, new x83(this, b), new ki1(this, kx2Var, (byte) 5));
    }

    @Override // a83
    public final Object a(kt4 kt4Var, lx2 lx2Var) {
        lec lecVar = (lec) lx2Var.getContext().get(cj7.d);
        if (lecVar != null) {
            lecVar.a(this);
        }
        return czd.c(new lec(lecVar, this), new ji1(this, kt4Var, null, (byte) 1), lx2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(lx2 lx2Var) {
        n83 n83Var;
        int i;
        jm7 jm7Var;
        int i2;
        try {
            if (lx2Var instanceof n83) {
                n83Var = (n83) lx2Var;
                int i3 = n83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    n83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = n83Var.c;
                    i = n83Var.e;
                    if (i != 0) {
                        e2f.b(obj);
                        n83Var.a = this;
                        jm7Var = this.e;
                        n83Var.b = jm7Var;
                        n83Var.e = 1;
                        Object d = jm7Var.d(n83Var);
                        gy2 gy2Var = gy2.a;
                        if (d == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jm7 jm7Var2 = n83Var.b;
                        a93 a93Var = n83Var.a;
                        e2f.b(obj);
                        jm7Var = jm7Var2;
                        this = a93Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        oua ouaVar = this.g;
                        if (ouaVar != null) {
                            ouaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    jm7Var.f(null);
                    return edc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            jm7Var.f(null);
            return edc.a;
        } catch (Throwable th) {
            jm7Var.f(null);
            throw th;
        }
        n83Var = new n83(this, lx2Var);
        Object obj2 = n83Var.c;
        i = n83Var.e;
        if (i != 0) {
        }
    }

    public final qt5 c() {
        return (qt5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [fq2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [xh9] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [fq2, wx5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [eq2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(q57 q57Var, lx2 lx2Var) {
        o83 o83Var;
        int i;
        Throwable th;
        Throwable a;
        fq2 fq2Var;
        ?? r9;
        Object c;
        fq2 fq2Var2;
        if (lx2Var instanceof o83) {
            o83Var = (o83) lx2Var;
            int i2 = o83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o83Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = o83Var.d;
                i = o83Var.f;
                gy2 gy2Var = gy2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                fq2 fq2Var3 = o83Var.c;
                                a93 a93Var = o83Var.b;
                                q57 q57Var2 = (q57) o83Var.a;
                                e2f.b(r11);
                                fq2Var = fq2Var3;
                                r9 = a93Var;
                                q57Var = q57Var2;
                            } else if (i != 3) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (eq2) o83Var.a;
                        e2f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new xh9(th);
                        a = yh9.a(r11);
                        ?? r92 = (fq2) this;
                        if (a == null) {
                        }
                        return edc.a;
                    }
                    a = yh9.a(r11);
                    ?? r922 = (fq2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return edc.a;
                }
                e2f.b(r11);
                r11 = q57Var.b;
                try {
                    c4b p = this.h.p();
                    if (p instanceof w63) {
                        kt4 kt4Var = q57Var.a;
                        xx2 xx2Var = q57Var.d;
                        o83Var.a = r11;
                        o83Var.f = 1;
                        c = c().c(new w83((a93) this, xx2Var, kt4Var, (kx2) null), o83Var);
                        fq2Var2 = r11;
                    } else {
                        if (!(p instanceof o89 ? true : p instanceof mcc)) {
                            if (p instanceof wi4) {
                                throw ((wi4) p).b;
                            }
                            throw new jq2();
                        }
                        if (p != q57Var.c) {
                            p.getClass();
                            throw ((o89) p).b;
                        }
                        o83Var.a = q57Var;
                        o83Var.b = this;
                        o83Var.c = r11;
                        o83Var.f = 2;
                        Object f = f(o83Var);
                        this = this;
                        fq2Var = r11;
                    }
                    return gy2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new xh9(th);
                    a = yh9.a(r11);
                    ?? r9222 = (fq2) this;
                    if (a == null) {
                    }
                    return edc.a;
                }
                kt4 kt4Var2 = q57Var.a;
                xx2 xx2Var2 = q57Var.d;
                o83Var.a = fq2Var;
                o83Var.b = null;
                o83Var.c = null;
                o83Var.f = 3;
                c = r9.c().c(new w83((a93) r9, xx2Var2, kt4Var2, (kx2) null), o83Var);
                fq2Var2 = fq2Var;
            }
        }
        o83Var = new o83(this, lx2Var);
        ?? r112 = o83Var.d;
        i = o83Var.f;
        gy2 gy2Var2 = gy2.a;
        if (i == 0) {
        }
        kt4 kt4Var22 = q57Var.a;
        xx2 xx2Var22 = q57Var.d;
        o83Var.a = fq2Var;
        o83Var.b = null;
        o83Var.c = null;
        o83Var.f = 3;
        c = r9.c().c(new w83((a93) r9, xx2Var22, kt4Var22, (kx2) null), o83Var);
        fq2Var2 = fq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(lx2 lx2Var) {
        p83 p83Var;
        int i;
        jm7 jm7Var;
        int i2;
        try {
            if (lx2Var instanceof p83) {
                p83Var = (p83) lx2Var;
                int i3 = p83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    p83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = p83Var.c;
                    i = p83Var.e;
                    kx2 kx2Var = null;
                    if (i != 0) {
                        e2f.b(obj);
                        p83Var.a = this;
                        jm7Var = this.e;
                        p83Var.b = jm7Var;
                        p83Var.e = 1;
                        Object d = jm7Var.d(p83Var);
                        gy2 gy2Var = gy2.a;
                        if (d == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jm7 jm7Var2 = p83Var.b;
                        a93 a93Var = p83Var.a;
                        e2f.b(obj);
                        jm7Var = jm7Var2;
                        this = a93Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = czd.b(this.c, new q83(this, kx2Var, (byte) 0));
                    }
                    jm7Var.f(null);
                    return edc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            jm7Var.f(null);
            return edc.a;
        } catch (Throwable th) {
            jm7Var.f(null);
            throw th;
        }
        p83Var = new p83(this, lx2Var);
        Object obj2 = p83Var.c;
        i = p83Var.e;
        kx2 kx2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.F(r0) != r4) goto L26;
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
    public final Object f(lx2 lx2Var) {
        r83 r83Var;
        int i;
        int intValue;
        a93 a93Var;
        int i2;
        Throwable th;
        try {
            if (lx2Var instanceof r83) {
                r83Var = (r83) lx2Var;
                int i3 = r83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    r83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = r83Var.c;
                    i = r83Var.e;
                    gy2 gy2Var = gy2.a;
                    if (i != 0) {
                        e2f.b(obj);
                        qt5 c = c();
                        r83Var.a = this;
                        r83Var.e = 1;
                        obj = c.b(r83Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = r83Var.b;
                            a93Var = r83Var.a;
                            try {
                                e2f.b(obj);
                                return edc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                a93Var.h.G(new o89(i2, th));
                                throw th;
                            }
                        }
                        this = r83Var.a;
                        e2f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    nca ncaVar = this.i;
                    r83Var.a = this;
                    r83Var.b = intValue;
                    r83Var.e = 2;
                }
            }
            nca ncaVar2 = this.i;
            r83Var.a = this;
            r83Var.b = intValue;
            r83Var.e = 2;
        } catch (Throwable th3) {
            a93Var = this;
            i2 = intValue;
            th = th3;
            a93Var.h.G(new o89(i2, th));
            throw th;
        }
        r83Var = new r83(this, lx2Var);
        Object obj2 = r83Var.c;
        i = r83Var.e;
        gy2 gy2Var2 = gy2.a;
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
    public final Object g(boolean z, kx2 kx2Var) {
        s83 s83Var;
        int i;
        gy2 gy2Var;
        a93 a93Var;
        c4b c4bVar;
        boolean z2;
        a93 a93Var2;
        v08 v08Var;
        if (kx2Var instanceof s83) {
            s83Var = (s83) kx2Var;
            int i2 = s83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                s83Var.f = i2 - TLObject.FLAG_31;
                Object obj = s83Var.d;
                i = s83Var.f;
                kx2 kx2Var2 = null;
                gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    c4b p = this.h.p();
                    if (p instanceof mcc) {
                        llb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    qt5 c = c();
                    s83Var.a = this;
                    s83Var.b = p;
                    s83Var.c = z;
                    s83Var.f = 1;
                    Object b = c.b(s83Var);
                    if (b != gy2Var) {
                        a93Var = this;
                        c4bVar = p;
                        obj = b;
                    }
                    return gy2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        a93Var2 = s83Var.a;
                        e2f.b(obj);
                        v08Var = (v08) obj;
                        c4b c4bVar2 = (c4b) v08Var.a;
                        if (((Boolean) v08Var.b).booleanValue()) {
                        }
                        return c4bVar2;
                    }
                    if (i != 3) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a93Var2 = s83Var.a;
                    e2f.b(obj);
                    v08Var = (v08) obj;
                    c4b c4bVar22 = (c4b) v08Var.a;
                    if (((Boolean) v08Var.b).booleanValue()) {
                        a93Var2.h.G(c4bVar22);
                    }
                    return c4bVar22;
                }
                z = s83Var.c;
                c4bVar = s83Var.b;
                a93Var = s83Var.a;
                e2f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = c4bVar instanceof w63;
                int i3 = !z2 ? c4bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return c4bVar;
                }
                if (z) {
                    qt5 c2 = a93Var.c();
                    u83 u83Var = new u83(a93Var, i3, kx2Var2, (byte) 0);
                    s83Var.a = a93Var;
                    s83Var.b = null;
                    s83Var.f = 3;
                    obj = c2.e(u83Var, s83Var);
                    if (obj != gy2Var) {
                        a93Var2 = a93Var;
                        v08Var = (v08) obj;
                        c4b c4bVar222 = (c4b) v08Var.a;
                        if (((Boolean) v08Var.b).booleanValue()) {
                        }
                        return c4bVar222;
                    }
                } else {
                    qt5 c3 = a93Var.c();
                    t83 t83Var = new t83(a93Var, null);
                    s83Var.a = a93Var;
                    s83Var.b = null;
                    s83Var.f = 2;
                    obj = c3.c(t83Var, s83Var);
                    if (obj != gy2Var) {
                        a93Var2 = a93Var;
                        v08Var = (v08) obj;
                        c4b c4bVar2222 = (c4b) v08Var.a;
                        if (((Boolean) v08Var.b).booleanValue()) {
                        }
                        return c4bVar2222;
                    }
                }
                return gy2Var;
            }
        }
        s83Var = new s83(this, kx2Var);
        Object obj2 = s83Var.d;
        i = s83Var.f;
        kx2 kx2Var22 = null;
        gy2Var = gy2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = c4bVar instanceof w63;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return gy2Var;
    }

    @Override // a83
    public final on4 getData() {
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
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #0 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #0 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, lx2 lx2Var) {
        v83 v83Var;
        int i;
        ec9 ec9Var;
        ky2 ky2Var;
        a93 a93Var;
        boolean z2;
        ec9 ec9Var2;
        ky2 ky2Var2;
        Object c;
        cc9 cc9Var;
        ec9 ec9Var3;
        a93 a93Var2;
        int i2;
        Object obj;
        if (lx2Var instanceof v83) {
            v83Var = (v83) lx2Var;
            int i3 = v83Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                v83Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = v83Var.h;
                i = v83Var.r;
                byte b = 1;
                kx2 kx2Var = null;
                gy2 gy2Var = gy2.a;
                switch (i) {
                    case 0:
                        e2f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            qt5 c2 = c();
                            v83Var.a = this;
                            v83Var.e = z;
                            v83Var.r = 3;
                            obj2 = c2.b(v83Var);
                            break;
                        } else {
                            v83Var.a = this;
                            v83Var.e = z;
                            v83Var.r = 1;
                            obj2 = ((ge4) this.j.getValue()).a(new j83(i4, kx2Var), v83Var);
                            break;
                        }
                        return gy2Var;
                    case 1:
                        z = v83Var.e;
                        this = (a93) v83Var.a;
                        e2f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        qt5 c3 = this.c();
                        v83Var.a = this;
                        v83Var.b = obj2;
                        v83Var.e = z;
                        v83Var.f = hashCode;
                        v83Var.r = 2;
                        Object b2 = c3.b(v83Var);
                        if (b2 != gy2Var) {
                            a93Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new w63(i2, ((Number) obj2).intValue(), obj);
                        }
                        return gy2Var;
                    case 2:
                        i2 = v83Var.f;
                        z = v83Var.e;
                        obj = v83Var.b;
                        a93Var2 = (a93) v83Var.a;
                        try {
                            e2f.b(obj2);
                            return new w63(i2, ((Number) obj2).intValue(), obj);
                        } catch (ky2 e) {
                            e = e;
                            this = a93Var2;
                            ec9Var = new ec9();
                            eb9 eb9Var = this.b;
                            v83Var.a = this;
                            v83Var.b = e;
                            v83Var.c = ec9Var;
                            v83Var.d = ec9Var;
                            v83Var.e = z;
                            v83Var.r = 5;
                            Object invoke = ((ws4) eb9Var.b).invoke(e);
                            if (invoke != gy2Var) {
                                ky2Var = e;
                                obj2 = invoke;
                                a93Var = this;
                                z2 = z;
                                ec9Var2 = ec9Var;
                                ec9Var2.a = obj2;
                                cc9 cc9Var2 = new cc9();
                                try {
                                    w83 w83Var = new w83(ec9Var, a93Var, cc9Var2, (kx2) null);
                                    v83Var.a = ky2Var;
                                    v83Var.b = ec9Var;
                                    v83Var.c = cc9Var2;
                                    v83Var.d = null;
                                    v83Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != gy2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    ky2Var2 = ky2Var;
                                    epe.a(ky2Var2, th);
                                    throw ky2Var2;
                                }
                            }
                            return gy2Var;
                        }
                    case 3:
                        z = v83Var.e;
                        this = (a93) v83Var.a;
                        e2f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        qt5 c4 = this.c();
                        u83 u83Var = new u83(this, intValue, kx2Var, b);
                        v83Var.a = this;
                        v83Var.e = z;
                        v83Var.r = 4;
                        obj2 = c4.e(u83Var, v83Var);
                        break;
                    case 4:
                        boolean z3 = v83Var.e;
                        e2f.b(obj2);
                        return (w63) obj2;
                    case 5:
                        z2 = v83Var.e;
                        ec9Var2 = v83Var.d;
                        ec9Var = (ec9) v83Var.c;
                        ky2Var = (ky2) v83Var.b;
                        a93Var = (a93) v83Var.a;
                        e2f.b(obj2);
                        ec9Var2.a = obj2;
                        cc9 cc9Var22 = new cc9();
                        w83 w83Var2 = new w83(ec9Var, a93Var, cc9Var22, (kx2) null);
                        v83Var.a = ky2Var;
                        v83Var.b = ec9Var;
                        v83Var.c = cc9Var22;
                        v83Var.d = null;
                        v83Var.r = 6;
                        if (z2) {
                            c = a93Var.c().c(new j73(w83Var2, kx2Var, b), v83Var);
                        } else {
                            a93Var.getClass();
                            c = w83Var2.invoke(v83Var);
                        }
                        if (c != gy2Var) {
                            cc9Var = cc9Var22;
                            ec9Var3 = ec9Var;
                            Object obj3 = ec9Var3.a;
                            return new w63(obj3 != null ? obj3.hashCode() : 0, cc9Var.a, obj3);
                        }
                        return gy2Var;
                    case 6:
                        cc9Var = (cc9) v83Var.c;
                        ec9Var3 = (ec9) v83Var.b;
                        ky2Var2 = (ky2) v83Var.a;
                        try {
                            e2f.b(obj2);
                            Object obj32 = ec9Var3.a;
                            return new w63(obj32 != null ? obj32.hashCode() : 0, cc9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            epe.a(ky2Var2, th);
                            throw ky2Var2;
                        }
                    default:
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        v83Var = new v83(this, lx2Var);
        Object obj22 = v83Var.h;
        i = v83Var.r;
        byte b3 = 1;
        kx2 kx2Var2 = null;
        gy2 gy2Var2 = gy2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, lx2 lx2Var) {
        y83 y83Var;
        int i;
        cc9 cc9Var;
        if (lx2Var instanceof y83) {
            y83Var = (y83) lx2Var;
            int i2 = y83Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y83Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = y83Var.b;
                i = y83Var.d;
                if (i != 0) {
                    e2f.b(obj2);
                    cc9 cc9Var2 = new cc9();
                    ge4 ge4Var = (ge4) this.j.getValue();
                    z83 z83Var = new z83(cc9Var2, this, obj, z, null);
                    y83Var.a = cc9Var2;
                    y83Var.d = 1;
                    Object b = ge4Var.b(z83Var, y83Var);
                    gy2 gy2Var = gy2.a;
                    if (b == gy2Var) {
                        return gy2Var;
                    }
                    cc9Var = cc9Var2;
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cc9Var = y83Var.a;
                    e2f.b(obj2);
                }
                return new Integer(cc9Var.a);
            }
        }
        y83Var = new y83(this, lx2Var);
        Object obj22 = y83Var.b;
        i = y83Var.d;
        if (i != 0) {
        }
        return new Integer(cc9Var.a);
    }
}
