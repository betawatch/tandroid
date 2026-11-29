// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e3b implements pn4, xt4, qn4 {
    public static final /* synthetic */ long e = fy.a.objectFieldOffset(e3b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public f3b[] a;
    public int b;
    public int c;
    public int d;

    public e3b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // xt4
    public final pn4 D(int i, x11 x11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || x11Var != x11.b) && !((i == 0 || i == -3) && x11Var == x11.a)) ? new jj1(this, z34.a, i, x11Var, (byte) 1) : this;
    }

    public final void a(f3b f3bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            f3bVar.getClass();
            f3bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = djd.c;
        }
        d(null, obj);
    }

    @Override // qn4
    public final Object c(Object obj, fy2 fy2Var) {
        b(obj);
        return icc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        f3b[] f3bVarArr;
        ky5 ky5Var;
        synchronized (this) {
            Unsafe unsafe = fy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !pt5.a(objectVolatile, obj)) {
                return false;
            }
            if (pt5.a(objectVolatile, obj2)) {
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
            f3b[] f3bVarArr2 = this.a;
            while (true) {
                if (f3bVarArr2 != null) {
                    for (f3b f3bVar : f3bVarArr2) {
                        if (f3bVar != null) {
                            AtomicReference atomicReference = f3bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (ky5Var = gld.b)) {
                                    ky5 ky5Var2 = gld.a;
                                    if (obj3 != ky5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, ky5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((xb1) obj3).resumeWith(icc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, ky5Var)) {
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
                    f3bVarArr = this.a;
                }
                f3bVarArr2 = f3bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [f3b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [f3b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [f3b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [f3b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [f3b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [e3b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        d3b d3bVar;
        ?? r2;
        f3b f3bVar;
        AtomicReference atomicReference;
        e3b e3bVar;
        qn4 qn4Var2;
        ax5 ax5Var;
        Object obj;
        Object andSet;
        try {
            if (fy2Var instanceof d3b) {
                d3bVar = (d3b) fy2Var;
                int i = d3bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    d3bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = d3bVar.f;
                    bz2 bz2Var = bz2.a;
                    r2 = d3bVar.n;
                    if (r2 != 0) {
                        w0f.b(obj2);
                        synchronized (this) {
                            f3b[] f3bVarArr = this.a;
                            if (f3bVarArr == null) {
                                f3bVarArr = new f3b[2];
                                this.a = f3bVarArr;
                            } else if (this.b >= f3bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(f3bVarArr, f3bVarArr.length << 1);
                                this.a = (f3b[]) copyOf;
                                f3bVarArr = (f3b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                f3bVar = f3bVarArr[i2];
                                if (f3bVar == null) {
                                    f3bVar = new f3b();
                                    f3bVarArr[i2] = f3bVar;
                                }
                                i2++;
                                if (i2 >= f3bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = f3bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(gld.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = f3bVar;
                    } else if (r2 == 1) {
                        r2 = d3bVar.c;
                        qn4Var = d3bVar.b;
                        this = d3bVar.a;
                        try {
                            w0f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = d3bVar.e;
                        ax5Var = d3bVar.d;
                        f3b f3bVar2 = d3bVar.c;
                        qn4Var2 = d3bVar.b;
                        e3bVar = d3bVar.a;
                        w0f.b(obj2);
                        r2 = f3bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        ky5 ky5Var = gld.a;
                        andSet = atomicReference2.getAndSet(ky5Var);
                        andSet.getClass();
                        if (andSet != gld.b) {
                        }
                        if (e3bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = d3bVar.e;
                        ax5Var = d3bVar.d;
                        r2 = d3bVar.c;
                        qn4Var2 = d3bVar.b;
                        e3bVar = d3bVar.a;
                        w0f.b(obj2);
                        if (e3bVar != null) {
                            Object objectVolatile = fy.a.getObjectVolatile(e3bVar, e);
                            if (ax5Var != null && !ax5Var.isActive()) {
                                throw ax5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == djd.c ? null : objectVolatile;
                            d3bVar.a = e3bVar;
                            d3bVar.b = qn4Var2;
                            d3bVar.c = r2;
                            d3bVar.d = ax5Var;
                            d3bVar.e = objectVolatile;
                            d3bVar.n = 2;
                            if (qn4Var2.c(obj3, d3bVar) != bz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                ky5 ky5Var2 = gld.a;
                                andSet = atomicReference22.getAndSet(ky5Var2);
                                andSet.getClass();
                                if (andSet != gld.b) {
                                    d3bVar.a = e3bVar;
                                    d3bVar.b = qn4Var2;
                                    d3bVar.c = r2;
                                    d3bVar.d = ax5Var;
                                    d3bVar.e = obj;
                                    d3bVar.n = 3;
                                    icc iccVar = icc.a;
                                    xb1 xb1Var = new xb1(1, hte.a(d3bVar));
                                    xb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(ky5Var2, xb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != ky5Var2) {
                                            xb1Var.resumeWith(iccVar);
                                            break;
                                        }
                                    }
                                    Object q = xb1Var.q();
                                    if (q == bz2.a) {
                                    }
                                }
                                if (e3bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return bz2Var;
                        }
                    }
                    e3bVar = this;
                    qn4Var2 = qn4Var;
                    ax5Var = (ax5) d3bVar.getContext().get(jh5.c);
                    obj = null;
                    if (e3bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            e3bVar = this;
            qn4Var2 = qn4Var;
            ax5Var = (ax5) d3bVar.getContext().get(jh5.c);
            obj = null;
            if (e3bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        d3bVar = new d3b(this, fy2Var);
        Object obj22 = d3bVar.f;
        bz2 bz2Var2 = bz2.a;
        r2 = d3bVar.n;
    }
}
