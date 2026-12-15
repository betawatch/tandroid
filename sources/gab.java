// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gab implements jq4, tw4, kq4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(gab.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public hab[] a;
    public int b;
    public int c;
    public int d;

    public gab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(hab habVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            habVar.getClass();
            habVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = lrd.a;
        }
        d(null, obj);
    }

    @Override // kq4
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return mjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        hab[] habVarArr;
        yk9 yk9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !dy5.a(objectVolatile, obj)) {
                return false;
            }
            if (dy5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) != 0) {
                this.d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.d = i3;
            hab[] habVarArr2 = this.a;
            while (true) {
                if (habVarArr2 != null) {
                    for (hab habVar : habVarArr2) {
                        if (habVar != null) {
                            AtomicReference atomicReference = habVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (yk9Var = dtd.b)) {
                                    yk9 yk9Var2 = dtd.a;
                                    if (obj3 != yk9Var2) {
                                        while (!atomicReference.compareAndSet(obj3, yk9Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jc1) obj3).resumeWith(mjc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, yk9Var)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.d;
                    if (i == i3) {
                        this.d = i3 + 1;
                        return true;
                    }
                    habVarArr = this.a;
                }
                habVarArr2 = habVarArr;
                i3 = i;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:
    
        if (r13.equals(r15) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012c, code lost:
    
        if (r9 == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (r15 != r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b2 A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f8 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [hab] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [hab] */
    /* JADX WARN: Type inference failed for: r2v16, types: [hab] */
    /* JADX WARN: Type inference failed for: r2v17, types: [hab] */
    /* JADX WARN: Type inference failed for: r2v19, types: [hab] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [gab] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // jq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(kq4 kq4Var, qz2 qz2Var) {
        fab fabVar;
        ?? r2;
        hab habVar;
        AtomicReference atomicReference;
        gab gabVar;
        kq4 kq4Var2;
        r16 r16Var;
        Object obj;
        Object andSet;
        try {
            if (qz2Var instanceof fab) {
                fabVar = (fab) qz2Var;
                int i = fabVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    fabVar.n = i - TLObject.FLAG_31;
                    Object obj2 = fabVar.f;
                    m03 m03Var = m03.a;
                    r2 = fabVar.n;
                    if (r2 != 0) {
                        a9f.b(obj2);
                        synchronized (this) {
                            hab[] habVarArr = this.a;
                            if (habVarArr == null) {
                                habVarArr = new hab[2];
                                this.a = habVarArr;
                            } else if (this.b >= habVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(habVarArr, habVarArr.length << 1);
                                this.a = (hab[]) copyOf;
                                habVarArr = (hab[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                habVar = habVarArr[i2];
                                if (habVar == null) {
                                    habVar = new hab();
                                    habVarArr[i2] = habVar;
                                }
                                i2++;
                                if (i2 >= habVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = habVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(dtd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = habVar;
                    } else if (r2 == 1) {
                        r2 = fabVar.c;
                        kq4Var = fabVar.b;
                        this = fabVar.a;
                        try {
                            a9f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = fabVar.e;
                        r16Var = fabVar.d;
                        hab habVar2 = fabVar.c;
                        kq4Var2 = fabVar.b;
                        gabVar = fabVar.a;
                        a9f.b(obj2);
                        r2 = habVar2;
                        AtomicReference atomicReference2 = r2.a;
                        yk9 yk9Var = dtd.a;
                        andSet = atomicReference2.getAndSet(yk9Var);
                        andSet.getClass();
                        if (andSet != dtd.b) {
                        }
                        if (gabVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = fabVar.e;
                        r16Var = fabVar.d;
                        r2 = fabVar.c;
                        kq4Var2 = fabVar.b;
                        gabVar = fabVar.a;
                        a9f.b(obj2);
                        if (gabVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(gabVar, e);
                            if (r16Var != null && !r16Var.isActive()) {
                                throw r16Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == lrd.a ? null : objectVolatile;
                            fabVar.a = gabVar;
                            fabVar.b = kq4Var2;
                            fabVar.c = r2;
                            fabVar.d = r16Var;
                            fabVar.e = objectVolatile;
                            fabVar.n = 2;
                            if (kq4Var2.c(obj3, fabVar) != m03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                yk9 yk9Var2 = dtd.a;
                                andSet = atomicReference22.getAndSet(yk9Var2);
                                andSet.getClass();
                                if (andSet != dtd.b) {
                                    fabVar.a = gabVar;
                                    fabVar.b = kq4Var2;
                                    fabVar.c = r2;
                                    fabVar.d = r16Var;
                                    fabVar.e = obj;
                                    fabVar.n = 3;
                                    mjc mjcVar = mjc.a;
                                    jc1 jc1Var = new jc1(1, d1f.a(fabVar));
                                    jc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(yk9Var2, jc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != yk9Var2) {
                                            jc1Var.resumeWith(mjcVar);
                                            break;
                                        }
                                    }
                                    Object q = jc1Var.q();
                                    if (q == m03.a) {
                                    }
                                }
                                if (gabVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return m03Var;
                        }
                    }
                    gabVar = this;
                    kq4Var2 = kq4Var;
                    r16Var = (r16) fabVar.getContext().get(zl5.c);
                    obj = null;
                    if (gabVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            gabVar = this;
            kq4Var2 = kq4Var;
            r16Var = (r16) fabVar.getContext().get(zl5.c);
            obj = null;
            if (gabVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        fabVar = new fab(this, qz2Var);
        Object obj22 = fabVar.f;
        m03 m03Var2 = m03.a;
        r2 = fabVar.n;
    }

    @Override // tw4
    public final jq4 m(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new vj1(this, u54.a, i, g21Var, (byte) 1) : this;
    }
}
