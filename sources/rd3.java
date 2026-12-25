// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rd3 implements rc3 {
    public final tl4 a;
    public final ef9 b;
    public final q23 c;
    public final r29 d;
    public int f;
    public e9b g;
    public final qqa i;
    public final wzb k;
    public final fld l;
    public final ix7 e = new ix7();
    public final bw6 h = new bw6((byte) 22);
    public final wzb j = new wzb(new wc3(this, 1));

    public rd3(tl4 tl4Var, List list, ef9 ef9Var, q23 q23Var) {
        this.a = tl4Var;
        this.b = ef9Var;
        this.c = q23Var;
        v13 v13Var = null;
        byte b = 0;
        this.d = new r29((Object) new dd3(this, v13Var, b), (byte) 10);
        this.i = new qqa(this, list);
        this.k = new wzb(new wc3(this, b));
        this.l = new fld(q23Var, new od3(this, b), new ll1(this, v13Var, (byte) 5));
    }

    @Override // rc3
    public final Object a(o15 o15Var, w13 w13Var) {
        nuc nucVar = (nuc) w13Var.getContext().get(mqf.e);
        if (nucVar != null) {
            nucVar.a(this);
        }
        return the.c(new nuc(nucVar, this), new kl1(this, o15Var, null, (byte) 1), w13Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(w13 w13Var) {
        ed3 ed3Var;
        int i;
        ix7 ix7Var;
        int i2;
        try {
            if (w13Var instanceof ed3) {
                ed3Var = (ed3) w13Var;
                int i3 = ed3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ed3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ed3Var.c;
                    i = ed3Var.e;
                    if (i != 0) {
                        blf.b(obj);
                        ed3Var.a = this;
                        ix7Var = this.e;
                        ed3Var.b = ix7Var;
                        ed3Var.e = 1;
                        Object d = ix7Var.d(ed3Var);
                        r23 r23Var = r23.a;
                        if (d == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ix7 ix7Var2 = ed3Var.b;
                        rd3 rd3Var = ed3Var.a;
                        blf.b(obj);
                        ix7Var = ix7Var2;
                        this = rd3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        e9b e9bVar = this.g;
                        if (e9bVar != null) {
                            e9bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    ix7Var.f(null);
                    return etc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            ix7Var.f(null);
            return etc.a;
        } catch (Throwable th) {
            ix7Var.f(null);
            throw th;
        }
        ed3Var = new ed3(this, w13Var);
        Object obj2 = ed3Var.c;
        i = ed3Var.e;
        if (i != 0) {
        }
    }

    public final g46 c() {
        return (g46) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, mu2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [tu9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [rd3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [rd3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [mu2, s86] */
    /* JADX WARN: Type inference failed for: r9v8, types: [lu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(gg7 gg7Var, w13 w13Var) {
        fd3 fd3Var;
        int i;
        Throwable th;
        Throwable a;
        mu2 mu2Var;
        ?? r9;
        Object c;
        mu2 mu2Var2;
        if (w13Var instanceof fd3) {
            fd3Var = (fd3) w13Var;
            int i2 = fd3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fd3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = fd3Var.d;
                i = fd3Var.f;
                r23 r23Var = r23.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                mu2 mu2Var3 = fd3Var.c;
                                rd3 rd3Var = fd3Var.b;
                                gg7 gg7Var2 = (gg7) fd3Var.a;
                                blf.b(r11);
                                mu2Var = mu2Var3;
                                r9 = rd3Var;
                                gg7Var = gg7Var2;
                            } else if (i != 3) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (lu2) fd3Var.a;
                        blf.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new tu9(th);
                        a = uu9.a(r11);
                        ?? r92 = (mu2) this;
                        if (a == null) {
                        }
                        return etc.a;
                    }
                    a = uu9.a(r11);
                    ?? r922 = (mu2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return etc.a;
                }
                blf.b(r11);
                r11 = gg7Var.b;
                try {
                    zib a0 = this.h.a0();
                    if (a0 instanceof nb3) {
                        o15 o15Var = gg7Var.a;
                        i23 i23Var = gg7Var.d;
                        fd3Var.a = r11;
                        fd3Var.f = 1;
                        c = c().c(new nd3((rd3) this, i23Var, o15Var, (v13) null), fd3Var);
                        mu2Var2 = r11;
                    } else {
                        if (!(a0 instanceof tl9 ? true : a0 instanceof ksc)) {
                            if (a0 instanceof oq4) {
                                throw ((oq4) a0).b;
                            }
                            throw new qu2();
                        }
                        if (a0 != gg7Var.c) {
                            a0.getClass();
                            throw ((tl9) a0).b;
                        }
                        fd3Var.a = gg7Var;
                        fd3Var.b = this;
                        fd3Var.c = r11;
                        fd3Var.f = 2;
                        Object f = f(fd3Var);
                        this = this;
                        mu2Var = r11;
                    }
                    return r23Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new tu9(th);
                    a = uu9.a(r11);
                    ?? r9222 = (mu2) this;
                    if (a == null) {
                    }
                    return etc.a;
                }
                o15 o15Var2 = gg7Var.a;
                i23 i23Var2 = gg7Var.d;
                fd3Var.a = mu2Var;
                fd3Var.b = null;
                fd3Var.c = null;
                fd3Var.f = 3;
                c = r9.c().c(new nd3((rd3) r9, i23Var2, o15Var2, (v13) null), fd3Var);
                mu2Var2 = mu2Var;
            }
        }
        fd3Var = new fd3(this, w13Var);
        ?? r112 = fd3Var.d;
        i = fd3Var.f;
        r23 r23Var2 = r23.a;
        if (i == 0) {
        }
        o15 o15Var22 = gg7Var.a;
        i23 i23Var22 = gg7Var.d;
        fd3Var.a = mu2Var;
        fd3Var.b = null;
        fd3Var.c = null;
        fd3Var.f = 3;
        c = r9.c().c(new nd3((rd3) r9, i23Var22, o15Var22, (v13) null), fd3Var);
        mu2Var2 = mu2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(w13 w13Var) {
        gd3 gd3Var;
        int i;
        ix7 ix7Var;
        int i2;
        try {
            if (w13Var instanceof gd3) {
                gd3Var = (gd3) w13Var;
                int i3 = gd3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    gd3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = gd3Var.c;
                    i = gd3Var.e;
                    v13 v13Var = null;
                    if (i != 0) {
                        blf.b(obj);
                        gd3Var.a = this;
                        ix7Var = this.e;
                        gd3Var.b = ix7Var;
                        gd3Var.e = 1;
                        Object d = ix7Var.d(gd3Var);
                        r23 r23Var = r23.a;
                        if (d == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ix7 ix7Var2 = gd3Var.b;
                        rd3 rd3Var = gd3Var.a;
                        blf.b(obj);
                        ix7Var = ix7Var2;
                        this = rd3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = the.b(this.c, new hd3(this, v13Var, (byte) 0));
                    }
                    ix7Var.f(null);
                    return etc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            ix7Var.f(null);
            return etc.a;
        } catch (Throwable th) {
            ix7Var.f(null);
            throw th;
        }
        gd3Var = new gd3(this, w13Var);
        Object obj2 = gd3Var.c;
        i = gd3Var.e;
        v13 v13Var2 = null;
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
    public final Object f(w13 w13Var) {
        id3 id3Var;
        int i;
        int intValue;
        rd3 rd3Var;
        int i2;
        Throwable th;
        try {
            if (w13Var instanceof id3) {
                id3Var = (id3) w13Var;
                int i3 = id3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    id3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = id3Var.c;
                    i = id3Var.e;
                    r23 r23Var = r23.a;
                    if (i != 0) {
                        blf.b(obj);
                        g46 c = c();
                        id3Var.a = this;
                        id3Var.e = 1;
                        obj = c.b(id3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = id3Var.b;
                            rd3Var = id3Var.a;
                            try {
                                blf.b(obj);
                                return etc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                rd3Var.h.h0(new tl9(i2, th));
                                throw th;
                            }
                        }
                        this = id3Var.a;
                        blf.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    qqa qqaVar = this.i;
                    id3Var.a = this;
                    id3Var.b = intValue;
                    id3Var.e = 2;
                }
            }
            qqa qqaVar2 = this.i;
            id3Var.a = this;
            id3Var.b = intValue;
            id3Var.e = 2;
        } catch (Throwable th3) {
            rd3Var = this;
            i2 = intValue;
            th = th3;
            rd3Var.h.h0(new tl9(i2, th));
            throw th;
        }
        id3Var = new id3(this, w13Var);
        Object obj2 = id3Var.c;
        i = id3Var.e;
        r23 r23Var2 = r23.a;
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
    public final Object g(boolean z, v13 v13Var) {
        jd3 jd3Var;
        int i;
        r23 r23Var;
        rd3 rd3Var;
        zib zibVar;
        boolean z2;
        rd3 rd3Var2;
        ld8 ld8Var;
        if (v13Var instanceof jd3) {
            jd3Var = (jd3) v13Var;
            int i2 = jd3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jd3Var.f = i2 - TLObject.FLAG_31;
                Object obj = jd3Var.d;
                i = jd3Var.f;
                v13 v13Var2 = null;
                r23Var = r23.a;
                if (i != 0) {
                    blf.b(obj);
                    zib a0 = this.h.a0();
                    if (a0 instanceof ksc) {
                        qac.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    g46 c = c();
                    jd3Var.a = this;
                    jd3Var.b = a0;
                    jd3Var.c = z;
                    jd3Var.f = 1;
                    Object b = c.b(jd3Var);
                    if (b != r23Var) {
                        rd3Var = this;
                        zibVar = a0;
                        obj = b;
                    }
                    return r23Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        rd3Var2 = jd3Var.a;
                        blf.b(obj);
                        ld8Var = (ld8) obj;
                        zib zibVar2 = (zib) ld8Var.a;
                        if (((Boolean) ld8Var.b).booleanValue()) {
                        }
                        return zibVar2;
                    }
                    if (i != 3) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rd3Var2 = jd3Var.a;
                    blf.b(obj);
                    ld8Var = (ld8) obj;
                    zib zibVar22 = (zib) ld8Var.a;
                    if (((Boolean) ld8Var.b).booleanValue()) {
                        rd3Var2.h.h0(zibVar22);
                    }
                    return zibVar22;
                }
                z = jd3Var.c;
                zibVar = jd3Var.b;
                rd3Var = jd3Var.a;
                blf.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = zibVar instanceof nb3;
                int i3 = !z2 ? zibVar.a : -1;
                if (!z2 && intValue == i3) {
                    return zibVar;
                }
                if (z) {
                    g46 c2 = rd3Var.c();
                    ld3 ld3Var = new ld3(rd3Var, i3, v13Var2, (byte) 0);
                    jd3Var.a = rd3Var;
                    jd3Var.b = null;
                    jd3Var.f = 3;
                    obj = c2.e(ld3Var, jd3Var);
                    if (obj != r23Var) {
                        rd3Var2 = rd3Var;
                        ld8Var = (ld8) obj;
                        zib zibVar222 = (zib) ld8Var.a;
                        if (((Boolean) ld8Var.b).booleanValue()) {
                        }
                        return zibVar222;
                    }
                } else {
                    g46 c3 = rd3Var.c();
                    kd3 kd3Var = new kd3(rd3Var, null);
                    jd3Var.a = rd3Var;
                    jd3Var.b = null;
                    jd3Var.f = 2;
                    obj = c3.c(kd3Var, jd3Var);
                    if (obj != r23Var) {
                        rd3Var2 = rd3Var;
                        ld8Var = (ld8) obj;
                        zib zibVar2222 = (zib) ld8Var.a;
                        if (((Boolean) ld8Var.b).booleanValue()) {
                        }
                        return zibVar2222;
                    }
                }
                return r23Var;
            }
        }
        jd3Var = new jd3(this, v13Var);
        Object obj2 = jd3Var.d;
        i = jd3Var.f;
        v13 v13Var22 = null;
        r23Var = r23.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = zibVar instanceof nb3;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return r23Var;
    }

    @Override // rc3
    public final gv4 getData() {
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
    public final Object h(boolean z, w13 w13Var) {
        md3 md3Var;
        int i;
        fp9 fp9Var;
        v23 v23Var;
        rd3 rd3Var;
        boolean z2;
        fp9 fp9Var2;
        v23 v23Var2;
        Object c;
        dp9 dp9Var;
        fp9 fp9Var3;
        rd3 rd3Var2;
        int i2;
        Object obj;
        if (w13Var instanceof md3) {
            md3Var = (md3) w13Var;
            int i3 = md3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                md3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = md3Var.h;
                i = md3Var.r;
                byte b = 1;
                v13 v13Var = null;
                r23 r23Var = r23.a;
                switch (i) {
                    case 0:
                        blf.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            g46 c2 = c();
                            md3Var.a = this;
                            md3Var.e = z;
                            md3Var.r = 3;
                            obj2 = c2.b(md3Var);
                            break;
                        } else {
                            md3Var.a = this;
                            md3Var.e = z;
                            md3Var.r = 1;
                            obj2 = ((wl4) this.j.getValue()).a(new ad3(i4, v13Var), md3Var);
                            break;
                        }
                        return r23Var;
                    case 1:
                        z = md3Var.e;
                        this = (rd3) md3Var.a;
                        blf.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        g46 c3 = this.c();
                        md3Var.a = this;
                        md3Var.b = obj2;
                        md3Var.e = z;
                        md3Var.f = hashCode;
                        md3Var.r = 2;
                        Object b2 = c3.b(md3Var);
                        if (b2 != r23Var) {
                            rd3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new nb3(i2, ((Number) obj2).intValue(), obj);
                        }
                        return r23Var;
                    case 2:
                        i2 = md3Var.f;
                        z = md3Var.e;
                        obj = md3Var.b;
                        rd3Var2 = (rd3) md3Var.a;
                        try {
                            blf.b(obj2);
                            return new nb3(i2, ((Number) obj2).intValue(), obj);
                        } catch (v23 e) {
                            e = e;
                            this = rd3Var2;
                            fp9Var = new fp9();
                            ef9 ef9Var = this.b;
                            md3Var.a = this;
                            md3Var.b = e;
                            md3Var.c = fp9Var;
                            md3Var.d = fp9Var;
                            md3Var.e = z;
                            md3Var.r = 5;
                            Object invoke = ((a15) ef9Var.b).invoke(e);
                            if (invoke != r23Var) {
                                v23Var = e;
                                obj2 = invoke;
                                rd3Var = this;
                                z2 = z;
                                fp9Var2 = fp9Var;
                                fp9Var2.a = obj2;
                                dp9 dp9Var2 = new dp9();
                                try {
                                    nd3 nd3Var = new nd3(fp9Var, rd3Var, dp9Var2, (v13) null);
                                    md3Var.a = v23Var;
                                    md3Var.b = fp9Var;
                                    md3Var.c = dp9Var2;
                                    md3Var.d = null;
                                    md3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != r23Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    v23Var2 = v23Var;
                                    b8f.a(v23Var2, th);
                                    throw v23Var2;
                                }
                            }
                            return r23Var;
                        }
                    case 3:
                        z = md3Var.e;
                        this = (rd3) md3Var.a;
                        blf.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        g46 c4 = this.c();
                        ld3 ld3Var = new ld3(this, intValue, v13Var, b);
                        md3Var.a = this;
                        md3Var.e = z;
                        md3Var.r = 4;
                        obj2 = c4.e(ld3Var, md3Var);
                        break;
                    case 4:
                        boolean z3 = md3Var.e;
                        blf.b(obj2);
                        return (nb3) obj2;
                    case 5:
                        z2 = md3Var.e;
                        fp9Var2 = md3Var.d;
                        fp9Var = (fp9) md3Var.c;
                        v23Var = (v23) md3Var.b;
                        rd3Var = (rd3) md3Var.a;
                        blf.b(obj2);
                        fp9Var2.a = obj2;
                        dp9 dp9Var22 = new dp9();
                        nd3 nd3Var2 = new nd3(fp9Var, rd3Var, dp9Var22, (v13) null);
                        md3Var.a = v23Var;
                        md3Var.b = fp9Var;
                        md3Var.c = dp9Var22;
                        md3Var.d = null;
                        md3Var.r = 6;
                        if (z2) {
                            c = rd3Var.c().c(new ac3(nd3Var2, v13Var, b), md3Var);
                        } else {
                            rd3Var.getClass();
                            c = nd3Var2.invoke(md3Var);
                        }
                        if (c != r23Var) {
                            dp9Var = dp9Var22;
                            fp9Var3 = fp9Var;
                            Object obj3 = fp9Var3.a;
                            return new nb3(obj3 != null ? obj3.hashCode() : 0, dp9Var.a, obj3);
                        }
                        return r23Var;
                    case 6:
                        dp9Var = (dp9) md3Var.c;
                        fp9Var3 = (fp9) md3Var.b;
                        v23Var2 = (v23) md3Var.a;
                        try {
                            blf.b(obj2);
                            Object obj32 = fp9Var3.a;
                            return new nb3(obj32 != null ? obj32.hashCode() : 0, dp9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            b8f.a(v23Var2, th);
                            throw v23Var2;
                        }
                    default:
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        md3Var = new md3(this, w13Var);
        Object obj22 = md3Var.h;
        i = md3Var.r;
        byte b3 = 1;
        v13 v13Var2 = null;
        r23 r23Var2 = r23.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, w13 w13Var) {
        pd3 pd3Var;
        int i;
        dp9 dp9Var;
        if (w13Var instanceof pd3) {
            pd3Var = (pd3) w13Var;
            int i2 = pd3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pd3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = pd3Var.b;
                i = pd3Var.d;
                if (i != 0) {
                    blf.b(obj2);
                    dp9 dp9Var2 = new dp9();
                    wl4 wl4Var = (wl4) this.j.getValue();
                    qd3 qd3Var = new qd3(dp9Var2, this, obj, z, null);
                    pd3Var.a = dp9Var2;
                    pd3Var.d = 1;
                    Object b = wl4Var.b(qd3Var, pd3Var);
                    r23 r23Var = r23.a;
                    if (b == r23Var) {
                        return r23Var;
                    }
                    dp9Var = dp9Var2;
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dp9Var = pd3Var.a;
                    blf.b(obj2);
                }
                return new Integer(dp9Var.a);
            }
        }
        pd3Var = new pd3(this, w13Var);
        Object obj22 = pd3Var.b;
        i = pd3Var.d;
        if (i != 0) {
        }
        return new Integer(dp9Var.a);
    }
}
