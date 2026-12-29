// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pa3 implements p93 {
    public final wh4 a;
    public final xa8 b;
    public final rz2 c;
    public final xa8 d;
    public int f;
    public p0b g;
    public final zzf i;
    public final grb k;
    public final zia l;
    public final tr7 e = new tr7();
    public final kq6 h = new kq6((byte) 28);
    public final grb j = new grb(new u93(this, 1));

    public pa3(wh4 wh4Var, List list, xa8 xa8Var, rz2 rz2Var) {
        this.a = wh4Var;
        this.b = xa8Var;
        this.c = rz2Var;
        wy2 wy2Var = null;
        byte b = 0;
        this.d = new xa8((Object) new ba3(this, wy2Var, b), (byte) 19);
        this.i = new zzf(this, list);
        this.k = new grb(new u93(this, b));
        this.l = new zia(rz2Var, new ma3(this, b), new xj1(this, wy2Var, (byte) 5));
    }

    @Override // p93
    public final Object a(lx4 lx4Var, xy2 xy2Var) {
        j9f j9fVar = (j9f) xy2Var.getContext().get(d5i.e);
        if (j9fVar != null) {
            j9fVar.a(this);
        }
        return uwg.c(new j9f(j9fVar, this), new wj1(this, lx4Var, null, (byte) 1), xy2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(xy2 xy2Var) {
        ca3 ca3Var;
        int i;
        tr7 tr7Var;
        int i2;
        try {
            if (xy2Var instanceof ca3) {
                ca3Var = (ca3) xy2Var;
                int i3 = ca3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ca3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ca3Var.c;
                    i = ca3Var.e;
                    if (i != 0) {
                        wzh.b(obj);
                        ca3Var.a = this;
                        tr7Var = this.e;
                        ca3Var.b = tr7Var;
                        ca3Var.e = 1;
                        Object d = tr7Var.d(ca3Var);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tr7 tr7Var2 = ca3Var.b;
                        pa3 pa3Var = ca3Var.a;
                        wzh.b(obj);
                        tr7Var = tr7Var2;
                        this = pa3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        p0b p0bVar = this.g;
                        if (p0bVar != null) {
                            p0bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    tr7Var.f(null);
                    return a8f.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            tr7Var.f(null);
            return a8f.a;
        } catch (Throwable th) {
            tr7Var.f(null);
            throw th;
        }
        ca3Var = new ca3(this, xy2Var);
        Object obj2 = ca3Var.c;
        i = ca3Var.e;
        if (i != 0) {
        }
    }

    public final oy5 c() {
        return (oy5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, sr2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [bo9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [pa3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [pa3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [sr2, w26] */
    /* JADX WARN: Type inference failed for: r9v8, types: [rr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ua7 ua7Var, xy2 xy2Var) {
        da3 da3Var;
        int i;
        Throwable th;
        Throwable a;
        sr2 sr2Var;
        ?? r9;
        Object c;
        sr2 sr2Var2;
        if (xy2Var instanceof da3) {
            da3Var = (da3) xy2Var;
            int i2 = da3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                da3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = da3Var.d;
                i = da3Var.f;
                sz2 sz2Var = sz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                sr2 sr2Var3 = da3Var.c;
                                pa3 pa3Var = da3Var.b;
                                ua7 ua7Var2 = (ua7) da3Var.a;
                                wzh.b(r11);
                                sr2Var = sr2Var3;
                                r9 = pa3Var;
                                ua7Var = ua7Var2;
                            } else if (i != 3) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (rr2) da3Var.a;
                        wzh.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new bo9(th);
                        a = co9.a(r11);
                        ?? r92 = (sr2) this;
                        if (a == null) {
                        }
                        return a8f.a;
                    }
                    a = co9.a(r11);
                    ?? r922 = (sr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return a8f.a;
                }
                wzh.b(r11);
                r11 = ua7Var.b;
                try {
                    gab j = this.h.j();
                    if (j instanceof l83) {
                        lx4 lx4Var = ua7Var.a;
                        jz2 jz2Var = ua7Var.d;
                        da3Var.a = r11;
                        da3Var.f = 1;
                        c = c().c(new la3((pa3) this, jz2Var, lx4Var, (wy2) null), da3Var);
                        sr2Var2 = r11;
                    } else {
                        if (!(j instanceof ef9 ? true : j instanceof h7f)) {
                            if (j instanceof om4) {
                                throw ((om4) j).b;
                            }
                            throw new wr2();
                        }
                        if (j != ua7Var.c) {
                            j.getClass();
                            throw ((ef9) j).b;
                        }
                        da3Var.a = ua7Var;
                        da3Var.b = this;
                        da3Var.c = r11;
                        da3Var.f = 2;
                        Object f = f(da3Var);
                        this = this;
                        sr2Var = r11;
                    }
                    return sz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new bo9(th);
                    a = co9.a(r11);
                    ?? r9222 = (sr2) this;
                    if (a == null) {
                    }
                    return a8f.a;
                }
                lx4 lx4Var2 = ua7Var.a;
                jz2 jz2Var2 = ua7Var.d;
                da3Var.a = sr2Var;
                da3Var.b = null;
                da3Var.c = null;
                da3Var.f = 3;
                c = r9.c().c(new la3((pa3) r9, jz2Var2, lx4Var2, (wy2) null), da3Var);
                sr2Var2 = sr2Var;
            }
        }
        da3Var = new da3(this, xy2Var);
        ?? r112 = da3Var.d;
        i = da3Var.f;
        sz2 sz2Var2 = sz2.a;
        if (i == 0) {
        }
        lx4 lx4Var22 = ua7Var.a;
        jz2 jz2Var22 = ua7Var.d;
        da3Var.a = sr2Var;
        da3Var.b = null;
        da3Var.c = null;
        da3Var.f = 3;
        c = r9.c().c(new la3((pa3) r9, jz2Var22, lx4Var22, (wy2) null), da3Var);
        sr2Var2 = sr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(xy2 xy2Var) {
        ea3 ea3Var;
        int i;
        tr7 tr7Var;
        int i2;
        try {
            if (xy2Var instanceof ea3) {
                ea3Var = (ea3) xy2Var;
                int i3 = ea3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ea3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ea3Var.c;
                    i = ea3Var.e;
                    wy2 wy2Var = null;
                    if (i != 0) {
                        wzh.b(obj);
                        ea3Var.a = this;
                        tr7Var = this.e;
                        ea3Var.b = tr7Var;
                        ea3Var.e = 1;
                        Object d = tr7Var.d(ea3Var);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tr7 tr7Var2 = ea3Var.b;
                        pa3 pa3Var = ea3Var.a;
                        wzh.b(obj);
                        tr7Var = tr7Var2;
                        this = pa3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = uwg.b(this.c, new fa3(this, wy2Var, (byte) 0));
                    }
                    tr7Var.f(null);
                    return a8f.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            tr7Var.f(null);
            return a8f.a;
        } catch (Throwable th) {
            tr7Var.f(null);
            throw th;
        }
        ea3Var = new ea3(this, xy2Var);
        Object obj2 = ea3Var.c;
        i = ea3Var.e;
        wy2 wy2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.C(r0) != r4) goto L26;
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
    public final Object f(xy2 xy2Var) {
        ga3 ga3Var;
        int i;
        int intValue;
        pa3 pa3Var;
        int i2;
        Throwable th;
        try {
            if (xy2Var instanceof ga3) {
                ga3Var = (ga3) xy2Var;
                int i3 = ga3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ga3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ga3Var.c;
                    i = ga3Var.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj);
                        oy5 c = c();
                        ga3Var.a = this;
                        ga3Var.e = 1;
                        obj = c.b(ga3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ga3Var.b;
                            pa3Var = ga3Var.a;
                            try {
                                wzh.b(obj);
                                return a8f.a;
                            } catch (Throwable th2) {
                                th = th2;
                                pa3Var.h.G(new ef9(i2, th));
                                throw th;
                            }
                        }
                        this = ga3Var.a;
                        wzh.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    zzf zzfVar = this.i;
                    ga3Var.a = this;
                    ga3Var.b = intValue;
                    ga3Var.e = 2;
                }
            }
            zzf zzfVar2 = this.i;
            ga3Var.a = this;
            ga3Var.b = intValue;
            ga3Var.e = 2;
        } catch (Throwable th3) {
            pa3Var = this;
            i2 = intValue;
            th = th3;
            pa3Var.h.G(new ef9(i2, th));
            throw th;
        }
        ga3Var = new ga3(this, xy2Var);
        Object obj2 = ga3Var.c;
        i = ga3Var.e;
        sz2 sz2Var2 = sz2.a;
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
    public final Object g(boolean z, wy2 wy2Var) {
        ha3 ha3Var;
        int i;
        sz2 sz2Var;
        pa3 pa3Var;
        gab gabVar;
        boolean z2;
        pa3 pa3Var2;
        e88 e88Var;
        if (wy2Var instanceof ha3) {
            ha3Var = (ha3) wy2Var;
            int i2 = ha3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ha3Var.f = i2 - TLObject.FLAG_31;
                Object obj = ha3Var.d;
                i = ha3Var.f;
                wy2 wy2Var2 = null;
                sz2Var = sz2.a;
                if (i != 0) {
                    wzh.b(obj);
                    gab j = this.h.j();
                    if (j instanceof h7f) {
                        rfe.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    oy5 c = c();
                    ha3Var.a = this;
                    ha3Var.b = j;
                    ha3Var.c = z;
                    ha3Var.f = 1;
                    Object b = c.b(ha3Var);
                    if (b != sz2Var) {
                        pa3Var = this;
                        gabVar = j;
                        obj = b;
                    }
                    return sz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        pa3Var2 = ha3Var.a;
                        wzh.b(obj);
                        e88Var = (e88) obj;
                        gab gabVar2 = (gab) e88Var.a;
                        if (((Boolean) e88Var.b).booleanValue()) {
                        }
                        return gabVar2;
                    }
                    if (i != 3) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pa3Var2 = ha3Var.a;
                    wzh.b(obj);
                    e88Var = (e88) obj;
                    gab gabVar22 = (gab) e88Var.a;
                    if (((Boolean) e88Var.b).booleanValue()) {
                        pa3Var2.h.G(gabVar22);
                    }
                    return gabVar22;
                }
                z = ha3Var.c;
                gabVar = ha3Var.b;
                pa3Var = ha3Var.a;
                wzh.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = gabVar instanceof l83;
                int i3 = !z2 ? gabVar.a : -1;
                if (!z2 && intValue == i3) {
                    return gabVar;
                }
                if (z) {
                    oy5 c2 = pa3Var.c();
                    ja3 ja3Var = new ja3(pa3Var, i3, wy2Var2, (byte) 0);
                    ha3Var.a = pa3Var;
                    ha3Var.b = null;
                    ha3Var.f = 3;
                    obj = c2.e(ja3Var, ha3Var);
                    if (obj != sz2Var) {
                        pa3Var2 = pa3Var;
                        e88Var = (e88) obj;
                        gab gabVar222 = (gab) e88Var.a;
                        if (((Boolean) e88Var.b).booleanValue()) {
                        }
                        return gabVar222;
                    }
                } else {
                    oy5 c3 = pa3Var.c();
                    ia3 ia3Var = new ia3(pa3Var, null);
                    ha3Var.a = pa3Var;
                    ha3Var.b = null;
                    ha3Var.f = 2;
                    obj = c3.c(ia3Var, ha3Var);
                    if (obj != sz2Var) {
                        pa3Var2 = pa3Var;
                        e88Var = (e88) obj;
                        gab gabVar2222 = (gab) e88Var.a;
                        if (((Boolean) e88Var.b).booleanValue()) {
                        }
                        return gabVar2222;
                    }
                }
                return sz2Var;
            }
        }
        ha3Var = new ha3(this, wy2Var);
        Object obj2 = ha3Var.d;
        i = ha3Var.f;
        wy2 wy2Var22 = null;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = gabVar instanceof l83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return sz2Var;
    }

    @Override // p93
    public final fr4 getData() {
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
    public final Object h(boolean z, xy2 xy2Var) {
        ka3 ka3Var;
        int i;
        mi9 mi9Var;
        wz2 wz2Var;
        pa3 pa3Var;
        boolean z2;
        mi9 mi9Var2;
        wz2 wz2Var2;
        Object c;
        ki9 ki9Var;
        mi9 mi9Var3;
        pa3 pa3Var2;
        int i2;
        Object obj;
        if (xy2Var instanceof ka3) {
            ka3Var = (ka3) xy2Var;
            int i3 = ka3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ka3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = ka3Var.h;
                i = ka3Var.r;
                byte b = 1;
                wy2 wy2Var = null;
                sz2 sz2Var = sz2.a;
                switch (i) {
                    case 0:
                        wzh.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            oy5 c2 = c();
                            ka3Var.a = this;
                            ka3Var.e = z;
                            ka3Var.r = 3;
                            obj2 = c2.b(ka3Var);
                            break;
                        } else {
                            ka3Var.a = this;
                            ka3Var.e = z;
                            ka3Var.r = 1;
                            obj2 = ((zh4) this.j.getValue()).a(new y93(i4, wy2Var), ka3Var);
                            break;
                        }
                        return sz2Var;
                    case 1:
                        z = ka3Var.e;
                        this = (pa3) ka3Var.a;
                        wzh.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        oy5 c3 = this.c();
                        ka3Var.a = this;
                        ka3Var.b = obj2;
                        ka3Var.e = z;
                        ka3Var.f = hashCode;
                        ka3Var.r = 2;
                        Object b2 = c3.b(ka3Var);
                        if (b2 != sz2Var) {
                            pa3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new l83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return sz2Var;
                    case 2:
                        i2 = ka3Var.f;
                        z = ka3Var.e;
                        obj = ka3Var.b;
                        pa3Var2 = (pa3) ka3Var.a;
                        try {
                            wzh.b(obj2);
                            return new l83(i2, ((Number) obj2).intValue(), obj);
                        } catch (wz2 e) {
                            e = e;
                            this = pa3Var2;
                            mi9Var = new mi9();
                            xa8 xa8Var = this.b;
                            ka3Var.a = this;
                            ka3Var.b = e;
                            ka3Var.c = mi9Var;
                            ka3Var.d = mi9Var;
                            ka3Var.e = z;
                            ka3Var.r = 5;
                            Object invoke = ((xw4) xa8Var.b).invoke(e);
                            if (invoke != sz2Var) {
                                wz2Var = e;
                                obj2 = invoke;
                                pa3Var = this;
                                z2 = z;
                                mi9Var2 = mi9Var;
                                mi9Var2.a = obj2;
                                ki9 ki9Var2 = new ki9();
                                try {
                                    la3 la3Var = new la3(mi9Var, pa3Var, ki9Var2, (wy2) null);
                                    ka3Var.a = wz2Var;
                                    ka3Var.b = mi9Var;
                                    ka3Var.c = ki9Var2;
                                    ka3Var.d = null;
                                    ka3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != sz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    wz2Var2 = wz2Var;
                                    unh.a(wz2Var2, th);
                                    throw wz2Var2;
                                }
                            }
                            return sz2Var;
                        }
                    case 3:
                        z = ka3Var.e;
                        this = (pa3) ka3Var.a;
                        wzh.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        oy5 c4 = this.c();
                        ja3 ja3Var = new ja3(this, intValue, wy2Var, b);
                        ka3Var.a = this;
                        ka3Var.e = z;
                        ka3Var.r = 4;
                        obj2 = c4.e(ja3Var, ka3Var);
                        break;
                    case 4:
                        boolean z3 = ka3Var.e;
                        wzh.b(obj2);
                        return (l83) obj2;
                    case 5:
                        z2 = ka3Var.e;
                        mi9Var2 = ka3Var.d;
                        mi9Var = (mi9) ka3Var.c;
                        wz2Var = (wz2) ka3Var.b;
                        pa3Var = (pa3) ka3Var.a;
                        wzh.b(obj2);
                        mi9Var2.a = obj2;
                        ki9 ki9Var22 = new ki9();
                        la3 la3Var2 = new la3(mi9Var, pa3Var, ki9Var22, (wy2) null);
                        ka3Var.a = wz2Var;
                        ka3Var.b = mi9Var;
                        ka3Var.c = ki9Var22;
                        ka3Var.d = null;
                        ka3Var.r = 6;
                        if (z2) {
                            c = pa3Var.c().c(new y83(la3Var2, wy2Var, b), ka3Var);
                        } else {
                            pa3Var.getClass();
                            c = la3Var2.invoke(ka3Var);
                        }
                        if (c != sz2Var) {
                            ki9Var = ki9Var22;
                            mi9Var3 = mi9Var;
                            Object obj3 = mi9Var3.a;
                            return new l83(obj3 != null ? obj3.hashCode() : 0, ki9Var.a, obj3);
                        }
                        return sz2Var;
                    case 6:
                        ki9Var = (ki9) ka3Var.c;
                        mi9Var3 = (mi9) ka3Var.b;
                        wz2Var2 = (wz2) ka3Var.a;
                        try {
                            wzh.b(obj2);
                            Object obj32 = mi9Var3.a;
                            return new l83(obj32 != null ? obj32.hashCode() : 0, ki9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            unh.a(wz2Var2, th);
                            throw wz2Var2;
                        }
                    default:
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        ka3Var = new ka3(this, xy2Var);
        Object obj22 = ka3Var.h;
        i = ka3Var.r;
        byte b3 = 1;
        wy2 wy2Var2 = null;
        sz2 sz2Var2 = sz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, xy2 xy2Var) {
        na3 na3Var;
        int i;
        ki9 ki9Var;
        if (xy2Var instanceof na3) {
            na3Var = (na3) xy2Var;
            int i2 = na3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                na3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = na3Var.b;
                i = na3Var.d;
                if (i != 0) {
                    wzh.b(obj2);
                    ki9 ki9Var2 = new ki9();
                    zh4 zh4Var = (zh4) this.j.getValue();
                    oa3 oa3Var = new oa3(ki9Var2, this, obj, z, null);
                    na3Var.a = ki9Var2;
                    na3Var.d = 1;
                    Object b = zh4Var.b(oa3Var, na3Var);
                    sz2 sz2Var = sz2.a;
                    if (b == sz2Var) {
                        return sz2Var;
                    }
                    ki9Var = ki9Var2;
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ki9Var = na3Var.a;
                    wzh.b(obj2);
                }
                return new Integer(ki9Var.a);
            }
        }
        na3Var = new na3(this, xy2Var);
        Object obj22 = na3Var.b;
        i = na3Var.d;
        if (i != 0) {
        }
        return new Integer(ki9Var.a);
    }
}
