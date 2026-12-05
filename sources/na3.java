// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class na3 implements n93 {
    public final eg4 a;
    public final e59 b;
    public final rz2 c;
    public final ct8 d;
    public int f;
    public zxa g;
    public final ofa i;
    public final cob j;
    public final cob k;
    public final s6d l;
    public final ko7 e = new ko7();
    public final qt9 h = new qt9((byte) 27);

    public na3(eg4 eg4Var, List list, e59 e59Var, rz2 rz2Var) {
        this.a = eg4Var;
        this.b = e59Var;
        this.c = rz2Var;
        wy2 wy2Var = null;
        byte b = 0;
        this.d = new ct8(new z93(this, wy2Var, b), (byte) 10);
        ofa ofaVar = new ofa();
        ofaVar.d = this;
        ofaVar.a = new ko7();
        ofaVar.b = v6e.a();
        ofaVar.c = jn2.k(list);
        this.i = ofaVar;
        this.j = new cob(new s93(this, (byte) 1));
        this.k = new cob(new s93(this, b));
        this.l = new s6d(rz2Var, new ka3(this, b), new jj1(this, wy2Var, (byte) 5));
    }

    @Override // n93
    public final Object a(jv4 jv4Var, xy2 xy2Var) {
        cic cicVar = (cic) xy2Var.getContext().get(il7.d);
        if (cicVar != null) {
            cicVar.a(this);
        }
        return z2e.c(new cic(cicVar, this), new ij1(this, jv4Var, null, (byte) 1), xy2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(xy2 xy2Var) {
        aa3 aa3Var;
        int i;
        ko7 ko7Var;
        int i2;
        try {
            if (xy2Var instanceof aa3) {
                aa3Var = (aa3) xy2Var;
                int i3 = aa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    aa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = aa3Var.c;
                    i = aa3Var.e;
                    if (i != 0) {
                        e6f.b(obj);
                        aa3Var.a = this;
                        ko7Var = this.e;
                        aa3Var.b = ko7Var;
                        aa3Var.e = 1;
                        Object d = ko7Var.d(aa3Var);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ko7 ko7Var2 = aa3Var.b;
                        na3 na3Var = aa3Var.a;
                        e6f.b(obj);
                        ko7Var = ko7Var2;
                        this = na3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        zxa zxaVar = this.g;
                        if (zxaVar != null) {
                            zxaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    ko7Var.f(null);
                    return vgc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            ko7Var.f(null);
            return vgc.a;
        } catch (Throwable th) {
            ko7Var.f(null);
            throw th;
        }
        aa3Var = new aa3(this, xy2Var);
        Object obj2 = aa3Var.c;
        i = aa3Var.e;
        if (i != 0) {
        }
    }

    public final rv5 c() {
        return (rv5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v3, types: [xk9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [na3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [na3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [a06, mr2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [lr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(t77 t77Var, xy2 xy2Var) {
        ba3 ba3Var;
        int i;
        Throwable th;
        Throwable a;
        mr2 mr2Var;
        ?? r9;
        Object c;
        mr2 mr2Var2;
        if (xy2Var instanceof ba3) {
            ba3Var = (ba3) xy2Var;
            int i2 = ba3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ba3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = ba3Var.d;
                i = ba3Var.f;
                sz2 sz2Var = sz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                mr2 mr2Var3 = ba3Var.c;
                                na3 na3Var = ba3Var.b;
                                t77 t77Var2 = (t77) ba3Var.a;
                                e6f.b(r11);
                                mr2Var = mr2Var3;
                                r9 = na3Var;
                                t77Var = t77Var2;
                            } else if (i != 3) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (lr2) ba3Var.a;
                        e6f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new xk9(th);
                        a = yk9.a(r11);
                        ?? r92 = (mr2) this;
                        if (a == null) {
                        }
                        return vgc.a;
                    }
                    a = yk9.a(r11);
                    ?? r922 = (mr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return vgc.a;
                }
                e6f.b(r11);
                r11 = t77Var.b;
                try {
                    o7b w = this.h.w();
                    if (w instanceof j83) {
                        jv4 jv4Var = t77Var.a;
                        jz2 jz2Var = t77Var.d;
                        ba3Var.a = r11;
                        ba3Var.f = 1;
                        c = c().c(new ja3((na3) this, jz2Var, jv4Var, (wy2) null), ba3Var);
                        mr2Var2 = r11;
                    } else {
                        if (!(w instanceof rb9 ? true : w instanceof dgc)) {
                            if (w instanceof yk4) {
                                throw ((yk4) w).b;
                            }
                            throw new qr2();
                        }
                        if (w != t77Var.c) {
                            w.getClass();
                            throw ((rb9) w).b;
                        }
                        ba3Var.a = t77Var;
                        ba3Var.b = this;
                        ba3Var.c = r11;
                        ba3Var.f = 2;
                        Object f = f(ba3Var);
                        this = this;
                        mr2Var = r11;
                    }
                    return sz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new xk9(th);
                    a = yk9.a(r11);
                    ?? r9222 = (mr2) this;
                    if (a == null) {
                    }
                    return vgc.a;
                }
                jv4 jv4Var2 = t77Var.a;
                jz2 jz2Var2 = t77Var.d;
                ba3Var.a = mr2Var;
                ba3Var.b = null;
                ba3Var.c = null;
                ba3Var.f = 3;
                c = r9.c().c(new ja3((na3) r9, jz2Var2, jv4Var2, (wy2) null), ba3Var);
                mr2Var2 = mr2Var;
            }
        }
        ba3Var = new ba3(this, xy2Var);
        ?? r112 = ba3Var.d;
        i = ba3Var.f;
        sz2 sz2Var2 = sz2.a;
        if (i == 0) {
        }
        jv4 jv4Var22 = t77Var.a;
        jz2 jz2Var22 = t77Var.d;
        ba3Var.a = mr2Var;
        ba3Var.b = null;
        ba3Var.c = null;
        ba3Var.f = 3;
        c = r9.c().c(new ja3((na3) r9, jz2Var22, jv4Var22, (wy2) null), ba3Var);
        mr2Var2 = mr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(xy2 xy2Var) {
        ca3 ca3Var;
        int i;
        ko7 ko7Var;
        int i2;
        try {
            if (xy2Var instanceof ca3) {
                ca3Var = (ca3) xy2Var;
                int i3 = ca3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ca3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ca3Var.c;
                    i = ca3Var.e;
                    wy2 wy2Var = null;
                    if (i != 0) {
                        e6f.b(obj);
                        ca3Var.a = this;
                        ko7Var = this.e;
                        ca3Var.b = ko7Var;
                        ca3Var.e = 1;
                        Object d = ko7Var.d(ca3Var);
                        sz2 sz2Var = sz2.a;
                        if (d == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ko7 ko7Var2 = ca3Var.b;
                        na3 na3Var = ca3Var.a;
                        e6f.b(obj);
                        ko7Var = ko7Var2;
                        this = na3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = z2e.b(this.c, new da3(this, wy2Var, (byte) 0));
                    }
                    ko7Var.f(null);
                    return vgc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            ko7Var.f(null);
            return vgc.a;
        } catch (Throwable th) {
            ko7Var.f(null);
            throw th;
        }
        ca3Var = new ca3(this, xy2Var);
        Object obj2 = ca3Var.c;
        i = ca3Var.e;
        wy2 wy2Var2 = null;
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
    public final Object f(xy2 xy2Var) {
        ea3 ea3Var;
        int i;
        int intValue;
        na3 na3Var;
        int i2;
        Throwable th;
        try {
            if (xy2Var instanceof ea3) {
                ea3Var = (ea3) xy2Var;
                int i3 = ea3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ea3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ea3Var.c;
                    i = ea3Var.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        e6f.b(obj);
                        rv5 c = c();
                        ea3Var.a = this;
                        ea3Var.e = 1;
                        obj = c.b(ea3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ea3Var.b;
                            na3Var = ea3Var.a;
                            try {
                                e6f.b(obj);
                                return vgc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                na3Var.h.J(new rb9(i2, th));
                                throw th;
                            }
                        }
                        this = ea3Var.a;
                        e6f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    ofa ofaVar = this.i;
                    ea3Var.a = this;
                    ea3Var.b = intValue;
                    ea3Var.e = 2;
                }
            }
            ofa ofaVar2 = this.i;
            ea3Var.a = this;
            ea3Var.b = intValue;
            ea3Var.e = 2;
        } catch (Throwable th3) {
            na3Var = this;
            i2 = intValue;
            th = th3;
            na3Var.h.J(new rb9(i2, th));
            throw th;
        }
        ea3Var = new ea3(this, xy2Var);
        Object obj2 = ea3Var.c;
        i = ea3Var.e;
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
        fa3 fa3Var;
        int i;
        sz2 sz2Var;
        na3 na3Var;
        o7b o7bVar;
        boolean z2;
        na3 na3Var2;
        y38 y38Var;
        if (wy2Var instanceof fa3) {
            fa3Var = (fa3) wy2Var;
            int i2 = fa3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fa3Var.f = i2 - TLObject.FLAG_31;
                Object obj = fa3Var.d;
                i = fa3Var.f;
                wy2 wy2Var2 = null;
                sz2Var = sz2.a;
                if (i != 0) {
                    e6f.b(obj);
                    o7b w = this.h.w();
                    if (w instanceof dgc) {
                        xob.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    rv5 c = c();
                    fa3Var.a = this;
                    fa3Var.b = w;
                    fa3Var.c = z;
                    fa3Var.f = 1;
                    Object b = c.b(fa3Var);
                    if (b != sz2Var) {
                        na3Var = this;
                        o7bVar = w;
                        obj = b;
                    }
                    return sz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        na3Var2 = fa3Var.a;
                        e6f.b(obj);
                        y38Var = (y38) obj;
                        o7b o7bVar2 = (o7b) y38Var.a;
                        if (((Boolean) y38Var.b).booleanValue()) {
                        }
                        return o7bVar2;
                    }
                    if (i != 3) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    na3Var2 = fa3Var.a;
                    e6f.b(obj);
                    y38Var = (y38) obj;
                    o7b o7bVar22 = (o7b) y38Var.a;
                    if (((Boolean) y38Var.b).booleanValue()) {
                        na3Var2.h.J(o7bVar22);
                    }
                    return o7bVar22;
                }
                z = fa3Var.c;
                o7bVar = fa3Var.b;
                na3Var = fa3Var.a;
                e6f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = o7bVar instanceof j83;
                int i3 = !z2 ? o7bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return o7bVar;
                }
                if (z) {
                    rv5 c2 = na3Var.c();
                    ha3 ha3Var = new ha3(na3Var, i3, wy2Var2, (byte) 0);
                    fa3Var.a = na3Var;
                    fa3Var.b = null;
                    fa3Var.f = 3;
                    obj = c2.e(ha3Var, fa3Var);
                    if (obj != sz2Var) {
                        na3Var2 = na3Var;
                        y38Var = (y38) obj;
                        o7b o7bVar222 = (o7b) y38Var.a;
                        if (((Boolean) y38Var.b).booleanValue()) {
                        }
                        return o7bVar222;
                    }
                } else {
                    rv5 c3 = na3Var.c();
                    ga3 ga3Var = new ga3(na3Var, null);
                    fa3Var.a = na3Var;
                    fa3Var.b = null;
                    fa3Var.f = 2;
                    obj = c3.c(ga3Var, fa3Var);
                    if (obj != sz2Var) {
                        na3Var2 = na3Var;
                        y38Var = (y38) obj;
                        o7b o7bVar2222 = (o7b) y38Var.a;
                        if (((Boolean) y38Var.b).booleanValue()) {
                        }
                        return o7bVar2222;
                    }
                }
                return sz2Var;
            }
        }
        fa3Var = new fa3(this, wy2Var);
        Object obj2 = fa3Var.d;
        i = fa3Var.f;
        wy2 wy2Var22 = null;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = o7bVar instanceof j83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return sz2Var;
    }

    @Override // n93
    public final op4 getData() {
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
        ia3 ia3Var;
        int i;
        ef9 ef9Var;
        wz2 wz2Var;
        na3 na3Var;
        boolean z2;
        ef9 ef9Var2;
        wz2 wz2Var2;
        Object c;
        cf9 cf9Var;
        ef9 ef9Var3;
        na3 na3Var2;
        int i2;
        Object obj;
        if (xy2Var instanceof ia3) {
            ia3Var = (ia3) xy2Var;
            int i3 = ia3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ia3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = ia3Var.h;
                i = ia3Var.r;
                byte b = 1;
                wy2 wy2Var = null;
                sz2 sz2Var = sz2.a;
                switch (i) {
                    case 0:
                        e6f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            rv5 c2 = c();
                            ia3Var.a = this;
                            ia3Var.e = z;
                            ia3Var.r = 3;
                            obj2 = c2.b(ia3Var);
                            break;
                        } else {
                            ia3Var.a = this;
                            ia3Var.e = z;
                            ia3Var.r = 1;
                            obj2 = ((hg4) this.j.getValue()).a(new w93(i4, wy2Var), ia3Var);
                            break;
                        }
                        return sz2Var;
                    case 1:
                        z = ia3Var.e;
                        this = (na3) ia3Var.a;
                        e6f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        rv5 c3 = this.c();
                        ia3Var.a = this;
                        ia3Var.b = obj2;
                        ia3Var.e = z;
                        ia3Var.f = hashCode;
                        ia3Var.r = 2;
                        Object b2 = c3.b(ia3Var);
                        if (b2 != sz2Var) {
                            na3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new j83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return sz2Var;
                    case 2:
                        i2 = ia3Var.f;
                        z = ia3Var.e;
                        obj = ia3Var.b;
                        na3Var2 = (na3) ia3Var.a;
                        try {
                            e6f.b(obj2);
                            return new j83(i2, ((Number) obj2).intValue(), obj);
                        } catch (wz2 e) {
                            e = e;
                            this = na3Var2;
                            ef9Var = new ef9();
                            e59 e59Var = this.b;
                            ia3Var.a = this;
                            ia3Var.b = e;
                            ia3Var.c = ef9Var;
                            ia3Var.d = ef9Var;
                            ia3Var.e = z;
                            ia3Var.r = 5;
                            Object invoke = ((vu4) e59Var.b).invoke(e);
                            if (invoke != sz2Var) {
                                wz2Var = e;
                                obj2 = invoke;
                                na3Var = this;
                                z2 = z;
                                ef9Var2 = ef9Var;
                                ef9Var2.a = obj2;
                                cf9 cf9Var2 = new cf9();
                                try {
                                    ja3 ja3Var = new ja3(ef9Var, na3Var, cf9Var2, (wy2) null);
                                    ia3Var.a = wz2Var;
                                    ia3Var.b = ef9Var;
                                    ia3Var.c = cf9Var2;
                                    ia3Var.d = null;
                                    ia3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != sz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    wz2Var2 = wz2Var;
                                    wse.a(wz2Var2, th);
                                    throw wz2Var2;
                                }
                            }
                            return sz2Var;
                        }
                    case 3:
                        z = ia3Var.e;
                        this = (na3) ia3Var.a;
                        e6f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        rv5 c4 = this.c();
                        ha3 ha3Var = new ha3(this, intValue, wy2Var, b);
                        ia3Var.a = this;
                        ia3Var.e = z;
                        ia3Var.r = 4;
                        obj2 = c4.e(ha3Var, ia3Var);
                        break;
                    case 4:
                        boolean z3 = ia3Var.e;
                        e6f.b(obj2);
                        return (j83) obj2;
                    case 5:
                        z2 = ia3Var.e;
                        ef9Var2 = ia3Var.d;
                        ef9Var = (ef9) ia3Var.c;
                        wz2Var = (wz2) ia3Var.b;
                        na3Var = (na3) ia3Var.a;
                        e6f.b(obj2);
                        ef9Var2.a = obj2;
                        cf9 cf9Var22 = new cf9();
                        ja3 ja3Var2 = new ja3(ef9Var, na3Var, cf9Var22, (wy2) null);
                        ia3Var.a = wz2Var;
                        ia3Var.b = ef9Var;
                        ia3Var.c = cf9Var22;
                        ia3Var.d = null;
                        ia3Var.r = 6;
                        if (z2) {
                            c = na3Var.c().c(new w83(ja3Var2, wy2Var, b), ia3Var);
                        } else {
                            na3Var.getClass();
                            c = ja3Var2.invoke(ia3Var);
                        }
                        if (c != sz2Var) {
                            cf9Var = cf9Var22;
                            ef9Var3 = ef9Var;
                            Object obj3 = ef9Var3.a;
                            return new j83(obj3 != null ? obj3.hashCode() : 0, cf9Var.a, obj3);
                        }
                        return sz2Var;
                    case 6:
                        cf9Var = (cf9) ia3Var.c;
                        ef9Var3 = (ef9) ia3Var.b;
                        wz2Var2 = (wz2) ia3Var.a;
                        try {
                            e6f.b(obj2);
                            Object obj32 = ef9Var3.a;
                            return new j83(obj32 != null ? obj32.hashCode() : 0, cf9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            wse.a(wz2Var2, th);
                            throw wz2Var2;
                        }
                    default:
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        ia3Var = new ia3(this, xy2Var);
        Object obj22 = ia3Var.h;
        i = ia3Var.r;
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
        la3 la3Var;
        int i;
        cf9 cf9Var;
        if (xy2Var instanceof la3) {
            la3Var = (la3) xy2Var;
            int i2 = la3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                la3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = la3Var.b;
                i = la3Var.d;
                if (i != 0) {
                    e6f.b(obj2);
                    cf9 cf9Var2 = new cf9();
                    hg4 hg4Var = (hg4) this.j.getValue();
                    ma3 ma3Var = new ma3(cf9Var2, this, obj, z, null);
                    la3Var.a = cf9Var2;
                    la3Var.d = 1;
                    Object b = hg4Var.b(ma3Var, la3Var);
                    sz2 sz2Var = sz2.a;
                    if (b == sz2Var) {
                        return sz2Var;
                    }
                    cf9Var = cf9Var2;
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cf9Var = la3Var.a;
                    e6f.b(obj2);
                }
                return new Integer(cf9Var.a);
            }
        }
        la3Var = new la3(this, xy2Var);
        Object obj22 = la3Var.b;
        i = la3Var.d;
        if (i != 0) {
        }
        return new Integer(cf9Var.a);
    }
}
