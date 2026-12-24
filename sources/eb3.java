// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class eb3 implements ea3 {
    public final zg4 a;
    public final wh8 b;
    public final i03 c;
    public final oq9 d;
    public int f;
    public i2b g;
    public final yja i;
    public final gtb k;
    public final yja l;
    public final or7 e = new or7();
    public final cq6 h = new cq6((byte) 22);
    public final gtb j = new gtb(new ja3(this, 1));

    public eb3(zg4 zg4Var, List list, wh8 wh8Var, i03 i03Var) {
        this.a = zg4Var;
        this.b = wh8Var;
        this.c = i03Var;
        nz2 nz2Var = null;
        byte b = 0;
        this.d = new oq9((Object) new qa3(this, nz2Var, b), (byte) 3);
        this.i = new yja(this, list);
        this.k = new gtb(new ja3(this, b));
        this.l = new yja(i03Var, new bb3(this, b), new rj1(this, nz2Var, (byte) 5));
    }

    @Override // ea3
    public final Object a(ow4 ow4Var, oz2 oz2Var) {
        onc oncVar = (onc) oz2Var.getContext().get(mo7.d);
        if (oncVar != null) {
            oncVar.a(this);
        }
        return y8e.c(new onc(oncVar, this), new qj1(this, ow4Var, null, (byte) 1), oz2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(oz2 oz2Var) {
        ra3 ra3Var;
        int i;
        or7 or7Var;
        int i2;
        try {
            if (oz2Var instanceof ra3) {
                ra3Var = (ra3) oz2Var;
                int i3 = ra3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ra3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ra3Var.c;
                    i = ra3Var.e;
                    if (i != 0) {
                        jcf.b(obj);
                        ra3Var.a = this;
                        or7Var = this.e;
                        ra3Var.b = or7Var;
                        ra3Var.e = 1;
                        Object d = or7Var.d(ra3Var);
                        j03 j03Var = j03.a;
                        if (d == j03Var) {
                            return j03Var;
                        }
                    } else {
                        if (i != 1) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        or7 or7Var2 = ra3Var.b;
                        eb3 eb3Var = ra3Var.a;
                        jcf.b(obj);
                        or7Var = or7Var2;
                        this = eb3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        i2b i2bVar = this.g;
                        if (i2bVar != null) {
                            i2bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    or7Var.f(null);
                    return emc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            or7Var.f(null);
            return emc.a;
        } catch (Throwable th) {
            or7Var.f(null);
            throw th;
        }
        ra3Var = new ra3(this, oz2Var);
        Object obj2 = ra3Var.c;
        i = ra3Var.e;
        if (i != 0) {
        }
    }

    public final ky5 c() {
        return (ky5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [es2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [ap9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [eb3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [eb3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [es2, t26] */
    /* JADX WARN: Type inference failed for: r9v8, types: [ds2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ua7 ua7Var, oz2 oz2Var) {
        sa3 sa3Var;
        int i;
        Throwable th;
        Throwable a;
        es2 es2Var;
        ?? r9;
        Object c;
        es2 es2Var2;
        if (oz2Var instanceof sa3) {
            sa3Var = (sa3) oz2Var;
            int i2 = sa3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sa3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = sa3Var.d;
                i = sa3Var.f;
                j03 j03Var = j03.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                es2 es2Var3 = sa3Var.c;
                                eb3 eb3Var = sa3Var.b;
                                ua7 ua7Var2 = (ua7) sa3Var.a;
                                jcf.b(r11);
                                es2Var = es2Var3;
                                r9 = eb3Var;
                                ua7Var = ua7Var2;
                            } else if (i != 3) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (ds2) sa3Var.a;
                        jcf.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new ap9(th);
                        a = bp9.a(r11);
                        ?? r92 = (es2) this;
                        if (a == null) {
                        }
                        return emc.a;
                    }
                    a = bp9.a(r11);
                    ?? r922 = (es2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return emc.a;
                }
                jcf.b(r11);
                r11 = ua7Var.b;
                try {
                    acb P = this.h.P();
                    if (P instanceof a93) {
                        ow4 ow4Var = ua7Var.a;
                        a03 a03Var = ua7Var.d;
                        sa3Var.a = r11;
                        sa3Var.f = 1;
                        c = c().c(new ab3((eb3) this, a03Var, ow4Var, (nz2) null), sa3Var);
                        es2Var2 = r11;
                    } else {
                        if (!(P instanceof zf9 ? true : P instanceof klc)) {
                            if (P instanceof pl4) {
                                throw ((pl4) P).b;
                            }
                            throw new is2();
                        }
                        if (P != ua7Var.c) {
                            P.getClass();
                            throw ((zf9) P).b;
                        }
                        sa3Var.a = ua7Var;
                        sa3Var.b = this;
                        sa3Var.c = r11;
                        sa3Var.f = 2;
                        Object f = f(sa3Var);
                        this = this;
                        es2Var = r11;
                    }
                    return j03Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new ap9(th);
                    a = bp9.a(r11);
                    ?? r9222 = (es2) this;
                    if (a == null) {
                    }
                    return emc.a;
                }
                ow4 ow4Var2 = ua7Var.a;
                a03 a03Var2 = ua7Var.d;
                sa3Var.a = es2Var;
                sa3Var.b = null;
                sa3Var.c = null;
                sa3Var.f = 3;
                c = r9.c().c(new ab3((eb3) r9, a03Var2, ow4Var2, (nz2) null), sa3Var);
                es2Var2 = es2Var;
            }
        }
        sa3Var = new sa3(this, oz2Var);
        ?? r112 = sa3Var.d;
        i = sa3Var.f;
        j03 j03Var2 = j03.a;
        if (i == 0) {
        }
        ow4 ow4Var22 = ua7Var.a;
        a03 a03Var22 = ua7Var.d;
        sa3Var.a = es2Var;
        sa3Var.b = null;
        sa3Var.c = null;
        sa3Var.f = 3;
        c = r9.c().c(new ab3((eb3) r9, a03Var22, ow4Var22, (nz2) null), sa3Var);
        es2Var2 = es2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(oz2 oz2Var) {
        ta3 ta3Var;
        int i;
        or7 or7Var;
        int i2;
        try {
            if (oz2Var instanceof ta3) {
                ta3Var = (ta3) oz2Var;
                int i3 = ta3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ta3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ta3Var.c;
                    i = ta3Var.e;
                    nz2 nz2Var = null;
                    if (i != 0) {
                        jcf.b(obj);
                        ta3Var.a = this;
                        or7Var = this.e;
                        ta3Var.b = or7Var;
                        ta3Var.e = 1;
                        Object d = or7Var.d(ta3Var);
                        j03 j03Var = j03.a;
                        if (d == j03Var) {
                            return j03Var;
                        }
                    } else {
                        if (i != 1) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        or7 or7Var2 = ta3Var.b;
                        eb3 eb3Var = ta3Var.a;
                        jcf.b(obj);
                        or7Var = or7Var2;
                        this = eb3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = y8e.b(this.c, new ua3(this, nz2Var, (byte) 0));
                    }
                    or7Var.f(null);
                    return emc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            or7Var.f(null);
            return emc.a;
        } catch (Throwable th) {
            or7Var.f(null);
            throw th;
        }
        ta3Var = new ta3(this, oz2Var);
        Object obj2 = ta3Var.c;
        i = ta3Var.e;
        nz2 nz2Var2 = null;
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
    public final Object f(oz2 oz2Var) {
        va3 va3Var;
        int i;
        int intValue;
        eb3 eb3Var;
        int i2;
        Throwable th;
        try {
            if (oz2Var instanceof va3) {
                va3Var = (va3) oz2Var;
                int i3 = va3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    va3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = va3Var.c;
                    i = va3Var.e;
                    j03 j03Var = j03.a;
                    if (i != 0) {
                        jcf.b(obj);
                        ky5 c = c();
                        va3Var.a = this;
                        va3Var.e = 1;
                        obj = c.b(va3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = va3Var.b;
                            eb3Var = va3Var.a;
                            try {
                                jcf.b(obj);
                                return emc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                eb3Var.h.W(new zf9(i2, th));
                                throw th;
                            }
                        }
                        this = va3Var.a;
                        jcf.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    yja yjaVar = this.i;
                    va3Var.a = this;
                    va3Var.b = intValue;
                    va3Var.e = 2;
                }
            }
            yja yjaVar2 = this.i;
            va3Var.a = this;
            va3Var.b = intValue;
            va3Var.e = 2;
        } catch (Throwable th3) {
            eb3Var = this;
            i2 = intValue;
            th = th3;
            eb3Var.h.W(new zf9(i2, th));
            throw th;
        }
        va3Var = new va3(this, oz2Var);
        Object obj2 = va3Var.c;
        i = va3Var.e;
        j03 j03Var2 = j03.a;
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
    public final Object g(boolean z, nz2 nz2Var) {
        wa3 wa3Var;
        int i;
        j03 j03Var;
        eb3 eb3Var;
        acb acbVar;
        boolean z2;
        eb3 eb3Var2;
        z78 z78Var;
        if (nz2Var instanceof wa3) {
            wa3Var = (wa3) nz2Var;
            int i2 = wa3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wa3Var.f = i2 - TLObject.FLAG_31;
                Object obj = wa3Var.d;
                i = wa3Var.f;
                nz2 nz2Var2 = null;
                j03Var = j03.a;
                if (i != 0) {
                    jcf.b(obj);
                    acb P = this.h.P();
                    if (P instanceof klc) {
                        cub.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ky5 c = c();
                    wa3Var.a = this;
                    wa3Var.b = P;
                    wa3Var.c = z;
                    wa3Var.f = 1;
                    Object b = c.b(wa3Var);
                    if (b != j03Var) {
                        eb3Var = this;
                        acbVar = P;
                        obj = b;
                    }
                    return j03Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        eb3Var2 = wa3Var.a;
                        jcf.b(obj);
                        z78Var = (z78) obj;
                        acb acbVar2 = (acb) z78Var.a;
                        if (((Boolean) z78Var.b).booleanValue()) {
                        }
                        return acbVar2;
                    }
                    if (i != 3) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eb3Var2 = wa3Var.a;
                    jcf.b(obj);
                    z78Var = (z78) obj;
                    acb acbVar22 = (acb) z78Var.a;
                    if (((Boolean) z78Var.b).booleanValue()) {
                        eb3Var2.h.W(acbVar22);
                    }
                    return acbVar22;
                }
                z = wa3Var.c;
                acbVar = wa3Var.b;
                eb3Var = wa3Var.a;
                jcf.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = acbVar instanceof a93;
                int i3 = !z2 ? acbVar.a : -1;
                if (!z2 && intValue == i3) {
                    return acbVar;
                }
                if (z) {
                    ky5 c2 = eb3Var.c();
                    ya3 ya3Var = new ya3(eb3Var, i3, nz2Var2, (byte) 0);
                    wa3Var.a = eb3Var;
                    wa3Var.b = null;
                    wa3Var.f = 3;
                    obj = c2.e(ya3Var, wa3Var);
                    if (obj != j03Var) {
                        eb3Var2 = eb3Var;
                        z78Var = (z78) obj;
                        acb acbVar222 = (acb) z78Var.a;
                        if (((Boolean) z78Var.b).booleanValue()) {
                        }
                        return acbVar222;
                    }
                } else {
                    ky5 c3 = eb3Var.c();
                    xa3 xa3Var = new xa3(eb3Var, null);
                    wa3Var.a = eb3Var;
                    wa3Var.b = null;
                    wa3Var.f = 2;
                    obj = c3.c(xa3Var, wa3Var);
                    if (obj != j03Var) {
                        eb3Var2 = eb3Var;
                        z78Var = (z78) obj;
                        acb acbVar2222 = (acb) z78Var.a;
                        if (((Boolean) z78Var.b).booleanValue()) {
                        }
                        return acbVar2222;
                    }
                }
                return j03Var;
            }
        }
        wa3Var = new wa3(this, nz2Var);
        Object obj2 = wa3Var.d;
        i = wa3Var.f;
        nz2 nz2Var22 = null;
        j03Var = j03.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = acbVar instanceof a93;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return j03Var;
    }

    @Override // ea3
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
    public final Object h(boolean z, oz2 oz2Var) {
        za3 za3Var;
        int i;
        mj9 mj9Var;
        n03 n03Var;
        eb3 eb3Var;
        boolean z2;
        mj9 mj9Var2;
        n03 n03Var2;
        Object c;
        kj9 kj9Var;
        mj9 mj9Var3;
        eb3 eb3Var2;
        int i2;
        Object obj;
        if (oz2Var instanceof za3) {
            za3Var = (za3) oz2Var;
            int i3 = za3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                za3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = za3Var.h;
                i = za3Var.r;
                byte b = 1;
                nz2 nz2Var = null;
                j03 j03Var = j03.a;
                switch (i) {
                    case 0:
                        jcf.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ky5 c2 = c();
                            za3Var.a = this;
                            za3Var.e = z;
                            za3Var.r = 3;
                            obj2 = c2.b(za3Var);
                            break;
                        } else {
                            za3Var.a = this;
                            za3Var.e = z;
                            za3Var.r = 1;
                            obj2 = ((ch4) this.j.getValue()).a(new na3(i4, nz2Var), za3Var);
                            break;
                        }
                        return j03Var;
                    case 1:
                        z = za3Var.e;
                        this = (eb3) za3Var.a;
                        jcf.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ky5 c3 = this.c();
                        za3Var.a = this;
                        za3Var.b = obj2;
                        za3Var.e = z;
                        za3Var.f = hashCode;
                        za3Var.r = 2;
                        Object b2 = c3.b(za3Var);
                        if (b2 != j03Var) {
                            eb3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new a93(i2, ((Number) obj2).intValue(), obj);
                        }
                        return j03Var;
                    case 2:
                        i2 = za3Var.f;
                        z = za3Var.e;
                        obj = za3Var.b;
                        eb3Var2 = (eb3) za3Var.a;
                        try {
                            jcf.b(obj2);
                            return new a93(i2, ((Number) obj2).intValue(), obj);
                        } catch (n03 e) {
                            e = e;
                            this = eb3Var2;
                            mj9Var = new mj9();
                            wh8 wh8Var = this.b;
                            za3Var.a = this;
                            za3Var.b = e;
                            za3Var.c = mj9Var;
                            za3Var.d = mj9Var;
                            za3Var.e = z;
                            za3Var.r = 5;
                            Object invoke = ((aw4) wh8Var.b).invoke(e);
                            if (invoke != j03Var) {
                                n03Var = e;
                                obj2 = invoke;
                                eb3Var = this;
                                z2 = z;
                                mj9Var2 = mj9Var;
                                mj9Var2.a = obj2;
                                kj9 kj9Var2 = new kj9();
                                try {
                                    ab3 ab3Var = new ab3(mj9Var, eb3Var, kj9Var2, (nz2) null);
                                    za3Var.a = n03Var;
                                    za3Var.b = mj9Var;
                                    za3Var.c = kj9Var2;
                                    za3Var.d = null;
                                    za3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != j03Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    n03Var2 = n03Var;
                                    aze.a(n03Var2, th);
                                    throw n03Var2;
                                }
                            }
                            return j03Var;
                        }
                    case 3:
                        z = za3Var.e;
                        this = (eb3) za3Var.a;
                        jcf.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ky5 c4 = this.c();
                        ya3 ya3Var = new ya3(this, intValue, nz2Var, b);
                        za3Var.a = this;
                        za3Var.e = z;
                        za3Var.r = 4;
                        obj2 = c4.e(ya3Var, za3Var);
                        break;
                    case 4:
                        boolean z3 = za3Var.e;
                        jcf.b(obj2);
                        return (a93) obj2;
                    case 5:
                        z2 = za3Var.e;
                        mj9Var2 = za3Var.d;
                        mj9Var = (mj9) za3Var.c;
                        n03Var = (n03) za3Var.b;
                        eb3Var = (eb3) za3Var.a;
                        jcf.b(obj2);
                        mj9Var2.a = obj2;
                        kj9 kj9Var22 = new kj9();
                        ab3 ab3Var2 = new ab3(mj9Var, eb3Var, kj9Var22, (nz2) null);
                        za3Var.a = n03Var;
                        za3Var.b = mj9Var;
                        za3Var.c = kj9Var22;
                        za3Var.d = null;
                        za3Var.r = 6;
                        if (z2) {
                            c = eb3Var.c().c(new n93(ab3Var2, nz2Var, b), za3Var);
                        } else {
                            eb3Var.getClass();
                            c = ab3Var2.invoke(za3Var);
                        }
                        if (c != j03Var) {
                            kj9Var = kj9Var22;
                            mj9Var3 = mj9Var;
                            Object obj3 = mj9Var3.a;
                            return new a93(obj3 != null ? obj3.hashCode() : 0, kj9Var.a, obj3);
                        }
                        return j03Var;
                    case 6:
                        kj9Var = (kj9) za3Var.c;
                        mj9Var3 = (mj9) za3Var.b;
                        n03Var2 = (n03) za3Var.a;
                        try {
                            jcf.b(obj2);
                            Object obj32 = mj9Var3.a;
                            return new a93(obj32 != null ? obj32.hashCode() : 0, kj9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            aze.a(n03Var2, th);
                            throw n03Var2;
                        }
                    default:
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        za3Var = new za3(this, oz2Var);
        Object obj22 = za3Var.h;
        i = za3Var.r;
        byte b3 = 1;
        nz2 nz2Var2 = null;
        j03 j03Var2 = j03.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, oz2 oz2Var) {
        cb3 cb3Var;
        int i;
        kj9 kj9Var;
        if (oz2Var instanceof cb3) {
            cb3Var = (cb3) oz2Var;
            int i2 = cb3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cb3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = cb3Var.b;
                i = cb3Var.d;
                if (i != 0) {
                    jcf.b(obj2);
                    kj9 kj9Var2 = new kj9();
                    ch4 ch4Var = (ch4) this.j.getValue();
                    db3 db3Var = new db3(kj9Var2, this, obj, z, null);
                    cb3Var.a = kj9Var2;
                    cb3Var.d = 1;
                    Object b = ch4Var.b(db3Var, cb3Var);
                    j03 j03Var = j03.a;
                    if (b == j03Var) {
                        return j03Var;
                    }
                    kj9Var = kj9Var2;
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kj9Var = cb3Var.a;
                    jcf.b(obj2);
                }
                return new Integer(kj9Var.a);
            }
        }
        cb3Var = new cb3(this, oz2Var);
        Object obj22 = cb3Var.b;
        i = cb3Var.d;
        if (i != 0) {
        }
        return new Integer(kj9Var.a);
    }
}
