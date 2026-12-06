// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sa3 implements s93 {
    public final ig4 a;
    public final n59 b;
    public final wz2 c;
    public final he9 d;
    public int f;
    public iya g;
    public final zfa i;
    public final kob j;
    public final kob k;
    public final z6d l;
    public final qo7 e = new qo7();
    public final mhd h = new mhd((byte) 29);

    public sa3(ig4 ig4Var, List list, n59 n59Var, wz2 wz2Var) {
        this.a = ig4Var;
        this.b = n59Var;
        this.c = wz2Var;
        bz2 bz2Var = null;
        byte b = 0;
        byte b2 = 5;
        this.d = new he9(new ea3(this, bz2Var, b), b2);
        zfa zfaVar = new zfa();
        zfaVar.d = this;
        zfaVar.a = new qo7();
        zfaVar.b = a7e.a();
        zfaVar.c = nn2.k(list);
        this.i = zfaVar;
        this.j = new kob(new x93(this, (byte) 1));
        this.k = new kob(new x93(this, b));
        this.l = new z6d(wz2Var, new pa3(this, b), new pj1(this, bz2Var, b2));
    }

    @Override // s93
    public final Object a(ov4 ov4Var, cz2 cz2Var) {
        jic jicVar = (jic) cz2Var.getContext().get(ol7.d);
        if (jicVar != null) {
            jicVar.a(this);
        }
        return e3e.c(new jic(jicVar, this), new oj1(this, ov4Var, null, (byte) 1), cz2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cz2 cz2Var) {
        fa3 fa3Var;
        int i;
        qo7 qo7Var;
        int i2;
        try {
            if (cz2Var instanceof fa3) {
                fa3Var = (fa3) cz2Var;
                int i3 = fa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    fa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = fa3Var.c;
                    i = fa3Var.e;
                    if (i != 0) {
                        i6f.b(obj);
                        fa3Var.a = this;
                        qo7Var = this.e;
                        fa3Var.b = qo7Var;
                        fa3Var.e = 1;
                        Object d = qo7Var.d(fa3Var);
                        xz2 xz2Var = xz2.a;
                        if (d == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qo7 qo7Var2 = fa3Var.b;
                        sa3 sa3Var = fa3Var.a;
                        i6f.b(obj);
                        qo7Var = qo7Var2;
                        this = sa3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        iya iyaVar = this.g;
                        if (iyaVar != null) {
                            iyaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    qo7Var.f(null);
                    return chc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            qo7Var.f(null);
            return chc.a;
        } catch (Throwable th) {
            qo7Var.f(null);
            throw th;
        }
        fa3Var = new fa3(this, cz2Var);
        Object obj2 = fa3Var.c;
        i = fa3Var.e;
        if (i != 0) {
        }
    }

    public final wv5 c() {
        return (wv5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, qr2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [il9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [sa3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [sa3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [f06, qr2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [pr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(z77 z77Var, cz2 cz2Var) {
        ga3 ga3Var;
        int i;
        Throwable th;
        Throwable a;
        qr2 qr2Var;
        ?? r9;
        Object c;
        qr2 qr2Var2;
        if (cz2Var instanceof ga3) {
            ga3Var = (ga3) cz2Var;
            int i2 = ga3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ga3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = ga3Var.d;
                i = ga3Var.f;
                xz2 xz2Var = xz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                qr2 qr2Var3 = ga3Var.c;
                                sa3 sa3Var = ga3Var.b;
                                z77 z77Var2 = (z77) ga3Var.a;
                                i6f.b(r11);
                                qr2Var = qr2Var3;
                                r9 = sa3Var;
                                z77Var = z77Var2;
                            } else if (i != 3) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (pr2) ga3Var.a;
                        i6f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new il9(th);
                        a = jl9.a(r11);
                        ?? r92 = (qr2) this;
                        if (a == null) {
                        }
                        return chc.a;
                    }
                    a = jl9.a(r11);
                    ?? r922 = (qr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return chc.a;
                }
                i6f.b(r11);
                r11 = z77Var.b;
                try {
                    x7b G = this.h.G();
                    if (G instanceof o83) {
                        ov4 ov4Var = z77Var.a;
                        oz2 oz2Var = z77Var.d;
                        ga3Var.a = r11;
                        ga3Var.f = 1;
                        c = c().c(new oa3((sa3) this, oz2Var, ov4Var, (bz2) null), ga3Var);
                        qr2Var2 = r11;
                    } else {
                        if (!(G instanceof ac9 ? true : G instanceof kgc)) {
                            if (G instanceof al4) {
                                throw ((al4) G).b;
                            }
                            throw new ur2();
                        }
                        if (G != z77Var.c) {
                            G.getClass();
                            throw ((ac9) G).b;
                        }
                        ga3Var.a = z77Var;
                        ga3Var.b = this;
                        ga3Var.c = r11;
                        ga3Var.f = 2;
                        Object f = f(ga3Var);
                        this = this;
                        qr2Var = r11;
                    }
                    return xz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new il9(th);
                    a = jl9.a(r11);
                    ?? r9222 = (qr2) this;
                    if (a == null) {
                    }
                    return chc.a;
                }
                ov4 ov4Var2 = z77Var.a;
                oz2 oz2Var2 = z77Var.d;
                ga3Var.a = qr2Var;
                ga3Var.b = null;
                ga3Var.c = null;
                ga3Var.f = 3;
                c = r9.c().c(new oa3((sa3) r9, oz2Var2, ov4Var2, (bz2) null), ga3Var);
                qr2Var2 = qr2Var;
            }
        }
        ga3Var = new ga3(this, cz2Var);
        ?? r112 = ga3Var.d;
        i = ga3Var.f;
        xz2 xz2Var2 = xz2.a;
        if (i == 0) {
        }
        ov4 ov4Var22 = z77Var.a;
        oz2 oz2Var22 = z77Var.d;
        ga3Var.a = qr2Var;
        ga3Var.b = null;
        ga3Var.c = null;
        ga3Var.f = 3;
        c = r9.c().c(new oa3((sa3) r9, oz2Var22, ov4Var22, (bz2) null), ga3Var);
        qr2Var2 = qr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cz2 cz2Var) {
        ha3 ha3Var;
        int i;
        qo7 qo7Var;
        int i2;
        try {
            if (cz2Var instanceof ha3) {
                ha3Var = (ha3) cz2Var;
                int i3 = ha3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ha3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ha3Var.c;
                    i = ha3Var.e;
                    bz2 bz2Var = null;
                    if (i != 0) {
                        i6f.b(obj);
                        ha3Var.a = this;
                        qo7Var = this.e;
                        ha3Var.b = qo7Var;
                        ha3Var.e = 1;
                        Object d = qo7Var.d(ha3Var);
                        xz2 xz2Var = xz2.a;
                        if (d == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qo7 qo7Var2 = ha3Var.b;
                        sa3 sa3Var = ha3Var.a;
                        i6f.b(obj);
                        qo7Var = qo7Var2;
                        this = sa3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = e3e.b(this.c, new ia3(this, bz2Var, (byte) 0));
                    }
                    qo7Var.f(null);
                    return chc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            qo7Var.f(null);
            return chc.a;
        } catch (Throwable th) {
            qo7Var.f(null);
            throw th;
        }
        ha3Var = new ha3(this, cz2Var);
        Object obj2 = ha3Var.c;
        i = ha3Var.e;
        bz2 bz2Var2 = null;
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
    public final Object f(cz2 cz2Var) {
        ja3 ja3Var;
        int i;
        int intValue;
        sa3 sa3Var;
        int i2;
        Throwable th;
        try {
            if (cz2Var instanceof ja3) {
                ja3Var = (ja3) cz2Var;
                int i3 = ja3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ja3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ja3Var.c;
                    i = ja3Var.e;
                    xz2 xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj);
                        wv5 c = c();
                        ja3Var.a = this;
                        ja3Var.e = 1;
                        obj = c.b(ja3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ja3Var.b;
                            sa3Var = ja3Var.a;
                            try {
                                i6f.b(obj);
                                return chc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                sa3Var.h.K(new ac9(i2, th));
                                throw th;
                            }
                        }
                        this = ja3Var.a;
                        i6f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    zfa zfaVar = this.i;
                    ja3Var.a = this;
                    ja3Var.b = intValue;
                    ja3Var.e = 2;
                }
            }
            zfa zfaVar2 = this.i;
            ja3Var.a = this;
            ja3Var.b = intValue;
            ja3Var.e = 2;
        } catch (Throwable th3) {
            sa3Var = this;
            i2 = intValue;
            th = th3;
            sa3Var.h.K(new ac9(i2, th));
            throw th;
        }
        ja3Var = new ja3(this, cz2Var);
        Object obj2 = ja3Var.c;
        i = ja3Var.e;
        xz2 xz2Var2 = xz2.a;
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
    public final Object g(boolean z, bz2 bz2Var) {
        ka3 ka3Var;
        int i;
        xz2 xz2Var;
        sa3 sa3Var;
        x7b x7bVar;
        boolean z2;
        sa3 sa3Var2;
        e48 e48Var;
        if (bz2Var instanceof ka3) {
            ka3Var = (ka3) bz2Var;
            int i2 = ka3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ka3Var.f = i2 - TLObject.FLAG_31;
                Object obj = ka3Var.d;
                i = ka3Var.f;
                bz2 bz2Var2 = null;
                xz2Var = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    x7b G = this.h.G();
                    if (G instanceof kgc) {
                        fpb.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    wv5 c = c();
                    ka3Var.a = this;
                    ka3Var.b = G;
                    ka3Var.c = z;
                    ka3Var.f = 1;
                    Object b = c.b(ka3Var);
                    if (b != xz2Var) {
                        sa3Var = this;
                        x7bVar = G;
                        obj = b;
                    }
                    return xz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        sa3Var2 = ka3Var.a;
                        i6f.b(obj);
                        e48Var = (e48) obj;
                        x7b x7bVar2 = (x7b) e48Var.a;
                        if (((Boolean) e48Var.b).booleanValue()) {
                        }
                        return x7bVar2;
                    }
                    if (i != 3) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    sa3Var2 = ka3Var.a;
                    i6f.b(obj);
                    e48Var = (e48) obj;
                    x7b x7bVar22 = (x7b) e48Var.a;
                    if (((Boolean) e48Var.b).booleanValue()) {
                        sa3Var2.h.K(x7bVar22);
                    }
                    return x7bVar22;
                }
                z = ka3Var.c;
                x7bVar = ka3Var.b;
                sa3Var = ka3Var.a;
                i6f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = x7bVar instanceof o83;
                int i3 = !z2 ? x7bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return x7bVar;
                }
                if (z) {
                    wv5 c2 = sa3Var.c();
                    ma3 ma3Var = new ma3(sa3Var, i3, bz2Var2, (byte) 0);
                    ka3Var.a = sa3Var;
                    ka3Var.b = null;
                    ka3Var.f = 3;
                    obj = c2.e(ma3Var, ka3Var);
                    if (obj != xz2Var) {
                        sa3Var2 = sa3Var;
                        e48Var = (e48) obj;
                        x7b x7bVar222 = (x7b) e48Var.a;
                        if (((Boolean) e48Var.b).booleanValue()) {
                        }
                        return x7bVar222;
                    }
                } else {
                    wv5 c3 = sa3Var.c();
                    la3 la3Var = new la3(sa3Var, null);
                    ka3Var.a = sa3Var;
                    ka3Var.b = null;
                    ka3Var.f = 2;
                    obj = c3.c(la3Var, ka3Var);
                    if (obj != xz2Var) {
                        sa3Var2 = sa3Var;
                        e48Var = (e48) obj;
                        x7b x7bVar2222 = (x7b) e48Var.a;
                        if (((Boolean) e48Var.b).booleanValue()) {
                        }
                        return x7bVar2222;
                    }
                }
                return xz2Var;
            }
        }
        ka3Var = new ka3(this, bz2Var);
        Object obj2 = ka3Var.d;
        i = ka3Var.f;
        bz2 bz2Var22 = null;
        xz2Var = xz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = x7bVar instanceof o83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return xz2Var;
    }

    @Override // s93
    public final qp4 getData() {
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
    public final Object h(boolean z, cz2 cz2Var) {
        na3 na3Var;
        int i;
        of9 of9Var;
        b03 b03Var;
        sa3 sa3Var;
        boolean z2;
        of9 of9Var2;
        b03 b03Var2;
        Object c;
        mf9 mf9Var;
        of9 of9Var3;
        sa3 sa3Var2;
        int i2;
        Object obj;
        if (cz2Var instanceof na3) {
            na3Var = (na3) cz2Var;
            int i3 = na3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                na3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = na3Var.h;
                i = na3Var.r;
                byte b = 1;
                bz2 bz2Var = null;
                xz2 xz2Var = xz2.a;
                switch (i) {
                    case 0:
                        i6f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            wv5 c2 = c();
                            na3Var.a = this;
                            na3Var.e = z;
                            na3Var.r = 3;
                            obj2 = c2.b(na3Var);
                            break;
                        } else {
                            na3Var.a = this;
                            na3Var.e = z;
                            na3Var.r = 1;
                            obj2 = ((lg4) this.j.getValue()).a(new ba3(i4, bz2Var), na3Var);
                            break;
                        }
                        return xz2Var;
                    case 1:
                        z = na3Var.e;
                        this = (sa3) na3Var.a;
                        i6f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        wv5 c3 = this.c();
                        na3Var.a = this;
                        na3Var.b = obj2;
                        na3Var.e = z;
                        na3Var.f = hashCode;
                        na3Var.r = 2;
                        Object b2 = c3.b(na3Var);
                        if (b2 != xz2Var) {
                            sa3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new o83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return xz2Var;
                    case 2:
                        i2 = na3Var.f;
                        z = na3Var.e;
                        obj = na3Var.b;
                        sa3Var2 = (sa3) na3Var.a;
                        try {
                            i6f.b(obj2);
                            return new o83(i2, ((Number) obj2).intValue(), obj);
                        } catch (b03 e) {
                            e = e;
                            this = sa3Var2;
                            of9Var = new of9();
                            n59 n59Var = this.b;
                            na3Var.a = this;
                            na3Var.b = e;
                            na3Var.c = of9Var;
                            na3Var.d = of9Var;
                            na3Var.e = z;
                            na3Var.r = 5;
                            Object invoke = ((av4) n59Var.b).invoke(e);
                            if (invoke != xz2Var) {
                                b03Var = e;
                                obj2 = invoke;
                                sa3Var = this;
                                z2 = z;
                                of9Var2 = of9Var;
                                of9Var2.a = obj2;
                                mf9 mf9Var2 = new mf9();
                                try {
                                    oa3 oa3Var = new oa3(of9Var, sa3Var, mf9Var2, (bz2) null);
                                    na3Var.a = b03Var;
                                    na3Var.b = of9Var;
                                    na3Var.c = mf9Var2;
                                    na3Var.d = null;
                                    na3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != xz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    b03Var2 = b03Var;
                                    bte.a(b03Var2, th);
                                    throw b03Var2;
                                }
                            }
                            return xz2Var;
                        }
                    case 3:
                        z = na3Var.e;
                        this = (sa3) na3Var.a;
                        i6f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        wv5 c4 = this.c();
                        ma3 ma3Var = new ma3(this, intValue, bz2Var, b);
                        na3Var.a = this;
                        na3Var.e = z;
                        na3Var.r = 4;
                        obj2 = c4.e(ma3Var, na3Var);
                        break;
                    case 4:
                        boolean z3 = na3Var.e;
                        i6f.b(obj2);
                        return (o83) obj2;
                    case 5:
                        z2 = na3Var.e;
                        of9Var2 = na3Var.d;
                        of9Var = (of9) na3Var.c;
                        b03Var = (b03) na3Var.b;
                        sa3Var = (sa3) na3Var.a;
                        i6f.b(obj2);
                        of9Var2.a = obj2;
                        mf9 mf9Var22 = new mf9();
                        oa3 oa3Var2 = new oa3(of9Var, sa3Var, mf9Var22, (bz2) null);
                        na3Var.a = b03Var;
                        na3Var.b = of9Var;
                        na3Var.c = mf9Var22;
                        na3Var.d = null;
                        na3Var.r = 6;
                        if (z2) {
                            c = sa3Var.c().c(new b93(oa3Var2, bz2Var, b), na3Var);
                        } else {
                            sa3Var.getClass();
                            c = oa3Var2.invoke(na3Var);
                        }
                        if (c != xz2Var) {
                            mf9Var = mf9Var22;
                            of9Var3 = of9Var;
                            Object obj3 = of9Var3.a;
                            return new o83(obj3 != null ? obj3.hashCode() : 0, mf9Var.a, obj3);
                        }
                        return xz2Var;
                    case 6:
                        mf9Var = (mf9) na3Var.c;
                        of9Var3 = (of9) na3Var.b;
                        b03Var2 = (b03) na3Var.a;
                        try {
                            i6f.b(obj2);
                            Object obj32 = of9Var3.a;
                            return new o83(obj32 != null ? obj32.hashCode() : 0, mf9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            bte.a(b03Var2, th);
                            throw b03Var2;
                        }
                    default:
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        na3Var = new na3(this, cz2Var);
        Object obj22 = na3Var.h;
        i = na3Var.r;
        byte b3 = 1;
        bz2 bz2Var2 = null;
        xz2 xz2Var2 = xz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, cz2 cz2Var) {
        qa3 qa3Var;
        int i;
        mf9 mf9Var;
        if (cz2Var instanceof qa3) {
            qa3Var = (qa3) cz2Var;
            int i2 = qa3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qa3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = qa3Var.b;
                i = qa3Var.d;
                if (i != 0) {
                    i6f.b(obj2);
                    mf9 mf9Var2 = new mf9();
                    lg4 lg4Var = (lg4) this.j.getValue();
                    ra3 ra3Var = new ra3(mf9Var2, this, obj, z, null);
                    qa3Var.a = mf9Var2;
                    qa3Var.d = 1;
                    Object b = lg4Var.b(ra3Var, qa3Var);
                    xz2 xz2Var = xz2.a;
                    if (b == xz2Var) {
                        return xz2Var;
                    }
                    mf9Var = mf9Var2;
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mf9Var = qa3Var.a;
                    i6f.b(obj2);
                }
                return new Integer(mf9Var.a);
            }
        }
        qa3Var = new qa3(this, cz2Var);
        Object obj22 = qa3Var.b;
        i = qa3Var.d;
        if (i != 0) {
        }
        return new Integer(mf9Var.a);
    }
}
