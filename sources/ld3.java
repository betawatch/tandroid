// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ld3 implements lc3 {
    public final ol4 a;
    public final kc5 b;
    public final k23 c;
    public final zl8 d;
    public int f;
    public w9b g;
    public final ira i;
    public final w0c k;
    public final ira l;
    public final sx7 e = new sx7();
    public final mgf h = new mgf((byte) 27);
    public final w0c j = new w0c(new qc3(this, 1));

    public ld3(ol4 ol4Var, List list, kc5 kc5Var, k23 k23Var) {
        this.a = ol4Var;
        this.b = kc5Var;
        this.c = k23Var;
        p13 p13Var = null;
        byte b = 0;
        this.d = new zl8(new xc3(this, p13Var, b), (byte) 16);
        this.i = new ira(this, list);
        this.k = new w0c(new qc3(this, b));
        this.l = new ira(k23Var, new id3(this, b), new hl1(this, p13Var, (byte) 5));
    }

    @Override // lc3
    public final Object a(k15 k15Var, q13 q13Var) {
        bfe bfeVar = (bfe) q13Var.getContext().get(bbh.e);
        if (bfeVar != null) {
            bfeVar.a(this);
        }
        return i2g.c(new bfe(bfeVar, this), new gl1(this, k15Var, null, (byte) 1), q13Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(q13 q13Var) {
        yc3 yc3Var;
        int i;
        sx7 sx7Var;
        int i2;
        try {
            if (q13Var instanceof yc3) {
                yc3Var = (yc3) q13Var;
                int i3 = yc3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    yc3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = yc3Var.c;
                    i = yc3Var.e;
                    if (i != 0) {
                        q5h.b(obj);
                        yc3Var.a = this;
                        sx7Var = this.e;
                        yc3Var.b = sx7Var;
                        yc3Var.e = 1;
                        Object d = sx7Var.d(yc3Var);
                        l23 l23Var = l23.a;
                        if (d == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        sx7 sx7Var2 = yc3Var.b;
                        ld3 ld3Var = yc3Var.a;
                        q5h.b(obj);
                        sx7Var = sx7Var2;
                        this = ld3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        w9b w9bVar = this.g;
                        if (w9bVar != null) {
                            w9bVar.cancel(null);
                        }
                        this.g = null;
                    }
                    sx7Var.f(null);
                    return rde.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            sx7Var.f(null);
            return rde.a;
        } catch (Throwable th) {
            sx7Var.f(null);
            throw th;
        }
        yc3Var = new yc3(this, q13Var);
        Object obj2 = yc3Var.c;
        i = yc3Var.e;
        if (i != 0) {
        }
    }

    public final b46 c() {
        return (b46) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [gu2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [ov9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ld3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [ld3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [gu2, n86] */
    /* JADX WARN: Type inference failed for: r9v8, types: [fu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(mg7 mg7Var, q13 q13Var) {
        zc3 zc3Var;
        int i;
        Throwable th;
        Throwable a;
        gu2 gu2Var;
        ?? r9;
        Object c;
        gu2 gu2Var2;
        if (q13Var instanceof zc3) {
            zc3Var = (zc3) q13Var;
            int i2 = zc3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zc3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = zc3Var.d;
                i = zc3Var.f;
                l23 l23Var = l23.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                gu2 gu2Var3 = zc3Var.c;
                                ld3 ld3Var = zc3Var.b;
                                mg7 mg7Var2 = (mg7) zc3Var.a;
                                q5h.b(r11);
                                gu2Var = gu2Var3;
                                r9 = ld3Var;
                                mg7Var = mg7Var2;
                            } else if (i != 3) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (fu2) zc3Var.a;
                        q5h.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new ov9(th);
                        a = pv9.a(r11);
                        ?? r92 = (gu2) this;
                        if (a == null) {
                        }
                        return rde.a;
                    }
                    a = pv9.a(r11);
                    ?? r922 = (gu2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return rde.a;
                }
                q5h.b(r11);
                r11 = mg7Var.b;
                try {
                    rjb h = this.h.h();
                    if (h instanceof hb3) {
                        k15 k15Var = mg7Var.a;
                        c23 c23Var = mg7Var.d;
                        zc3Var.a = r11;
                        zc3Var.f = 1;
                        c = c().c(new hd3((ld3) this, c23Var, k15Var, (p13) null), zc3Var);
                        gu2Var2 = r11;
                    } else {
                        if (!(h instanceof nm9 ? true : h instanceof xce)) {
                            if (h instanceof hq4) {
                                throw ((hq4) h).b;
                            }
                            throw new ku2();
                        }
                        if (h != mg7Var.c) {
                            h.getClass();
                            throw ((nm9) h).b;
                        }
                        zc3Var.a = mg7Var;
                        zc3Var.b = this;
                        zc3Var.c = r11;
                        zc3Var.f = 2;
                        Object f = f(zc3Var);
                        this = this;
                        gu2Var = r11;
                    }
                    return l23Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new ov9(th);
                    a = pv9.a(r11);
                    ?? r9222 = (gu2) this;
                    if (a == null) {
                    }
                    return rde.a;
                }
                k15 k15Var2 = mg7Var.a;
                c23 c23Var2 = mg7Var.d;
                zc3Var.a = gu2Var;
                zc3Var.b = null;
                zc3Var.c = null;
                zc3Var.f = 3;
                c = r9.c().c(new hd3((ld3) r9, c23Var2, k15Var2, (p13) null), zc3Var);
                gu2Var2 = gu2Var;
            }
        }
        zc3Var = new zc3(this, q13Var);
        ?? r112 = zc3Var.d;
        i = zc3Var.f;
        l23 l23Var2 = l23.a;
        if (i == 0) {
        }
        k15 k15Var22 = mg7Var.a;
        c23 c23Var22 = mg7Var.d;
        zc3Var.a = gu2Var;
        zc3Var.b = null;
        zc3Var.c = null;
        zc3Var.f = 3;
        c = r9.c().c(new hd3((ld3) r9, c23Var22, k15Var22, (p13) null), zc3Var);
        gu2Var2 = gu2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(q13 q13Var) {
        ad3 ad3Var;
        int i;
        sx7 sx7Var;
        int i2;
        try {
            if (q13Var instanceof ad3) {
                ad3Var = (ad3) q13Var;
                int i3 = ad3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ad3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ad3Var.c;
                    i = ad3Var.e;
                    p13 p13Var = null;
                    if (i != 0) {
                        q5h.b(obj);
                        ad3Var.a = this;
                        sx7Var = this.e;
                        ad3Var.b = sx7Var;
                        ad3Var.e = 1;
                        Object d = sx7Var.d(ad3Var);
                        l23 l23Var = l23.a;
                        if (d == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        sx7 sx7Var2 = ad3Var.b;
                        ld3 ld3Var = ad3Var.a;
                        q5h.b(obj);
                        sx7Var = sx7Var2;
                        this = ld3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = i2g.b(this.c, new bd3(this, p13Var, (byte) 0));
                    }
                    sx7Var.f(null);
                    return rde.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            sx7Var.f(null);
            return rde.a;
        } catch (Throwable th) {
            sx7Var.f(null);
            throw th;
        }
        ad3Var = new ad3(this, q13Var);
        Object obj2 = ad3Var.c;
        i = ad3Var.e;
        p13 p13Var2 = null;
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
    public final Object f(q13 q13Var) {
        cd3 cd3Var;
        int i;
        int intValue;
        ld3 ld3Var;
        int i2;
        Throwable th;
        try {
            if (q13Var instanceof cd3) {
                cd3Var = (cd3) q13Var;
                int i3 = cd3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    cd3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = cd3Var.c;
                    i = cd3Var.e;
                    l23 l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj);
                        b46 c = c();
                        cd3Var.a = this;
                        cd3Var.e = 1;
                        obj = c.b(cd3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = cd3Var.b;
                            ld3Var = cd3Var.a;
                            try {
                                q5h.b(obj);
                                return rde.a;
                            } catch (Throwable th2) {
                                th = th2;
                                ld3Var.h.d1(new nm9(i2, th));
                                throw th;
                            }
                        }
                        this = cd3Var.a;
                        q5h.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    ira iraVar = this.i;
                    cd3Var.a = this;
                    cd3Var.b = intValue;
                    cd3Var.e = 2;
                }
            }
            ira iraVar2 = this.i;
            cd3Var.a = this;
            cd3Var.b = intValue;
            cd3Var.e = 2;
        } catch (Throwable th3) {
            ld3Var = this;
            i2 = intValue;
            th = th3;
            ld3Var.h.d1(new nm9(i2, th));
            throw th;
        }
        cd3Var = new cd3(this, q13Var);
        Object obj2 = cd3Var.c;
        i = cd3Var.e;
        l23 l23Var2 = l23.a;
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
    public final Object g(boolean z, p13 p13Var) {
        dd3 dd3Var;
        int i;
        l23 l23Var;
        ld3 ld3Var;
        rjb rjbVar;
        boolean z2;
        ld3 ld3Var2;
        ge8 ge8Var;
        if (p13Var instanceof dd3) {
            dd3Var = (dd3) p13Var;
            int i2 = dd3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dd3Var.f = i2 - TLObject.FLAG_31;
                Object obj = dd3Var.d;
                i = dd3Var.f;
                p13 p13Var2 = null;
                l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    rjb h = this.h.h();
                    if (h instanceof xce) {
                        dld.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    b46 c = c();
                    dd3Var.a = this;
                    dd3Var.b = h;
                    dd3Var.c = z;
                    dd3Var.f = 1;
                    Object b = c.b(dd3Var);
                    if (b != l23Var) {
                        ld3Var = this;
                        rjbVar = h;
                        obj = b;
                    }
                    return l23Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        ld3Var2 = dd3Var.a;
                        q5h.b(obj);
                        ge8Var = (ge8) obj;
                        rjb rjbVar2 = (rjb) ge8Var.a;
                        if (((Boolean) ge8Var.b).booleanValue()) {
                        }
                        return rjbVar2;
                    }
                    if (i != 3) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ld3Var2 = dd3Var.a;
                    q5h.b(obj);
                    ge8Var = (ge8) obj;
                    rjb rjbVar22 = (rjb) ge8Var.a;
                    if (((Boolean) ge8Var.b).booleanValue()) {
                        ld3Var2.h.d1(rjbVar22);
                    }
                    return rjbVar22;
                }
                z = dd3Var.c;
                rjbVar = dd3Var.b;
                ld3Var = dd3Var.a;
                q5h.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = rjbVar instanceof hb3;
                int i3 = !z2 ? rjbVar.a : -1;
                if (!z2 && intValue == i3) {
                    return rjbVar;
                }
                if (z) {
                    b46 c2 = ld3Var.c();
                    fd3 fd3Var = new fd3(ld3Var, i3, p13Var2, (byte) 0);
                    dd3Var.a = ld3Var;
                    dd3Var.b = null;
                    dd3Var.f = 3;
                    obj = c2.e(fd3Var, dd3Var);
                    if (obj != l23Var) {
                        ld3Var2 = ld3Var;
                        ge8Var = (ge8) obj;
                        rjb rjbVar222 = (rjb) ge8Var.a;
                        if (((Boolean) ge8Var.b).booleanValue()) {
                        }
                        return rjbVar222;
                    }
                } else {
                    b46 c3 = ld3Var.c();
                    ed3 ed3Var = new ed3(ld3Var, null);
                    dd3Var.a = ld3Var;
                    dd3Var.b = null;
                    dd3Var.f = 2;
                    obj = c3.c(ed3Var, dd3Var);
                    if (obj != l23Var) {
                        ld3Var2 = ld3Var;
                        ge8Var = (ge8) obj;
                        rjb rjbVar2222 = (rjb) ge8Var.a;
                        if (((Boolean) ge8Var.b).booleanValue()) {
                        }
                        return rjbVar2222;
                    }
                }
                return l23Var;
            }
        }
        dd3Var = new dd3(this, p13Var);
        Object obj2 = dd3Var.d;
        i = dd3Var.f;
        p13 p13Var22 = null;
        l23Var = l23.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = rjbVar instanceof hb3;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return l23Var;
    }

    @Override // lc3
    public final cv4 getData() {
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
    public final Object h(boolean z, q13 q13Var) {
        gd3 gd3Var;
        int i;
        zp9 zp9Var;
        p23 p23Var;
        ld3 ld3Var;
        boolean z2;
        zp9 zp9Var2;
        p23 p23Var2;
        Object c;
        xp9 xp9Var;
        zp9 zp9Var3;
        ld3 ld3Var2;
        int i2;
        Object obj;
        if (q13Var instanceof gd3) {
            gd3Var = (gd3) q13Var;
            int i3 = gd3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                gd3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = gd3Var.h;
                i = gd3Var.r;
                byte b = 1;
                p13 p13Var = null;
                l23 l23Var = l23.a;
                switch (i) {
                    case 0:
                        q5h.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            b46 c2 = c();
                            gd3Var.a = this;
                            gd3Var.e = z;
                            gd3Var.r = 3;
                            obj2 = c2.b(gd3Var);
                            break;
                        } else {
                            gd3Var.a = this;
                            gd3Var.e = z;
                            gd3Var.r = 1;
                            obj2 = ((rl4) this.j.getValue()).a(new uc3(i4, p13Var), gd3Var);
                            break;
                        }
                        return l23Var;
                    case 1:
                        z = gd3Var.e;
                        this = (ld3) gd3Var.a;
                        q5h.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        b46 c3 = this.c();
                        gd3Var.a = this;
                        gd3Var.b = obj2;
                        gd3Var.e = z;
                        gd3Var.f = hashCode;
                        gd3Var.r = 2;
                        Object b2 = c3.b(gd3Var);
                        if (b2 != l23Var) {
                            ld3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new hb3(i2, ((Number) obj2).intValue(), obj);
                        }
                        return l23Var;
                    case 2:
                        i2 = gd3Var.f;
                        z = gd3Var.e;
                        obj = gd3Var.b;
                        ld3Var2 = (ld3) gd3Var.a;
                        try {
                            q5h.b(obj2);
                            return new hb3(i2, ((Number) obj2).intValue(), obj);
                        } catch (p23 e) {
                            e = e;
                            this = ld3Var2;
                            zp9Var = new zp9();
                            kc5 kc5Var = this.b;
                            gd3Var.a = this;
                            gd3Var.b = e;
                            gd3Var.c = zp9Var;
                            gd3Var.d = zp9Var;
                            gd3Var.e = z;
                            gd3Var.r = 5;
                            Object invoke = ((w05) kc5Var.b).invoke(e);
                            if (invoke != l23Var) {
                                p23Var = e;
                                obj2 = invoke;
                                ld3Var = this;
                                z2 = z;
                                zp9Var2 = zp9Var;
                                zp9Var2.a = obj2;
                                xp9 xp9Var2 = new xp9();
                                try {
                                    hd3 hd3Var = new hd3(zp9Var, ld3Var, xp9Var2, (p13) null);
                                    gd3Var.a = p23Var;
                                    gd3Var.b = zp9Var;
                                    gd3Var.c = xp9Var2;
                                    gd3Var.d = null;
                                    gd3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != l23Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    p23Var2 = p23Var;
                                    qsg.a(p23Var2, th);
                                    throw p23Var2;
                                }
                            }
                            return l23Var;
                        }
                    case 3:
                        z = gd3Var.e;
                        this = (ld3) gd3Var.a;
                        q5h.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        b46 c4 = this.c();
                        fd3 fd3Var = new fd3(this, intValue, p13Var, b);
                        gd3Var.a = this;
                        gd3Var.e = z;
                        gd3Var.r = 4;
                        obj2 = c4.e(fd3Var, gd3Var);
                        break;
                    case 4:
                        boolean z3 = gd3Var.e;
                        q5h.b(obj2);
                        return (hb3) obj2;
                    case 5:
                        z2 = gd3Var.e;
                        zp9Var2 = gd3Var.d;
                        zp9Var = (zp9) gd3Var.c;
                        p23Var = (p23) gd3Var.b;
                        ld3Var = (ld3) gd3Var.a;
                        q5h.b(obj2);
                        zp9Var2.a = obj2;
                        xp9 xp9Var22 = new xp9();
                        hd3 hd3Var2 = new hd3(zp9Var, ld3Var, xp9Var22, (p13) null);
                        gd3Var.a = p23Var;
                        gd3Var.b = zp9Var;
                        gd3Var.c = xp9Var22;
                        gd3Var.d = null;
                        gd3Var.r = 6;
                        if (z2) {
                            c = ld3Var.c().c(new ub3(hd3Var2, p13Var, b), gd3Var);
                        } else {
                            ld3Var.getClass();
                            c = hd3Var2.invoke(gd3Var);
                        }
                        if (c != l23Var) {
                            xp9Var = xp9Var22;
                            zp9Var3 = zp9Var;
                            Object obj3 = zp9Var3.a;
                            return new hb3(obj3 != null ? obj3.hashCode() : 0, xp9Var.a, obj3);
                        }
                        return l23Var;
                    case 6:
                        xp9Var = (xp9) gd3Var.c;
                        zp9Var3 = (zp9) gd3Var.b;
                        p23Var2 = (p23) gd3Var.a;
                        try {
                            q5h.b(obj2);
                            Object obj32 = zp9Var3.a;
                            return new hb3(obj32 != null ? obj32.hashCode() : 0, xp9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            qsg.a(p23Var2, th);
                            throw p23Var2;
                        }
                    default:
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        gd3Var = new gd3(this, q13Var);
        Object obj22 = gd3Var.h;
        i = gd3Var.r;
        byte b3 = 1;
        p13 p13Var2 = null;
        l23 l23Var2 = l23.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, q13 q13Var) {
        jd3 jd3Var;
        int i;
        xp9 xp9Var;
        if (q13Var instanceof jd3) {
            jd3Var = (jd3) q13Var;
            int i2 = jd3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jd3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = jd3Var.b;
                i = jd3Var.d;
                if (i != 0) {
                    q5h.b(obj2);
                    xp9 xp9Var2 = new xp9();
                    rl4 rl4Var = (rl4) this.j.getValue();
                    kd3 kd3Var = new kd3(xp9Var2, this, obj, z, null);
                    jd3Var.a = xp9Var2;
                    jd3Var.d = 1;
                    Object b = rl4Var.b(kd3Var, jd3Var);
                    l23 l23Var = l23.a;
                    if (b == l23Var) {
                        return l23Var;
                    }
                    xp9Var = xp9Var2;
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xp9Var = jd3Var.a;
                    q5h.b(obj2);
                }
                return new Integer(xp9Var.a);
            }
        }
        jd3Var = new jd3(this, q13Var);
        Object obj22 = jd3Var.b;
        i = jd3Var.d;
        if (i != 0) {
        }
        return new Integer(xp9Var.a);
    }
}
