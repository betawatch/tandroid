// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oa3 implements o93 {
    public final vf4 a;
    public final gw8 b;
    public final sz2 c;
    public final v59 d;
    public int f;
    public mwa g;
    public final hea i;
    public final pmb j;
    public final pmb k;
    public final d5d l;
    public final zn7 e = new zn7();
    public final ls9 h = new ls9((byte) 26);

    public oa3(vf4 vf4Var, List list, gw8 gw8Var, sz2 sz2Var) {
        this.a = vf4Var;
        this.b = gw8Var;
        this.c = sz2Var;
        xy2 xy2Var = null;
        byte b = 0;
        this.d = new v59(new aa3(this, xy2Var, b), (byte) 6);
        hea heaVar = new hea();
        heaVar.d = this;
        heaVar.a = new zn7();
        heaVar.b = f5e.a();
        heaVar.c = kn2.k(list);
        this.i = heaVar;
        this.j = new pmb(new t93(this, (byte) 1));
        this.k = new pmb(new t93(this, b));
        this.l = new d5d(sz2Var, new la3(this, b), new kj1(this, xy2Var, (byte) 5));
    }

    @Override // o93
    public final Object a(bv4 bv4Var, yy2 yy2Var) {
        ngc ngcVar = (ngc) yy2Var.getContext().get(xk7.d);
        if (ngcVar != null) {
            ngcVar.a(this);
        }
        return j1e.c(new ngc(ngcVar, this), new jj1(this, bv4Var, null, (byte) 1), yy2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yy2 yy2Var) {
        ba3 ba3Var;
        int i;
        zn7 zn7Var;
        int i2;
        try {
            if (yy2Var instanceof ba3) {
                ba3Var = (ba3) yy2Var;
                int i3 = ba3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ba3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ba3Var.c;
                    i = ba3Var.e;
                    if (i != 0) {
                        j4f.b(obj);
                        ba3Var.a = this;
                        zn7Var = this.e;
                        ba3Var.b = zn7Var;
                        ba3Var.e = 1;
                        Object d = zn7Var.d(ba3Var);
                        tz2 tz2Var = tz2.a;
                        if (d == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zn7 zn7Var2 = ba3Var.b;
                        oa3 oa3Var = ba3Var.a;
                        j4f.b(obj);
                        zn7Var = zn7Var2;
                        this = oa3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        mwa mwaVar = this.g;
                        if (mwaVar != null) {
                            mwaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    zn7Var.f(null);
                    return gfc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            zn7Var.f(null);
            return gfc.a;
        } catch (Throwable th) {
            zn7Var.f(null);
            throw th;
        }
        ba3Var = new ba3(this, yy2Var);
        Object obj2 = ba3Var.c;
        i = ba3Var.e;
        if (i != 0) {
        }
    }

    public final jv5 c() {
        return (jv5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, mr2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [rj9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [oa3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [oa3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [mr2, qz5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [lr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(j77 j77Var, yy2 yy2Var) {
        ca3 ca3Var;
        int i;
        Throwable th;
        Throwable a;
        mr2 mr2Var;
        ?? r9;
        Object c;
        mr2 mr2Var2;
        if (yy2Var instanceof ca3) {
            ca3Var = (ca3) yy2Var;
            int i2 = ca3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ca3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = ca3Var.d;
                i = ca3Var.f;
                tz2 tz2Var = tz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                mr2 mr2Var3 = ca3Var.c;
                                oa3 oa3Var = ca3Var.b;
                                j77 j77Var2 = (j77) ca3Var.a;
                                j4f.b(r11);
                                mr2Var = mr2Var3;
                                r9 = oa3Var;
                                j77Var = j77Var2;
                            } else if (i != 3) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (lr2) ca3Var.a;
                        j4f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new rj9(th);
                        a = sj9.a(r11);
                        ?? r92 = (mr2) this;
                        if (a == null) {
                        }
                        return gfc.a;
                    }
                    a = sj9.a(r11);
                    ?? r922 = (mr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return gfc.a;
                }
                j4f.b(r11);
                r11 = j77Var.b;
                try {
                    a6b s = this.h.s();
                    if (s instanceof k83) {
                        bv4 bv4Var = j77Var.a;
                        kz2 kz2Var = j77Var.d;
                        ca3Var.a = r11;
                        ca3Var.f = 1;
                        c = c().c(new ka3((oa3) this, kz2Var, bv4Var, (xy2) null), ca3Var);
                        mr2Var2 = r11;
                    } else {
                        if (!(s instanceof ka9 ? true : s instanceof oec)) {
                            if (s instanceof nk4) {
                                throw ((nk4) s).b;
                            }
                            throw new qr2();
                        }
                        if (s != j77Var.c) {
                            s.getClass();
                            throw ((ka9) s).b;
                        }
                        ca3Var.a = j77Var;
                        ca3Var.b = this;
                        ca3Var.c = r11;
                        ca3Var.f = 2;
                        Object f = f(ca3Var);
                        this = this;
                        mr2Var = r11;
                    }
                    return tz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new rj9(th);
                    a = sj9.a(r11);
                    ?? r9222 = (mr2) this;
                    if (a == null) {
                    }
                    return gfc.a;
                }
                bv4 bv4Var2 = j77Var.a;
                kz2 kz2Var2 = j77Var.d;
                ca3Var.a = mr2Var;
                ca3Var.b = null;
                ca3Var.c = null;
                ca3Var.f = 3;
                c = r9.c().c(new ka3((oa3) r9, kz2Var2, bv4Var2, (xy2) null), ca3Var);
                mr2Var2 = mr2Var;
            }
        }
        ca3Var = new ca3(this, yy2Var);
        ?? r112 = ca3Var.d;
        i = ca3Var.f;
        tz2 tz2Var2 = tz2.a;
        if (i == 0) {
        }
        bv4 bv4Var22 = j77Var.a;
        kz2 kz2Var22 = j77Var.d;
        ca3Var.a = mr2Var;
        ca3Var.b = null;
        ca3Var.c = null;
        ca3Var.f = 3;
        c = r9.c().c(new ka3((oa3) r9, kz2Var22, bv4Var22, (xy2) null), ca3Var);
        mr2Var2 = mr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(yy2 yy2Var) {
        da3 da3Var;
        int i;
        zn7 zn7Var;
        int i2;
        try {
            if (yy2Var instanceof da3) {
                da3Var = (da3) yy2Var;
                int i3 = da3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    da3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = da3Var.c;
                    i = da3Var.e;
                    xy2 xy2Var = null;
                    if (i != 0) {
                        j4f.b(obj);
                        da3Var.a = this;
                        zn7Var = this.e;
                        da3Var.b = zn7Var;
                        da3Var.e = 1;
                        Object d = zn7Var.d(da3Var);
                        tz2 tz2Var = tz2.a;
                        if (d == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zn7 zn7Var2 = da3Var.b;
                        oa3 oa3Var = da3Var.a;
                        j4f.b(obj);
                        zn7Var = zn7Var2;
                        this = oa3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = j1e.b(this.c, new ea3(this, xy2Var, (byte) 0));
                    }
                    zn7Var.f(null);
                    return gfc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            zn7Var.f(null);
            return gfc.a;
        } catch (Throwable th) {
            zn7Var.f(null);
            throw th;
        }
        da3Var = new da3(this, yy2Var);
        Object obj2 = da3Var.c;
        i = da3Var.e;
        xy2 xy2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.D(r0) != r4) goto L26;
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
    public final Object f(yy2 yy2Var) {
        fa3 fa3Var;
        int i;
        int intValue;
        oa3 oa3Var;
        int i2;
        Throwable th;
        try {
            if (yy2Var instanceof fa3) {
                fa3Var = (fa3) yy2Var;
                int i3 = fa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    fa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = fa3Var.c;
                    i = fa3Var.e;
                    tz2 tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        jv5 c = c();
                        fa3Var.a = this;
                        fa3Var.e = 1;
                        obj = c.b(fa3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = fa3Var.b;
                            oa3Var = fa3Var.a;
                            try {
                                j4f.b(obj);
                                return gfc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                oa3Var.h.J(new ka9(i2, th));
                                throw th;
                            }
                        }
                        this = fa3Var.a;
                        j4f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    hea heaVar = this.i;
                    fa3Var.a = this;
                    fa3Var.b = intValue;
                    fa3Var.e = 2;
                }
            }
            hea heaVar2 = this.i;
            fa3Var.a = this;
            fa3Var.b = intValue;
            fa3Var.e = 2;
        } catch (Throwable th3) {
            oa3Var = this;
            i2 = intValue;
            th = th3;
            oa3Var.h.J(new ka9(i2, th));
            throw th;
        }
        fa3Var = new fa3(this, yy2Var);
        Object obj2 = fa3Var.c;
        i = fa3Var.e;
        tz2 tz2Var2 = tz2.a;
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
    public final Object g(boolean z, xy2 xy2Var) {
        ga3 ga3Var;
        int i;
        tz2 tz2Var;
        oa3 oa3Var;
        a6b a6bVar;
        boolean z2;
        oa3 oa3Var2;
        q28 q28Var;
        if (xy2Var instanceof ga3) {
            ga3Var = (ga3) xy2Var;
            int i2 = ga3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ga3Var.f = i2 - TLObject.FLAG_31;
                Object obj = ga3Var.d;
                i = ga3Var.f;
                xy2 xy2Var2 = null;
                tz2Var = tz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    a6b s = this.h.s();
                    if (s instanceof oec) {
                        knb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    jv5 c = c();
                    ga3Var.a = this;
                    ga3Var.b = s;
                    ga3Var.c = z;
                    ga3Var.f = 1;
                    Object b = c.b(ga3Var);
                    if (b != tz2Var) {
                        oa3Var = this;
                        a6bVar = s;
                        obj = b;
                    }
                    return tz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        oa3Var2 = ga3Var.a;
                        j4f.b(obj);
                        q28Var = (q28) obj;
                        a6b a6bVar2 = (a6b) q28Var.a;
                        if (((Boolean) q28Var.b).booleanValue()) {
                        }
                        return a6bVar2;
                    }
                    if (i != 3) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa3Var2 = ga3Var.a;
                    j4f.b(obj);
                    q28Var = (q28) obj;
                    a6b a6bVar22 = (a6b) q28Var.a;
                    if (((Boolean) q28Var.b).booleanValue()) {
                        oa3Var2.h.J(a6bVar22);
                    }
                    return a6bVar22;
                }
                z = ga3Var.c;
                a6bVar = ga3Var.b;
                oa3Var = ga3Var.a;
                j4f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = a6bVar instanceof k83;
                int i3 = !z2 ? a6bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return a6bVar;
                }
                if (z) {
                    jv5 c2 = oa3Var.c();
                    ia3 ia3Var = new ia3(oa3Var, i3, xy2Var2, (byte) 0);
                    ga3Var.a = oa3Var;
                    ga3Var.b = null;
                    ga3Var.f = 3;
                    obj = c2.e(ia3Var, ga3Var);
                    if (obj != tz2Var) {
                        oa3Var2 = oa3Var;
                        q28Var = (q28) obj;
                        a6b a6bVar222 = (a6b) q28Var.a;
                        if (((Boolean) q28Var.b).booleanValue()) {
                        }
                        return a6bVar222;
                    }
                } else {
                    jv5 c3 = oa3Var.c();
                    ha3 ha3Var = new ha3(oa3Var, null);
                    ga3Var.a = oa3Var;
                    ga3Var.b = null;
                    ga3Var.f = 2;
                    obj = c3.c(ha3Var, ga3Var);
                    if (obj != tz2Var) {
                        oa3Var2 = oa3Var;
                        q28Var = (q28) obj;
                        a6b a6bVar2222 = (a6b) q28Var.a;
                        if (((Boolean) q28Var.b).booleanValue()) {
                        }
                        return a6bVar2222;
                    }
                }
                return tz2Var;
            }
        }
        ga3Var = new ga3(this, xy2Var);
        Object obj2 = ga3Var.d;
        i = ga3Var.f;
        xy2 xy2Var22 = null;
        tz2Var = tz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = a6bVar instanceof k83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return tz2Var;
    }

    @Override // o93
    public final gp4 getData() {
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
    public final Object h(boolean z, yy2 yy2Var) {
        ja3 ja3Var;
        int i;
        zd9 zd9Var;
        xz2 xz2Var;
        oa3 oa3Var;
        boolean z2;
        zd9 zd9Var2;
        xz2 xz2Var2;
        Object c;
        xd9 xd9Var;
        zd9 zd9Var3;
        oa3 oa3Var2;
        int i2;
        Object obj;
        if (yy2Var instanceof ja3) {
            ja3Var = (ja3) yy2Var;
            int i3 = ja3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ja3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = ja3Var.h;
                i = ja3Var.r;
                byte b = 1;
                xy2 xy2Var = null;
                tz2 tz2Var = tz2.a;
                switch (i) {
                    case 0:
                        j4f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            jv5 c2 = c();
                            ja3Var.a = this;
                            ja3Var.e = z;
                            ja3Var.r = 3;
                            obj2 = c2.b(ja3Var);
                            break;
                        } else {
                            ja3Var.a = this;
                            ja3Var.e = z;
                            ja3Var.r = 1;
                            obj2 = ((yf4) this.j.getValue()).a(new x93(i4, xy2Var), ja3Var);
                            break;
                        }
                        return tz2Var;
                    case 1:
                        z = ja3Var.e;
                        this = (oa3) ja3Var.a;
                        j4f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        jv5 c3 = this.c();
                        ja3Var.a = this;
                        ja3Var.b = obj2;
                        ja3Var.e = z;
                        ja3Var.f = hashCode;
                        ja3Var.r = 2;
                        Object b2 = c3.b(ja3Var);
                        if (b2 != tz2Var) {
                            oa3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new k83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return tz2Var;
                    case 2:
                        i2 = ja3Var.f;
                        z = ja3Var.e;
                        obj = ja3Var.b;
                        oa3Var2 = (oa3) ja3Var.a;
                        try {
                            j4f.b(obj2);
                            return new k83(i2, ((Number) obj2).intValue(), obj);
                        } catch (xz2 e) {
                            e = e;
                            this = oa3Var2;
                            zd9Var = new zd9();
                            gw8 gw8Var = this.b;
                            ja3Var.a = this;
                            ja3Var.b = e;
                            ja3Var.c = zd9Var;
                            ja3Var.d = zd9Var;
                            ja3Var.e = z;
                            ja3Var.r = 5;
                            Object invoke = ((nu4) gw8Var.b).invoke(e);
                            if (invoke != tz2Var) {
                                xz2Var = e;
                                obj2 = invoke;
                                oa3Var = this;
                                z2 = z;
                                zd9Var2 = zd9Var;
                                zd9Var2.a = obj2;
                                xd9 xd9Var2 = new xd9();
                                try {
                                    ka3 ka3Var = new ka3(zd9Var, oa3Var, xd9Var2, (xy2) null);
                                    ja3Var.a = xz2Var;
                                    ja3Var.b = zd9Var;
                                    ja3Var.c = xd9Var2;
                                    ja3Var.d = null;
                                    ja3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != tz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    xz2Var2 = xz2Var;
                                    gre.a(xz2Var2, th);
                                    throw xz2Var2;
                                }
                            }
                            return tz2Var;
                        }
                    case 3:
                        z = ja3Var.e;
                        this = (oa3) ja3Var.a;
                        j4f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        jv5 c4 = this.c();
                        ia3 ia3Var = new ia3(this, intValue, xy2Var, b);
                        ja3Var.a = this;
                        ja3Var.e = z;
                        ja3Var.r = 4;
                        obj2 = c4.e(ia3Var, ja3Var);
                        break;
                    case 4:
                        boolean z3 = ja3Var.e;
                        j4f.b(obj2);
                        return (k83) obj2;
                    case 5:
                        z2 = ja3Var.e;
                        zd9Var2 = ja3Var.d;
                        zd9Var = (zd9) ja3Var.c;
                        xz2Var = (xz2) ja3Var.b;
                        oa3Var = (oa3) ja3Var.a;
                        j4f.b(obj2);
                        zd9Var2.a = obj2;
                        xd9 xd9Var22 = new xd9();
                        ka3 ka3Var2 = new ka3(zd9Var, oa3Var, xd9Var22, (xy2) null);
                        ja3Var.a = xz2Var;
                        ja3Var.b = zd9Var;
                        ja3Var.c = xd9Var22;
                        ja3Var.d = null;
                        ja3Var.r = 6;
                        if (z2) {
                            c = oa3Var.c().c(new x83(ka3Var2, xy2Var, b), ja3Var);
                        } else {
                            oa3Var.getClass();
                            c = ka3Var2.invoke(ja3Var);
                        }
                        if (c != tz2Var) {
                            xd9Var = xd9Var22;
                            zd9Var3 = zd9Var;
                            Object obj3 = zd9Var3.a;
                            return new k83(obj3 != null ? obj3.hashCode() : 0, xd9Var.a, obj3);
                        }
                        return tz2Var;
                    case 6:
                        xd9Var = (xd9) ja3Var.c;
                        zd9Var3 = (zd9) ja3Var.b;
                        xz2Var2 = (xz2) ja3Var.a;
                        try {
                            j4f.b(obj2);
                            Object obj32 = zd9Var3.a;
                            return new k83(obj32 != null ? obj32.hashCode() : 0, xd9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            gre.a(xz2Var2, th);
                            throw xz2Var2;
                        }
                    default:
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        ja3Var = new ja3(this, yy2Var);
        Object obj22 = ja3Var.h;
        i = ja3Var.r;
        byte b3 = 1;
        xy2 xy2Var2 = null;
        tz2 tz2Var2 = tz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, yy2 yy2Var) {
        ma3 ma3Var;
        int i;
        xd9 xd9Var;
        if (yy2Var instanceof ma3) {
            ma3Var = (ma3) yy2Var;
            int i2 = ma3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ma3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ma3Var.b;
                i = ma3Var.d;
                if (i != 0) {
                    j4f.b(obj2);
                    xd9 xd9Var2 = new xd9();
                    yf4 yf4Var = (yf4) this.j.getValue();
                    na3 na3Var = new na3(xd9Var2, this, obj, z, null);
                    ma3Var.a = xd9Var2;
                    ma3Var.d = 1;
                    Object b = yf4Var.b(na3Var, ma3Var);
                    tz2 tz2Var = tz2.a;
                    if (b == tz2Var) {
                        return tz2Var;
                    }
                    xd9Var = xd9Var2;
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xd9Var = ma3Var.a;
                    j4f.b(obj2);
                }
                return new Integer(xd9Var.a);
            }
        }
        ma3Var = new ma3(this, yy2Var);
        Object obj22 = ma3Var.b;
        i = ma3Var.d;
        if (i != 0) {
        }
        return new Integer(xd9Var.a);
    }
}
