// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pc3 implements pb3 {
    public final rk4 a;
    public final kf8 b;
    public final q13 c;
    public final d99 d;
    public int f;
    public h8b g;
    public final zpa i;
    public final bzb k;
    public final zjd l;
    public final lw7 e = new lw7();
    public final uu6 h = new uu6((byte) 22);
    public final bzb j = new bzb(new ub3(this, 1));

    public pc3(rk4 rk4Var, List list, kf8 kf8Var, q13 q13Var) {
        this.a = rk4Var;
        this.b = kf8Var;
        this.c = q13Var;
        v03 v03Var = null;
        byte b = 0;
        this.d = new d99((Object) new bc3(this, v03Var, b), (byte) 8);
        this.i = new zpa(this, list);
        this.k = new bzb(new ub3(this, b));
        this.l = new zjd(q13Var, new mc3(this, b), new ok1(this, v03Var, (byte) 5));
    }

    @Override // pb3
    public final Object a(l05 l05Var, w03 w03Var) {
        otc otcVar = (otc) w03Var.getContext().get(ipf.e);
        if (otcVar != null) {
            otcVar.a(this);
        }
        return lge.c(new otc(otcVar, this), new nk1(this, l05Var, null, (byte) 1), w03Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(w03 w03Var) {
        cc3 cc3Var;
        int i;
        lw7 lw7Var;
        int i2;
        try {
            if (w03Var instanceof cc3) {
                cc3Var = (cc3) w03Var;
                int i3 = cc3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    cc3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = cc3Var.c;
                    i = cc3Var.e;
                    if (i != 0) {
                        wjf.b(obj);
                        cc3Var.a = this;
                        lw7Var = this.e;
                        cc3Var.b = lw7Var;
                        cc3Var.e = 1;
                        Object d = lw7Var.d(cc3Var);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        lw7 lw7Var2 = cc3Var.b;
                        pc3 pc3Var = cc3Var.a;
                        wjf.b(obj);
                        lw7Var = lw7Var2;
                        this = pc3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        h8b h8bVar = this.g;
                        if (h8bVar != null) {
                            h8bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    lw7Var.f(null);
                    return fsc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            lw7Var.f(null);
            return fsc.a;
        } catch (Throwable th) {
            lw7Var.f(null);
            throw th;
        }
        cc3Var = new cc3(this, w03Var);
        Object obj2 = cc3Var.c;
        i = cc3Var.e;
        if (i != 0) {
        }
    }

    public final c36 c() {
        return (c36) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, lt2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [cu9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [pc3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [pc3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [lt2, n76] */
    /* JADX WARN: Type inference failed for: r9v8, types: [kt2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(if7 if7Var, w03 w03Var) {
        dc3 dc3Var;
        int i;
        Throwable th;
        Throwable a;
        lt2 lt2Var;
        ?? r9;
        Object c;
        lt2 lt2Var2;
        if (w03Var instanceof dc3) {
            dc3Var = (dc3) w03Var;
            int i2 = dc3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dc3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = dc3Var.d;
                i = dc3Var.f;
                r13 r13Var = r13.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                lt2 lt2Var3 = dc3Var.c;
                                pc3 pc3Var = dc3Var.b;
                                if7 if7Var2 = (if7) dc3Var.a;
                                wjf.b(r11);
                                lt2Var = lt2Var3;
                                r9 = pc3Var;
                                if7Var = if7Var2;
                            } else if (i != 3) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (kt2) dc3Var.a;
                        wjf.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new cu9(th);
                        a = du9.a(r11);
                        ?? r92 = (lt2) this;
                        if (a == null) {
                        }
                        return fsc.a;
                    }
                    a = du9.a(r11);
                    ?? r922 = (lt2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return fsc.a;
                }
                wjf.b(r11);
                r11 = if7Var.b;
                try {
                    aib a0 = this.h.a0();
                    if (a0 instanceof la3) {
                        l05 l05Var = if7Var.a;
                        i13 i13Var = if7Var.d;
                        dc3Var.a = r11;
                        dc3Var.f = 1;
                        c = c().c(new lc3((pc3) this, i13Var, l05Var, (v03) null), dc3Var);
                        lt2Var2 = r11;
                    } else {
                        if (!(a0 instanceof zk9 ? true : a0 instanceof lrc)) {
                            if (a0 instanceof kp4) {
                                throw ((kp4) a0).b;
                            }
                            throw new pt2();
                        }
                        if (a0 != if7Var.c) {
                            a0.getClass();
                            throw ((zk9) a0).b;
                        }
                        dc3Var.a = if7Var;
                        dc3Var.b = this;
                        dc3Var.c = r11;
                        dc3Var.f = 2;
                        Object f = f(dc3Var);
                        this = this;
                        lt2Var = r11;
                    }
                    return r13Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new cu9(th);
                    a = du9.a(r11);
                    ?? r9222 = (lt2) this;
                    if (a == null) {
                    }
                    return fsc.a;
                }
                l05 l05Var2 = if7Var.a;
                i13 i13Var2 = if7Var.d;
                dc3Var.a = lt2Var;
                dc3Var.b = null;
                dc3Var.c = null;
                dc3Var.f = 3;
                c = r9.c().c(new lc3((pc3) r9, i13Var2, l05Var2, (v03) null), dc3Var);
                lt2Var2 = lt2Var;
            }
        }
        dc3Var = new dc3(this, w03Var);
        ?? r112 = dc3Var.d;
        i = dc3Var.f;
        r13 r13Var2 = r13.a;
        if (i == 0) {
        }
        l05 l05Var22 = if7Var.a;
        i13 i13Var22 = if7Var.d;
        dc3Var.a = lt2Var;
        dc3Var.b = null;
        dc3Var.c = null;
        dc3Var.f = 3;
        c = r9.c().c(new lc3((pc3) r9, i13Var22, l05Var22, (v03) null), dc3Var);
        lt2Var2 = lt2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(w03 w03Var) {
        ec3 ec3Var;
        int i;
        lw7 lw7Var;
        int i2;
        try {
            if (w03Var instanceof ec3) {
                ec3Var = (ec3) w03Var;
                int i3 = ec3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ec3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ec3Var.c;
                    i = ec3Var.e;
                    v03 v03Var = null;
                    if (i != 0) {
                        wjf.b(obj);
                        ec3Var.a = this;
                        lw7Var = this.e;
                        ec3Var.b = lw7Var;
                        ec3Var.e = 1;
                        Object d = lw7Var.d(ec3Var);
                        r13 r13Var = r13.a;
                        if (d == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        lw7 lw7Var2 = ec3Var.b;
                        pc3 pc3Var = ec3Var.a;
                        wjf.b(obj);
                        lw7Var = lw7Var2;
                        this = pc3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = lge.b(this.c, new fc3(this, v03Var, (byte) 0));
                    }
                    lw7Var.f(null);
                    return fsc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            lw7Var.f(null);
            return fsc.a;
        } catch (Throwable th) {
            lw7Var.f(null);
            throw th;
        }
        ec3Var = new ec3(this, w03Var);
        Object obj2 = ec3Var.c;
        i = ec3Var.e;
        v03 v03Var2 = null;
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
    public final Object f(w03 w03Var) {
        gc3 gc3Var;
        int i;
        int intValue;
        pc3 pc3Var;
        int i2;
        Throwable th;
        try {
            if (w03Var instanceof gc3) {
                gc3Var = (gc3) w03Var;
                int i3 = gc3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    gc3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = gc3Var.c;
                    i = gc3Var.e;
                    r13 r13Var = r13.a;
                    if (i != 0) {
                        wjf.b(obj);
                        c36 c = c();
                        gc3Var.a = this;
                        gc3Var.e = 1;
                        obj = c.b(gc3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = gc3Var.b;
                            pc3Var = gc3Var.a;
                            try {
                                wjf.b(obj);
                                return fsc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                pc3Var.h.i0(new zk9(i2, th));
                                throw th;
                            }
                        }
                        this = gc3Var.a;
                        wjf.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    zpa zpaVar = this.i;
                    gc3Var.a = this;
                    gc3Var.b = intValue;
                    gc3Var.e = 2;
                }
            }
            zpa zpaVar2 = this.i;
            gc3Var.a = this;
            gc3Var.b = intValue;
            gc3Var.e = 2;
        } catch (Throwable th3) {
            pc3Var = this;
            i2 = intValue;
            th = th3;
            pc3Var.h.i0(new zk9(i2, th));
            throw th;
        }
        gc3Var = new gc3(this, w03Var);
        Object obj2 = gc3Var.c;
        i = gc3Var.e;
        r13 r13Var2 = r13.a;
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
    public final Object g(boolean z, v03 v03Var) {
        hc3 hc3Var;
        int i;
        r13 r13Var;
        pc3 pc3Var;
        aib aibVar;
        boolean z2;
        pc3 pc3Var2;
        wc8 wc8Var;
        if (v03Var instanceof hc3) {
            hc3Var = (hc3) v03Var;
            int i2 = hc3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hc3Var.f = i2 - TLObject.FLAG_31;
                Object obj = hc3Var.d;
                i = hc3Var.f;
                v03 v03Var2 = null;
                r13Var = r13.a;
                if (i != 0) {
                    wjf.b(obj);
                    aib a0 = this.h.a0();
                    if (a0 instanceof lrc) {
                        wzb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    c36 c = c();
                    hc3Var.a = this;
                    hc3Var.b = a0;
                    hc3Var.c = z;
                    hc3Var.f = 1;
                    Object b = c.b(hc3Var);
                    if (b != r13Var) {
                        pc3Var = this;
                        aibVar = a0;
                        obj = b;
                    }
                    return r13Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        pc3Var2 = hc3Var.a;
                        wjf.b(obj);
                        wc8Var = (wc8) obj;
                        aib aibVar2 = (aib) wc8Var.a;
                        if (((Boolean) wc8Var.b).booleanValue()) {
                        }
                        return aibVar2;
                    }
                    if (i != 3) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pc3Var2 = hc3Var.a;
                    wjf.b(obj);
                    wc8Var = (wc8) obj;
                    aib aibVar22 = (aib) wc8Var.a;
                    if (((Boolean) wc8Var.b).booleanValue()) {
                        pc3Var2.h.i0(aibVar22);
                    }
                    return aibVar22;
                }
                z = hc3Var.c;
                aibVar = hc3Var.b;
                pc3Var = hc3Var.a;
                wjf.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = aibVar instanceof la3;
                int i3 = !z2 ? aibVar.a : -1;
                if (!z2 && intValue == i3) {
                    return aibVar;
                }
                if (z) {
                    c36 c2 = pc3Var.c();
                    jc3 jc3Var = new jc3(pc3Var, i3, v03Var2, (byte) 0);
                    hc3Var.a = pc3Var;
                    hc3Var.b = null;
                    hc3Var.f = 3;
                    obj = c2.e(jc3Var, hc3Var);
                    if (obj != r13Var) {
                        pc3Var2 = pc3Var;
                        wc8Var = (wc8) obj;
                        aib aibVar222 = (aib) wc8Var.a;
                        if (((Boolean) wc8Var.b).booleanValue()) {
                        }
                        return aibVar222;
                    }
                } else {
                    c36 c3 = pc3Var.c();
                    ic3 ic3Var = new ic3(pc3Var, null);
                    hc3Var.a = pc3Var;
                    hc3Var.b = null;
                    hc3Var.f = 2;
                    obj = c3.c(ic3Var, hc3Var);
                    if (obj != r13Var) {
                        pc3Var2 = pc3Var;
                        wc8Var = (wc8) obj;
                        aib aibVar2222 = (aib) wc8Var.a;
                        if (((Boolean) wc8Var.b).booleanValue()) {
                        }
                        return aibVar2222;
                    }
                }
                return r13Var;
            }
        }
        hc3Var = new hc3(this, v03Var);
        Object obj2 = hc3Var.d;
        i = hc3Var.f;
        v03 v03Var22 = null;
        r13Var = r13.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = aibVar instanceof la3;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return r13Var;
    }

    @Override // pb3
    public final du4 getData() {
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
    public final Object h(boolean z, w03 w03Var) {
        kc3 kc3Var;
        int i;
        mo9 mo9Var;
        v13 v13Var;
        pc3 pc3Var;
        boolean z2;
        mo9 mo9Var2;
        v13 v13Var2;
        Object c;
        ko9 ko9Var;
        mo9 mo9Var3;
        pc3 pc3Var2;
        int i2;
        Object obj;
        if (w03Var instanceof kc3) {
            kc3Var = (kc3) w03Var;
            int i3 = kc3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                kc3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = kc3Var.h;
                i = kc3Var.r;
                byte b = 1;
                v03 v03Var = null;
                r13 r13Var = r13.a;
                switch (i) {
                    case 0:
                        wjf.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            c36 c2 = c();
                            kc3Var.a = this;
                            kc3Var.e = z;
                            kc3Var.r = 3;
                            obj2 = c2.b(kc3Var);
                            break;
                        } else {
                            kc3Var.a = this;
                            kc3Var.e = z;
                            kc3Var.r = 1;
                            obj2 = ((uk4) this.j.getValue()).a(new yb3(i4, v03Var), kc3Var);
                            break;
                        }
                        return r13Var;
                    case 1:
                        z = kc3Var.e;
                        this = (pc3) kc3Var.a;
                        wjf.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        c36 c3 = this.c();
                        kc3Var.a = this;
                        kc3Var.b = obj2;
                        kc3Var.e = z;
                        kc3Var.f = hashCode;
                        kc3Var.r = 2;
                        Object b2 = c3.b(kc3Var);
                        if (b2 != r13Var) {
                            pc3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new la3(i2, ((Number) obj2).intValue(), obj);
                        }
                        return r13Var;
                    case 2:
                        i2 = kc3Var.f;
                        z = kc3Var.e;
                        obj = kc3Var.b;
                        pc3Var2 = (pc3) kc3Var.a;
                        try {
                            wjf.b(obj2);
                            return new la3(i2, ((Number) obj2).intValue(), obj);
                        } catch (v13 e) {
                            e = e;
                            this = pc3Var2;
                            mo9Var = new mo9();
                            kf8 kf8Var = this.b;
                            kc3Var.a = this;
                            kc3Var.b = e;
                            kc3Var.c = mo9Var;
                            kc3Var.d = mo9Var;
                            kc3Var.e = z;
                            kc3Var.r = 5;
                            Object invoke = ((xz4) kf8Var.b).invoke(e);
                            if (invoke != r13Var) {
                                v13Var = e;
                                obj2 = invoke;
                                pc3Var = this;
                                z2 = z;
                                mo9Var2 = mo9Var;
                                mo9Var2.a = obj2;
                                ko9 ko9Var2 = new ko9();
                                try {
                                    lc3 lc3Var = new lc3(mo9Var, pc3Var, ko9Var2, (v03) null);
                                    kc3Var.a = v13Var;
                                    kc3Var.b = mo9Var;
                                    kc3Var.c = ko9Var2;
                                    kc3Var.d = null;
                                    kc3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != r13Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    v13Var2 = v13Var;
                                    v6f.a(v13Var2, th);
                                    throw v13Var2;
                                }
                            }
                            return r13Var;
                        }
                    case 3:
                        z = kc3Var.e;
                        this = (pc3) kc3Var.a;
                        wjf.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        c36 c4 = this.c();
                        jc3 jc3Var = new jc3(this, intValue, v03Var, b);
                        kc3Var.a = this;
                        kc3Var.e = z;
                        kc3Var.r = 4;
                        obj2 = c4.e(jc3Var, kc3Var);
                        break;
                    case 4:
                        boolean z3 = kc3Var.e;
                        wjf.b(obj2);
                        return (la3) obj2;
                    case 5:
                        z2 = kc3Var.e;
                        mo9Var2 = kc3Var.d;
                        mo9Var = (mo9) kc3Var.c;
                        v13Var = (v13) kc3Var.b;
                        pc3Var = (pc3) kc3Var.a;
                        wjf.b(obj2);
                        mo9Var2.a = obj2;
                        ko9 ko9Var22 = new ko9();
                        lc3 lc3Var2 = new lc3(mo9Var, pc3Var, ko9Var22, (v03) null);
                        kc3Var.a = v13Var;
                        kc3Var.b = mo9Var;
                        kc3Var.c = ko9Var22;
                        kc3Var.d = null;
                        kc3Var.r = 6;
                        if (z2) {
                            c = pc3Var.c().c(new ya3(lc3Var2, v03Var, b), kc3Var);
                        } else {
                            pc3Var.getClass();
                            c = lc3Var2.invoke(kc3Var);
                        }
                        if (c != r13Var) {
                            ko9Var = ko9Var22;
                            mo9Var3 = mo9Var;
                            Object obj3 = mo9Var3.a;
                            return new la3(obj3 != null ? obj3.hashCode() : 0, ko9Var.a, obj3);
                        }
                        return r13Var;
                    case 6:
                        ko9Var = (ko9) kc3Var.c;
                        mo9Var3 = (mo9) kc3Var.b;
                        v13Var2 = (v13) kc3Var.a;
                        try {
                            wjf.b(obj2);
                            Object obj32 = mo9Var3.a;
                            return new la3(obj32 != null ? obj32.hashCode() : 0, ko9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            v6f.a(v13Var2, th);
                            throw v13Var2;
                        }
                    default:
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        kc3Var = new kc3(this, w03Var);
        Object obj22 = kc3Var.h;
        i = kc3Var.r;
        byte b3 = 1;
        v03 v03Var2 = null;
        r13 r13Var2 = r13.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, w03 w03Var) {
        nc3 nc3Var;
        int i;
        ko9 ko9Var;
        if (w03Var instanceof nc3) {
            nc3Var = (nc3) w03Var;
            int i2 = nc3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                nc3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = nc3Var.b;
                i = nc3Var.d;
                if (i != 0) {
                    wjf.b(obj2);
                    ko9 ko9Var2 = new ko9();
                    uk4 uk4Var = (uk4) this.j.getValue();
                    oc3 oc3Var = new oc3(ko9Var2, this, obj, z, null);
                    nc3Var.a = ko9Var2;
                    nc3Var.d = 1;
                    Object b = uk4Var.b(oc3Var, nc3Var);
                    r13 r13Var = r13.a;
                    if (b == r13Var) {
                        return r13Var;
                    }
                    ko9Var = ko9Var2;
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ko9Var = nc3Var.a;
                    wjf.b(obj2);
                }
                return new Integer(ko9Var.a);
            }
        }
        nc3Var = new nc3(this, w03Var);
        Object obj22 = nc3Var.b;
        i = nc3Var.d;
        if (i != 0) {
        }
        return new Integer(ko9Var.a);
    }
}
