// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e4b implements on4, xt4, pn4 {
    public static final /* synthetic */ long e = ex.a.objectFieldOffset(e4b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public f4b[] a;
    public int b;
    public int c;
    public int d;

    public e4b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // xt4
    public final on4 D(int i, y01 y01Var) {
        return ((((i < 0 || i >= 2) && i != -2) || y01Var != y01.b) && !((i == 0 || i == -3) && y01Var == y01.a)) ? new li1(this, g34.a, i, y01Var, (byte) 1) : this;
    }

    public final void a(f4b f4bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            f4bVar.getClass();
            f4bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = zkd.a;
        }
        d(null, obj);
    }

    @Override // pn4
    public final Object c(Object obj, kx2 kx2Var) {
        b(obj);
        return edc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        f4b[] f4bVarArr;
        sy5 sy5Var;
        synchronized (this) {
            Unsafe unsafe = ex.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !xt5.a(objectVolatile, obj)) {
                return false;
            }
            if (xt5.a(objectVolatile, obj2)) {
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
            f4b[] f4bVarArr2 = this.a;
            while (true) {
                if (f4bVarArr2 != null) {
                    for (f4b f4bVar : f4bVarArr2) {
                        if (f4bVar != null) {
                            AtomicReference atomicReference = f4bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (sy5Var = rmd.b)) {
                                    sy5 sy5Var2 = rmd.a;
                                    if (obj3 != sy5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, sy5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((xa1) obj3).resumeWith(edc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, sy5Var)) {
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
                    f4bVarArr = this.a;
                }
                f4bVarArr2 = f4bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [f4b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [f4b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [f4b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [f4b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [f4b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [e4b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // on4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        d4b d4bVar;
        ?? r2;
        f4b f4bVar;
        AtomicReference atomicReference;
        e4b e4bVar;
        pn4 pn4Var2;
        ix5 ix5Var;
        Object obj;
        Object andSet;
        try {
            if (kx2Var instanceof d4b) {
                d4bVar = (d4b) kx2Var;
                int i = d4bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    d4bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = d4bVar.f;
                    gy2 gy2Var = gy2.a;
                    r2 = d4bVar.n;
                    if (r2 != 0) {
                        e2f.b(obj2);
                        synchronized (this) {
                            f4b[] f4bVarArr = this.a;
                            if (f4bVarArr == null) {
                                f4bVarArr = new f4b[2];
                                this.a = f4bVarArr;
                            } else if (this.b >= f4bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(f4bVarArr, f4bVarArr.length << 1);
                                this.a = (f4b[]) copyOf;
                                f4bVarArr = (f4b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                f4bVar = f4bVarArr[i2];
                                if (f4bVar == null) {
                                    f4bVar = new f4b();
                                    f4bVarArr[i2] = f4bVar;
                                }
                                i2++;
                                if (i2 >= f4bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = f4bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(rmd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = f4bVar;
                    } else if (r2 == 1) {
                        r2 = d4bVar.c;
                        pn4Var = d4bVar.b;
                        this = d4bVar.a;
                        try {
                            e2f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = d4bVar.e;
                        ix5Var = d4bVar.d;
                        f4b f4bVar2 = d4bVar.c;
                        pn4Var2 = d4bVar.b;
                        e4bVar = d4bVar.a;
                        e2f.b(obj2);
                        r2 = f4bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        sy5 sy5Var = rmd.a;
                        andSet = atomicReference2.getAndSet(sy5Var);
                        andSet.getClass();
                        if (andSet != rmd.b) {
                        }
                        if (e4bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = d4bVar.e;
                        ix5Var = d4bVar.d;
                        r2 = d4bVar.c;
                        pn4Var2 = d4bVar.b;
                        e4bVar = d4bVar.a;
                        e2f.b(obj2);
                        if (e4bVar != null) {
                            Object objectVolatile = ex.a.getObjectVolatile(e4bVar, e);
                            if (ix5Var != null && !ix5Var.isActive()) {
                                throw ix5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == zkd.a ? null : objectVolatile;
                            d4bVar.a = e4bVar;
                            d4bVar.b = pn4Var2;
                            d4bVar.c = r2;
                            d4bVar.d = ix5Var;
                            d4bVar.e = objectVolatile;
                            d4bVar.n = 2;
                            if (pn4Var2.c(obj3, d4bVar) != gy2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                sy5 sy5Var2 = rmd.a;
                                andSet = atomicReference22.getAndSet(sy5Var2);
                                andSet.getClass();
                                if (andSet != rmd.b) {
                                    d4bVar.a = e4bVar;
                                    d4bVar.b = pn4Var2;
                                    d4bVar.c = r2;
                                    d4bVar.d = ix5Var;
                                    d4bVar.e = obj;
                                    d4bVar.n = 3;
                                    edc edcVar = edc.a;
                                    xa1 xa1Var = new xa1(1, pue.a(d4bVar));
                                    xa1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(sy5Var2, xa1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != sy5Var2) {
                                            xa1Var.resumeWith(edcVar);
                                            break;
                                        }
                                    }
                                    Object q = xa1Var.q();
                                    if (q == gy2.a) {
                                    }
                                }
                                if (e4bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return gy2Var;
                        }
                    }
                    e4bVar = this;
                    pn4Var2 = pn4Var;
                    ix5Var = (ix5) d4bVar.getContext().get(sh5.c);
                    obj = null;
                    if (e4bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            e4bVar = this;
            pn4Var2 = pn4Var;
            ix5Var = (ix5) d4bVar.getContext().get(sh5.c);
            obj = null;
            if (e4bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        d4bVar = new d4b(this, kx2Var);
        Object obj22 = d4bVar.f;
        gy2 gy2Var2 = gy2.a;
        r2 = d4bVar.n;
    }
}
