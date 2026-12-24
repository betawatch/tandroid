// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class td3 implements tc3 {
    public final vl4 a;
    public final eg9 b;
    public final s23 c;
    public final r39 d;
    public int f;
    public dab g;
    public final qra i;
    public final d1c k;
    public final omd l;
    public final wx7 e = new wx7();
    public final ew6 h = new ew6((byte) 22);
    public final d1c j = new d1c(new yc3(this, 1));

    public td3(vl4 vl4Var, List list, eg9 eg9Var, s23 s23Var) {
        this.a = vl4Var;
        this.b = eg9Var;
        this.c = s23Var;
        x13 x13Var = null;
        byte b = 0;
        this.d = new r39((Object) new fd3(this, x13Var, b), (byte) 10);
        this.i = new qra(this, list);
        this.k = new d1c(new yc3(this, b));
        this.l = new omd(s23Var, new qd3(this, b), new nl1(this, x13Var, (byte) 5));
    }

    @Override // tc3
    public final Object a(q15 q15Var, y13 y13Var) {
        wvc wvcVar = (wvc) y13Var.getContext().get(vrf.e);
        if (wvcVar != null) {
            wvcVar.a(this);
        }
        return bje.c(new wvc(wvcVar, this), new ml1(this, q15Var, null, (byte) 1), y13Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(y13 y13Var) {
        gd3 gd3Var;
        int i;
        wx7 wx7Var;
        int i2;
        try {
            if (y13Var instanceof gd3) {
                gd3Var = (gd3) y13Var;
                int i3 = gd3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    gd3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = gd3Var.c;
                    i = gd3Var.e;
                    if (i != 0) {
                        jmf.b(obj);
                        gd3Var.a = this;
                        wx7Var = this.e;
                        gd3Var.b = wx7Var;
                        gd3Var.e = 1;
                        Object d = wx7Var.d(gd3Var);
                        t23 t23Var = t23.a;
                        if (d == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wx7 wx7Var2 = gd3Var.b;
                        td3 td3Var = gd3Var.a;
                        jmf.b(obj);
                        wx7Var = wx7Var2;
                        this = td3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        dab dabVar = this.g;
                        if (dabVar != null) {
                            dabVar.cancel(null);
                        }
                        this.g = null;
                    }
                    wx7Var.f(null);
                    return nuc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            wx7Var.f(null);
            return nuc.a;
        } catch (Throwable th) {
            wx7Var.f(null);
            throw th;
        }
        gd3Var = new gd3(this, y13Var);
        Object obj2 = gd3Var.c;
        i = gd3Var.e;
        if (i != 0) {
        }
    }

    public final j46 c() {
        return (j46) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, ou2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [tv9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [td3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [td3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ou2, v86] */
    /* JADX WARN: Type inference failed for: r9v8, types: [nu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(vg7 vg7Var, y13 y13Var) {
        hd3 hd3Var;
        int i;
        Throwable th;
        Throwable a;
        ou2 ou2Var;
        ?? r9;
        Object c;
        ou2 ou2Var2;
        if (y13Var instanceof hd3) {
            hd3Var = (hd3) y13Var;
            int i2 = hd3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hd3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = hd3Var.d;
                i = hd3Var.f;
                t23 t23Var = t23.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                ou2 ou2Var3 = hd3Var.c;
                                td3 td3Var = hd3Var.b;
                                vg7 vg7Var2 = (vg7) hd3Var.a;
                                jmf.b(r11);
                                ou2Var = ou2Var3;
                                r9 = td3Var;
                                vg7Var = vg7Var2;
                            } else if (i != 3) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (nu2) hd3Var.a;
                        jmf.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new tv9(th);
                        a = uv9.a(r11);
                        ?? r92 = (ou2) this;
                        if (a == null) {
                        }
                        return nuc.a;
                    }
                    a = uv9.a(r11);
                    ?? r922 = (ou2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return nuc.a;
                }
                jmf.b(r11);
                r11 = vg7Var.b;
                try {
                    yjb a0 = this.h.a0();
                    if (a0 instanceof pb3) {
                        q15 q15Var = vg7Var.a;
                        k23 k23Var = vg7Var.d;
                        hd3Var.a = r11;
                        hd3Var.f = 1;
                        c = c().c(new pd3((td3) this, k23Var, q15Var, (x13) null), hd3Var);
                        ou2Var2 = r11;
                    } else {
                        if (!(a0 instanceof tm9 ? true : a0 instanceof ttc)) {
                            if (a0 instanceof qq4) {
                                throw ((qq4) a0).b;
                            }
                            throw new su2();
                        }
                        if (a0 != vg7Var.c) {
                            a0.getClass();
                            throw ((tm9) a0).b;
                        }
                        hd3Var.a = vg7Var;
                        hd3Var.b = this;
                        hd3Var.c = r11;
                        hd3Var.f = 2;
                        Object f = f(hd3Var);
                        this = this;
                        ou2Var = r11;
                    }
                    return t23Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new tv9(th);
                    a = uv9.a(r11);
                    ?? r9222 = (ou2) this;
                    if (a == null) {
                    }
                    return nuc.a;
                }
                q15 q15Var2 = vg7Var.a;
                k23 k23Var2 = vg7Var.d;
                hd3Var.a = ou2Var;
                hd3Var.b = null;
                hd3Var.c = null;
                hd3Var.f = 3;
                c = r9.c().c(new pd3((td3) r9, k23Var2, q15Var2, (x13) null), hd3Var);
                ou2Var2 = ou2Var;
            }
        }
        hd3Var = new hd3(this, y13Var);
        ?? r112 = hd3Var.d;
        i = hd3Var.f;
        t23 t23Var2 = t23.a;
        if (i == 0) {
        }
        q15 q15Var22 = vg7Var.a;
        k23 k23Var22 = vg7Var.d;
        hd3Var.a = ou2Var;
        hd3Var.b = null;
        hd3Var.c = null;
        hd3Var.f = 3;
        c = r9.c().c(new pd3((td3) r9, k23Var22, q15Var22, (x13) null), hd3Var);
        ou2Var2 = ou2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(y13 y13Var) {
        id3 id3Var;
        int i;
        wx7 wx7Var;
        int i2;
        try {
            if (y13Var instanceof id3) {
                id3Var = (id3) y13Var;
                int i3 = id3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    id3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = id3Var.c;
                    i = id3Var.e;
                    x13 x13Var = null;
                    if (i != 0) {
                        jmf.b(obj);
                        id3Var.a = this;
                        wx7Var = this.e;
                        id3Var.b = wx7Var;
                        id3Var.e = 1;
                        Object d = wx7Var.d(id3Var);
                        t23 t23Var = t23.a;
                        if (d == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wx7 wx7Var2 = id3Var.b;
                        td3 td3Var = id3Var.a;
                        jmf.b(obj);
                        wx7Var = wx7Var2;
                        this = td3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = bje.b(this.c, new jd3(this, x13Var, (byte) 0));
                    }
                    wx7Var.f(null);
                    return nuc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            wx7Var.f(null);
            return nuc.a;
        } catch (Throwable th) {
            wx7Var.f(null);
            throw th;
        }
        id3Var = new id3(this, y13Var);
        Object obj2 = id3Var.c;
        i = id3Var.e;
        x13 x13Var2 = null;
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
    public final Object f(y13 y13Var) {
        kd3 kd3Var;
        int i;
        int intValue;
        td3 td3Var;
        int i2;
        Throwable th;
        try {
            if (y13Var instanceof kd3) {
                kd3Var = (kd3) y13Var;
                int i3 = kd3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    kd3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = kd3Var.c;
                    i = kd3Var.e;
                    t23 t23Var = t23.a;
                    if (i != 0) {
                        jmf.b(obj);
                        j46 c = c();
                        kd3Var.a = this;
                        kd3Var.e = 1;
                        obj = c.b(kd3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = kd3Var.b;
                            td3Var = kd3Var.a;
                            try {
                                jmf.b(obj);
                                return nuc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                td3Var.h.h0(new tm9(i2, th));
                                throw th;
                            }
                        }
                        this = kd3Var.a;
                        jmf.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    qra qraVar = this.i;
                    kd3Var.a = this;
                    kd3Var.b = intValue;
                    kd3Var.e = 2;
                }
            }
            qra qraVar2 = this.i;
            kd3Var.a = this;
            kd3Var.b = intValue;
            kd3Var.e = 2;
        } catch (Throwable th3) {
            td3Var = this;
            i2 = intValue;
            th = th3;
            td3Var.h.h0(new tm9(i2, th));
            throw th;
        }
        kd3Var = new kd3(this, y13Var);
        Object obj2 = kd3Var.c;
        i = kd3Var.e;
        t23 t23Var2 = t23.a;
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
    public final Object g(boolean z, x13 x13Var) {
        ld3 ld3Var;
        int i;
        t23 t23Var;
        td3 td3Var;
        yjb yjbVar;
        boolean z2;
        td3 td3Var2;
        le8 le8Var;
        if (x13Var instanceof ld3) {
            ld3Var = (ld3) x13Var;
            int i2 = ld3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ld3Var.f = i2 - TLObject.FLAG_31;
                Object obj = ld3Var.d;
                i = ld3Var.f;
                x13 x13Var2 = null;
                t23Var = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    yjb a0 = this.h.a0();
                    if (a0 instanceof ttc) {
                        w5c.h("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    j46 c = c();
                    ld3Var.a = this;
                    ld3Var.b = a0;
                    ld3Var.c = z;
                    ld3Var.f = 1;
                    Object b = c.b(ld3Var);
                    if (b != t23Var) {
                        td3Var = this;
                        yjbVar = a0;
                        obj = b;
                    }
                    return t23Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        td3Var2 = ld3Var.a;
                        jmf.b(obj);
                        le8Var = (le8) obj;
                        yjb yjbVar2 = (yjb) le8Var.a;
                        if (((Boolean) le8Var.b).booleanValue()) {
                        }
                        return yjbVar2;
                    }
                    if (i != 3) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    td3Var2 = ld3Var.a;
                    jmf.b(obj);
                    le8Var = (le8) obj;
                    yjb yjbVar22 = (yjb) le8Var.a;
                    if (((Boolean) le8Var.b).booleanValue()) {
                        td3Var2.h.h0(yjbVar22);
                    }
                    return yjbVar22;
                }
                z = ld3Var.c;
                yjbVar = ld3Var.b;
                td3Var = ld3Var.a;
                jmf.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = yjbVar instanceof pb3;
                int i3 = !z2 ? yjbVar.a : -1;
                if (!z2 && intValue == i3) {
                    return yjbVar;
                }
                if (z) {
                    j46 c2 = td3Var.c();
                    nd3 nd3Var = new nd3(td3Var, i3, x13Var2, (byte) 0);
                    ld3Var.a = td3Var;
                    ld3Var.b = null;
                    ld3Var.f = 3;
                    obj = c2.e(nd3Var, ld3Var);
                    if (obj != t23Var) {
                        td3Var2 = td3Var;
                        le8Var = (le8) obj;
                        yjb yjbVar222 = (yjb) le8Var.a;
                        if (((Boolean) le8Var.b).booleanValue()) {
                        }
                        return yjbVar222;
                    }
                } else {
                    j46 c3 = td3Var.c();
                    md3 md3Var = new md3(td3Var, null);
                    ld3Var.a = td3Var;
                    ld3Var.b = null;
                    ld3Var.f = 2;
                    obj = c3.c(md3Var, ld3Var);
                    if (obj != t23Var) {
                        td3Var2 = td3Var;
                        le8Var = (le8) obj;
                        yjb yjbVar2222 = (yjb) le8Var.a;
                        if (((Boolean) le8Var.b).booleanValue()) {
                        }
                        return yjbVar2222;
                    }
                }
                return t23Var;
            }
        }
        ld3Var = new ld3(this, x13Var);
        Object obj2 = ld3Var.d;
        i = ld3Var.f;
        x13 x13Var22 = null;
        t23Var = t23.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = yjbVar instanceof pb3;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return t23Var;
    }

    @Override // tc3
    public final iv4 getData() {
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
    public final Object h(boolean z, y13 y13Var) {
        od3 od3Var;
        int i;
        fq9 fq9Var;
        x23 x23Var;
        td3 td3Var;
        boolean z2;
        fq9 fq9Var2;
        x23 x23Var2;
        Object c;
        dq9 dq9Var;
        fq9 fq9Var3;
        td3 td3Var2;
        int i2;
        Object obj;
        if (y13Var instanceof od3) {
            od3Var = (od3) y13Var;
            int i3 = od3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                od3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = od3Var.h;
                i = od3Var.r;
                byte b = 1;
                x13 x13Var = null;
                t23 t23Var = t23.a;
                switch (i) {
                    case 0:
                        jmf.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            j46 c2 = c();
                            od3Var.a = this;
                            od3Var.e = z;
                            od3Var.r = 3;
                            obj2 = c2.b(od3Var);
                            break;
                        } else {
                            od3Var.a = this;
                            od3Var.e = z;
                            od3Var.r = 1;
                            obj2 = ((yl4) this.j.getValue()).a(new cd3(i4, x13Var), od3Var);
                            break;
                        }
                        return t23Var;
                    case 1:
                        z = od3Var.e;
                        this = (td3) od3Var.a;
                        jmf.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        j46 c3 = this.c();
                        od3Var.a = this;
                        od3Var.b = obj2;
                        od3Var.e = z;
                        od3Var.f = hashCode;
                        od3Var.r = 2;
                        Object b2 = c3.b(od3Var);
                        if (b2 != t23Var) {
                            td3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new pb3(i2, ((Number) obj2).intValue(), obj);
                        }
                        return t23Var;
                    case 2:
                        i2 = od3Var.f;
                        z = od3Var.e;
                        obj = od3Var.b;
                        td3Var2 = (td3) od3Var.a;
                        try {
                            jmf.b(obj2);
                            return new pb3(i2, ((Number) obj2).intValue(), obj);
                        } catch (x23 e) {
                            e = e;
                            this = td3Var2;
                            fq9Var = new fq9();
                            eg9 eg9Var = this.b;
                            od3Var.a = this;
                            od3Var.b = e;
                            od3Var.c = fq9Var;
                            od3Var.d = fq9Var;
                            od3Var.e = z;
                            od3Var.r = 5;
                            Object invoke = ((c15) eg9Var.b).invoke(e);
                            if (invoke != t23Var) {
                                x23Var = e;
                                obj2 = invoke;
                                td3Var = this;
                                z2 = z;
                                fq9Var2 = fq9Var;
                                fq9Var2.a = obj2;
                                dq9 dq9Var2 = new dq9();
                                try {
                                    pd3 pd3Var = new pd3(fq9Var, td3Var, dq9Var2, (x13) null);
                                    od3Var.a = x23Var;
                                    od3Var.b = fq9Var;
                                    od3Var.c = dq9Var2;
                                    od3Var.d = null;
                                    od3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != t23Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    x23Var2 = x23Var;
                                    i9f.a(x23Var2, th);
                                    throw x23Var2;
                                }
                            }
                            return t23Var;
                        }
                    case 3:
                        z = od3Var.e;
                        this = (td3) od3Var.a;
                        jmf.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        j46 c4 = this.c();
                        nd3 nd3Var = new nd3(this, intValue, x13Var, b);
                        od3Var.a = this;
                        od3Var.e = z;
                        od3Var.r = 4;
                        obj2 = c4.e(nd3Var, od3Var);
                        break;
                    case 4:
                        boolean z3 = od3Var.e;
                        jmf.b(obj2);
                        return (pb3) obj2;
                    case 5:
                        z2 = od3Var.e;
                        fq9Var2 = od3Var.d;
                        fq9Var = (fq9) od3Var.c;
                        x23Var = (x23) od3Var.b;
                        td3Var = (td3) od3Var.a;
                        jmf.b(obj2);
                        fq9Var2.a = obj2;
                        dq9 dq9Var22 = new dq9();
                        pd3 pd3Var2 = new pd3(fq9Var, td3Var, dq9Var22, (x13) null);
                        od3Var.a = x23Var;
                        od3Var.b = fq9Var;
                        od3Var.c = dq9Var22;
                        od3Var.d = null;
                        od3Var.r = 6;
                        if (z2) {
                            c = td3Var.c().c(new cc3(pd3Var2, x13Var, b), od3Var);
                        } else {
                            td3Var.getClass();
                            c = pd3Var2.invoke(od3Var);
                        }
                        if (c != t23Var) {
                            dq9Var = dq9Var22;
                            fq9Var3 = fq9Var;
                            Object obj3 = fq9Var3.a;
                            return new pb3(obj3 != null ? obj3.hashCode() : 0, dq9Var.a, obj3);
                        }
                        return t23Var;
                    case 6:
                        dq9Var = (dq9) od3Var.c;
                        fq9Var3 = (fq9) od3Var.b;
                        x23Var2 = (x23) od3Var.a;
                        try {
                            jmf.b(obj2);
                            Object obj32 = fq9Var3.a;
                            return new pb3(obj32 != null ? obj32.hashCode() : 0, dq9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            i9f.a(x23Var2, th);
                            throw x23Var2;
                        }
                    default:
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        od3Var = new od3(this, y13Var);
        Object obj22 = od3Var.h;
        i = od3Var.r;
        byte b3 = 1;
        x13 x13Var2 = null;
        t23 t23Var2 = t23.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, y13 y13Var) {
        rd3 rd3Var;
        int i;
        dq9 dq9Var;
        if (y13Var instanceof rd3) {
            rd3Var = (rd3) y13Var;
            int i2 = rd3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rd3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = rd3Var.b;
                i = rd3Var.d;
                if (i != 0) {
                    jmf.b(obj2);
                    dq9 dq9Var2 = new dq9();
                    yl4 yl4Var = (yl4) this.j.getValue();
                    sd3 sd3Var = new sd3(dq9Var2, this, obj, z, null);
                    rd3Var.a = dq9Var2;
                    rd3Var.d = 1;
                    Object b = yl4Var.b(sd3Var, rd3Var);
                    t23 t23Var = t23.a;
                    if (b == t23Var) {
                        return t23Var;
                    }
                    dq9Var = dq9Var2;
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dq9Var = rd3Var.a;
                    jmf.b(obj2);
                }
                return new Integer(dq9Var.a);
            }
        }
        rd3Var = new rd3(this, y13Var);
        Object obj22 = rd3Var.b;
        i = rd3Var.d;
        if (i != 0) {
        }
        return new Integer(dq9Var.a);
    }
}
