// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class u93 implements u83 {
    public final ye4 a;
    public final bc9 b;
    public final yy2 c;
    public final ru8 d;
    public int f;
    public tva g;
    public final sda i;
    public final wlb j;
    public final wlb k;
    public final e4d l;
    public final jn7 e = new jn7();
    public final vr9 h = new vr9((byte) 27);

    public u93(ye4 ye4Var, List list, bc9 bc9Var, yy2 yy2Var) {
        this.a = ye4Var;
        this.b = bc9Var;
        this.c = yy2Var;
        dy2 dy2Var = null;
        byte b = 0;
        this.d = new ru8(new g93(this, dy2Var, b), (byte) 9);
        sda sdaVar = new sda();
        sdaVar.d = this;
        sdaVar.a = new jn7();
        sdaVar.b = h4e.a();
        sdaVar.c = vm2.k(list);
        this.i = sdaVar;
        this.j = new wlb(new z83(this, (byte) 1));
        this.k = new wlb(new z83(this, b));
        this.l = new e4d(yy2Var, new r93(this, b), new wi1(this, dy2Var, (byte) 5));
    }

    @Override // u83
    public final Object a(gu4 gu4Var, ey2 ey2Var) {
        sfc sfcVar = (sfc) ey2Var.getContext().get(dk7.d);
        if (sfcVar != null) {
            sfcVar.a(this);
        }
        return k0e.c(new sfc(sfcVar, this), new vi1(this, gu4Var, null, (byte) 1), ey2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ey2 ey2Var) {
        h93 h93Var;
        int i;
        jn7 jn7Var;
        int i2;
        try {
            if (ey2Var instanceof h93) {
                h93Var = (h93) ey2Var;
                int i3 = h93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    h93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = h93Var.c;
                    i = h93Var.e;
                    if (i != 0) {
                        m3f.b(obj);
                        h93Var.a = this;
                        jn7Var = this.e;
                        h93Var.b = jn7Var;
                        h93Var.e = 1;
                        Object d = jn7Var.d(h93Var);
                        zy2 zy2Var = zy2.a;
                        if (d == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jn7 jn7Var2 = h93Var.b;
                        u93 u93Var = h93Var.a;
                        m3f.b(obj);
                        jn7Var = jn7Var2;
                        this = u93Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        tva tvaVar = this.g;
                        if (tvaVar != null) {
                            tvaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    jn7Var.f(null);
                    return lec.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            jn7Var.f(null);
            return lec.a;
        } catch (Throwable th) {
            jn7Var.f(null);
            throw th;
        }
        h93Var = new h93(this, ey2Var);
        Object obj2 = h93Var.c;
        i = h93Var.e;
        if (i != 0) {
        }
    }

    public final nu5 c() {
        return (nu5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, yq2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [bj9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [u93] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [u93] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [uy5, yq2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [xq2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(o67 o67Var, ey2 ey2Var) {
        i93 i93Var;
        int i;
        Throwable th;
        Throwable a;
        yq2 yq2Var;
        ?? r9;
        Object c;
        yq2 yq2Var2;
        if (ey2Var instanceof i93) {
            i93Var = (i93) ey2Var;
            int i2 = i93Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                i93Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = i93Var.d;
                i = i93Var.f;
                zy2 zy2Var = zy2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                yq2 yq2Var3 = i93Var.c;
                                u93 u93Var = i93Var.b;
                                o67 o67Var2 = (o67) i93Var.a;
                                m3f.b(r11);
                                yq2Var = yq2Var3;
                                r9 = u93Var;
                                o67Var = o67Var2;
                            } else if (i != 3) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (xq2) i93Var.a;
                        m3f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new bj9(th);
                        a = cj9.a(r11);
                        ?? r92 = (yq2) this;
                        if (a == null) {
                        }
                        return lec.a;
                    }
                    a = cj9.a(r11);
                    ?? r922 = (yq2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return lec.a;
                }
                m3f.b(r11);
                r11 = o67Var.b;
                try {
                    h5b v = this.h.v();
                    if (v instanceof q73) {
                        gu4 gu4Var = o67Var.a;
                        qy2 qy2Var = o67Var.d;
                        i93Var.a = r11;
                        i93Var.f = 1;
                        c = c().c(new q93((u93) this, qy2Var, gu4Var, (dy2) null), i93Var);
                        yq2Var2 = r11;
                    } else {
                        if (!(v instanceof s99 ? true : v instanceof tdc)) {
                            if (v instanceof tj4) {
                                throw ((tj4) v).b;
                            }
                            throw new cr2();
                        }
                        if (v != o67Var.c) {
                            v.getClass();
                            throw ((s99) v).b;
                        }
                        i93Var.a = o67Var;
                        i93Var.b = this;
                        i93Var.c = r11;
                        i93Var.f = 2;
                        Object f = f(i93Var);
                        this = this;
                        yq2Var = r11;
                    }
                    return zy2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new bj9(th);
                    a = cj9.a(r11);
                    ?? r9222 = (yq2) this;
                    if (a == null) {
                    }
                    return lec.a;
                }
                gu4 gu4Var2 = o67Var.a;
                qy2 qy2Var2 = o67Var.d;
                i93Var.a = yq2Var;
                i93Var.b = null;
                i93Var.c = null;
                i93Var.f = 3;
                c = r9.c().c(new q93((u93) r9, qy2Var2, gu4Var2, (dy2) null), i93Var);
                yq2Var2 = yq2Var;
            }
        }
        i93Var = new i93(this, ey2Var);
        ?? r112 = i93Var.d;
        i = i93Var.f;
        zy2 zy2Var2 = zy2.a;
        if (i == 0) {
        }
        gu4 gu4Var22 = o67Var.a;
        qy2 qy2Var22 = o67Var.d;
        i93Var.a = yq2Var;
        i93Var.b = null;
        i93Var.c = null;
        i93Var.f = 3;
        c = r9.c().c(new q93((u93) r9, qy2Var22, gu4Var22, (dy2) null), i93Var);
        yq2Var2 = yq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ey2 ey2Var) {
        j93 j93Var;
        int i;
        jn7 jn7Var;
        int i2;
        try {
            if (ey2Var instanceof j93) {
                j93Var = (j93) ey2Var;
                int i3 = j93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    j93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = j93Var.c;
                    i = j93Var.e;
                    dy2 dy2Var = null;
                    if (i != 0) {
                        m3f.b(obj);
                        j93Var.a = this;
                        jn7Var = this.e;
                        j93Var.b = jn7Var;
                        j93Var.e = 1;
                        Object d = jn7Var.d(j93Var);
                        zy2 zy2Var = zy2.a;
                        if (d == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jn7 jn7Var2 = j93Var.b;
                        u93 u93Var = j93Var.a;
                        m3f.b(obj);
                        jn7Var = jn7Var2;
                        this = u93Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = k0e.b(this.c, new k93(this, dy2Var, (byte) 0));
                    }
                    jn7Var.f(null);
                    return lec.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            jn7Var.f(null);
            return lec.a;
        } catch (Throwable th) {
            jn7Var.f(null);
            throw th;
        }
        j93Var = new j93(this, ey2Var);
        Object obj2 = j93Var.c;
        i = j93Var.e;
        dy2 dy2Var2 = null;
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
    public final Object f(ey2 ey2Var) {
        l93 l93Var;
        int i;
        int intValue;
        u93 u93Var;
        int i2;
        Throwable th;
        try {
            if (ey2Var instanceof l93) {
                l93Var = (l93) ey2Var;
                int i3 = l93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    l93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = l93Var.c;
                    i = l93Var.e;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj);
                        nu5 c = c();
                        l93Var.a = this;
                        l93Var.e = 1;
                        obj = c.b(l93Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = l93Var.b;
                            u93Var = l93Var.a;
                            try {
                                m3f.b(obj);
                                return lec.a;
                            } catch (Throwable th2) {
                                th = th2;
                                u93Var.h.F(new s99(i2, th));
                                throw th;
                            }
                        }
                        this = l93Var.a;
                        m3f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    sda sdaVar = this.i;
                    l93Var.a = this;
                    l93Var.b = intValue;
                    l93Var.e = 2;
                }
            }
            sda sdaVar2 = this.i;
            l93Var.a = this;
            l93Var.b = intValue;
            l93Var.e = 2;
        } catch (Throwable th3) {
            u93Var = this;
            i2 = intValue;
            th = th3;
            u93Var.h.F(new s99(i2, th));
            throw th;
        }
        l93Var = new l93(this, ey2Var);
        Object obj2 = l93Var.c;
        i = l93Var.e;
        zy2 zy2Var2 = zy2.a;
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
    public final Object g(boolean z, dy2 dy2Var) {
        m93 m93Var;
        int i;
        zy2 zy2Var;
        u93 u93Var;
        h5b h5bVar;
        boolean z2;
        u93 u93Var2;
        a28 a28Var;
        if (dy2Var instanceof m93) {
            m93Var = (m93) dy2Var;
            int i2 = m93Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                m93Var.f = i2 - TLObject.FLAG_31;
                Object obj = m93Var.d;
                i = m93Var.f;
                dy2 dy2Var2 = null;
                zy2Var = zy2.a;
                if (i != 0) {
                    m3f.b(obj);
                    h5b v = this.h.v();
                    if (v instanceof tdc) {
                        rmb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    nu5 c = c();
                    m93Var.a = this;
                    m93Var.b = v;
                    m93Var.c = z;
                    m93Var.f = 1;
                    Object b = c.b(m93Var);
                    if (b != zy2Var) {
                        u93Var = this;
                        h5bVar = v;
                        obj = b;
                    }
                    return zy2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        u93Var2 = m93Var.a;
                        m3f.b(obj);
                        a28Var = (a28) obj;
                        h5b h5bVar2 = (h5b) a28Var.a;
                        if (((Boolean) a28Var.b).booleanValue()) {
                        }
                        return h5bVar2;
                    }
                    if (i != 3) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u93Var2 = m93Var.a;
                    m3f.b(obj);
                    a28Var = (a28) obj;
                    h5b h5bVar22 = (h5b) a28Var.a;
                    if (((Boolean) a28Var.b).booleanValue()) {
                        u93Var2.h.F(h5bVar22);
                    }
                    return h5bVar22;
                }
                z = m93Var.c;
                h5bVar = m93Var.b;
                u93Var = m93Var.a;
                m3f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = h5bVar instanceof q73;
                int i3 = !z2 ? h5bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return h5bVar;
                }
                if (z) {
                    nu5 c2 = u93Var.c();
                    o93 o93Var = new o93(u93Var, i3, dy2Var2, (byte) 0);
                    m93Var.a = u93Var;
                    m93Var.b = null;
                    m93Var.f = 3;
                    obj = c2.e(o93Var, m93Var);
                    if (obj != zy2Var) {
                        u93Var2 = u93Var;
                        a28Var = (a28) obj;
                        h5b h5bVar222 = (h5b) a28Var.a;
                        if (((Boolean) a28Var.b).booleanValue()) {
                        }
                        return h5bVar222;
                    }
                } else {
                    nu5 c3 = u93Var.c();
                    n93 n93Var = new n93(u93Var, null);
                    m93Var.a = u93Var;
                    m93Var.b = null;
                    m93Var.f = 2;
                    obj = c3.c(n93Var, m93Var);
                    if (obj != zy2Var) {
                        u93Var2 = u93Var;
                        a28Var = (a28) obj;
                        h5b h5bVar2222 = (h5b) a28Var.a;
                        if (((Boolean) a28Var.b).booleanValue()) {
                        }
                        return h5bVar2222;
                    }
                }
                return zy2Var;
            }
        }
        m93Var = new m93(this, dy2Var);
        Object obj2 = m93Var.d;
        i = m93Var.f;
        dy2 dy2Var22 = null;
        zy2Var = zy2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = h5bVar instanceof q73;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return zy2Var;
    }

    @Override // u83
    public final lo4 getData() {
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
    public final Object h(boolean z, ey2 ey2Var) {
        p93 p93Var;
        int i;
        jd9 jd9Var;
        dz2 dz2Var;
        u93 u93Var;
        boolean z2;
        jd9 jd9Var2;
        dz2 dz2Var2;
        Object c;
        hd9 hd9Var;
        jd9 jd9Var3;
        u93 u93Var2;
        int i2;
        Object obj;
        if (ey2Var instanceof p93) {
            p93Var = (p93) ey2Var;
            int i3 = p93Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                p93Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = p93Var.h;
                i = p93Var.r;
                byte b = 1;
                dy2 dy2Var = null;
                zy2 zy2Var = zy2.a;
                switch (i) {
                    case 0:
                        m3f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            nu5 c2 = c();
                            p93Var.a = this;
                            p93Var.e = z;
                            p93Var.r = 3;
                            obj2 = c2.b(p93Var);
                            break;
                        } else {
                            p93Var.a = this;
                            p93Var.e = z;
                            p93Var.r = 1;
                            obj2 = ((bf4) this.j.getValue()).a(new d93(i4, dy2Var), p93Var);
                            break;
                        }
                        return zy2Var;
                    case 1:
                        z = p93Var.e;
                        this = (u93) p93Var.a;
                        m3f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        nu5 c3 = this.c();
                        p93Var.a = this;
                        p93Var.b = obj2;
                        p93Var.e = z;
                        p93Var.f = hashCode;
                        p93Var.r = 2;
                        Object b2 = c3.b(p93Var);
                        if (b2 != zy2Var) {
                            u93Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new q73(i2, ((Number) obj2).intValue(), obj);
                        }
                        return zy2Var;
                    case 2:
                        i2 = p93Var.f;
                        z = p93Var.e;
                        obj = p93Var.b;
                        u93Var2 = (u93) p93Var.a;
                        try {
                            m3f.b(obj2);
                            return new q73(i2, ((Number) obj2).intValue(), obj);
                        } catch (dz2 e) {
                            e = e;
                            this = u93Var2;
                            jd9Var = new jd9();
                            bc9 bc9Var = this.b;
                            p93Var.a = this;
                            p93Var.b = e;
                            p93Var.c = jd9Var;
                            p93Var.d = jd9Var;
                            p93Var.e = z;
                            p93Var.r = 5;
                            Object invoke = ((st4) bc9Var.b).invoke(e);
                            if (invoke != zy2Var) {
                                dz2Var = e;
                                obj2 = invoke;
                                u93Var = this;
                                z2 = z;
                                jd9Var2 = jd9Var;
                                jd9Var2.a = obj2;
                                hd9 hd9Var2 = new hd9();
                                try {
                                    q93 q93Var = new q93(jd9Var, u93Var, hd9Var2, (dy2) null);
                                    p93Var.a = dz2Var;
                                    p93Var.b = jd9Var;
                                    p93Var.c = hd9Var2;
                                    p93Var.d = null;
                                    p93Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != zy2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    dz2Var2 = dz2Var;
                                    iqe.a(dz2Var2, th);
                                    throw dz2Var2;
                                }
                            }
                            return zy2Var;
                        }
                    case 3:
                        z = p93Var.e;
                        this = (u93) p93Var.a;
                        m3f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        nu5 c4 = this.c();
                        o93 o93Var = new o93(this, intValue, dy2Var, b);
                        p93Var.a = this;
                        p93Var.e = z;
                        p93Var.r = 4;
                        obj2 = c4.e(o93Var, p93Var);
                        break;
                    case 4:
                        boolean z3 = p93Var.e;
                        m3f.b(obj2);
                        return (q73) obj2;
                    case 5:
                        z2 = p93Var.e;
                        jd9Var2 = p93Var.d;
                        jd9Var = (jd9) p93Var.c;
                        dz2Var = (dz2) p93Var.b;
                        u93Var = (u93) p93Var.a;
                        m3f.b(obj2);
                        jd9Var2.a = obj2;
                        hd9 hd9Var22 = new hd9();
                        q93 q93Var2 = new q93(jd9Var, u93Var, hd9Var22, (dy2) null);
                        p93Var.a = dz2Var;
                        p93Var.b = jd9Var;
                        p93Var.c = hd9Var22;
                        p93Var.d = null;
                        p93Var.r = 6;
                        if (z2) {
                            c = u93Var.c().c(new d83(q93Var2, dy2Var, b), p93Var);
                        } else {
                            u93Var.getClass();
                            c = q93Var2.invoke(p93Var);
                        }
                        if (c != zy2Var) {
                            hd9Var = hd9Var22;
                            jd9Var3 = jd9Var;
                            Object obj3 = jd9Var3.a;
                            return new q73(obj3 != null ? obj3.hashCode() : 0, hd9Var.a, obj3);
                        }
                        return zy2Var;
                    case 6:
                        hd9Var = (hd9) p93Var.c;
                        jd9Var3 = (jd9) p93Var.b;
                        dz2Var2 = (dz2) p93Var.a;
                        try {
                            m3f.b(obj2);
                            Object obj32 = jd9Var3.a;
                            return new q73(obj32 != null ? obj32.hashCode() : 0, hd9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            iqe.a(dz2Var2, th);
                            throw dz2Var2;
                        }
                    default:
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        p93Var = new p93(this, ey2Var);
        Object obj22 = p93Var.h;
        i = p93Var.r;
        byte b3 = 1;
        dy2 dy2Var2 = null;
        zy2 zy2Var2 = zy2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, ey2 ey2Var) {
        s93 s93Var;
        int i;
        hd9 hd9Var;
        if (ey2Var instanceof s93) {
            s93Var = (s93) ey2Var;
            int i2 = s93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                s93Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = s93Var.b;
                i = s93Var.d;
                if (i != 0) {
                    m3f.b(obj2);
                    hd9 hd9Var2 = new hd9();
                    bf4 bf4Var = (bf4) this.j.getValue();
                    t93 t93Var = new t93(hd9Var2, this, obj, z, null);
                    s93Var.a = hd9Var2;
                    s93Var.d = 1;
                    Object b = bf4Var.b(t93Var, s93Var);
                    zy2 zy2Var = zy2.a;
                    if (b == zy2Var) {
                        return zy2Var;
                    }
                    hd9Var = hd9Var2;
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hd9Var = s93Var.a;
                    m3f.b(obj2);
                }
                return new Integer(hd9Var.a);
            }
        }
        s93Var = new s93(this, ey2Var);
        Object obj22 = s93Var.b;
        i = s93Var.d;
        if (i != 0) {
        }
        return new Integer(hd9Var.a);
    }
}
