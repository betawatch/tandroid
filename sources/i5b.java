// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i5b implements mo4, uu4, no4 {
    public static final /* synthetic */ long e = dx.a.objectFieldOffset(i5b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public j5b[] a;
    public int b;
    public int c;
    public int d;

    public i5b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // uu4
    public final mo4 D(int i, j11 j11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || j11Var != j11.b) && !((i == 0 || i == -3) && j11Var == j11.a)) ? new xi1(this, d44.a, i, j11Var, (byte) 1) : this;
    }

    public final void a(j5b j5bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            j5bVar.getClass();
            j5bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = cmd.a;
        }
        d(null, obj);
    }

    @Override // no4
    public final Object c(Object obj, dy2 dy2Var) {
        b(obj);
        return jec.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        j5b[] j5bVarArr;
        yd3 yd3Var;
        synchronized (this) {
            Unsafe unsafe = dx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !vu5.a(objectVolatile, obj)) {
                return false;
            }
            if (vu5.a(objectVolatile, obj2)) {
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
            j5b[] j5bVarArr2 = this.a;
            while (true) {
                if (j5bVarArr2 != null) {
                    for (j5b j5bVar : j5bVarArr2) {
                        if (j5bVar != null) {
                            AtomicReference atomicReference = j5bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (yd3Var = vnd.b)) {
                                    yd3 yd3Var2 = vnd.a;
                                    if (obj3 != yd3Var2) {
                                        while (!atomicReference.compareAndSet(obj3, yd3Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jb1) obj3).resumeWith(jec.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, yd3Var)) {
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
                    j5bVarArr = this.a;
                }
                j5bVarArr2 = j5bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [j5b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [j5b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [j5b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [j5b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [j5b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [i5b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(no4 no4Var, dy2 dy2Var) {
        h5b h5bVar;
        ?? r2;
        j5b j5bVar;
        AtomicReference atomicReference;
        i5b i5bVar;
        no4 no4Var2;
        hy5 hy5Var;
        Object obj;
        Object andSet;
        try {
            if (dy2Var instanceof h5b) {
                h5bVar = (h5b) dy2Var;
                int i = h5bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    h5bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = h5bVar.f;
                    zy2 zy2Var = zy2.a;
                    r2 = h5bVar.n;
                    if (r2 != 0) {
                        l3f.b(obj2);
                        synchronized (this) {
                            j5b[] j5bVarArr = this.a;
                            if (j5bVarArr == null) {
                                j5bVarArr = new j5b[2];
                                this.a = j5bVarArr;
                            } else if (this.b >= j5bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(j5bVarArr, j5bVarArr.length << 1);
                                this.a = (j5b[]) copyOf;
                                j5bVarArr = (j5b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                j5bVar = j5bVarArr[i2];
                                if (j5bVar == null) {
                                    j5bVar = new j5b();
                                    j5bVarArr[i2] = j5bVar;
                                }
                                i2++;
                                if (i2 >= j5bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = j5bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(vnd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = j5bVar;
                    } else if (r2 == 1) {
                        r2 = h5bVar.c;
                        no4Var = h5bVar.b;
                        this = h5bVar.a;
                        try {
                            l3f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = h5bVar.e;
                        hy5Var = h5bVar.d;
                        j5b j5bVar2 = h5bVar.c;
                        no4Var2 = h5bVar.b;
                        i5bVar = h5bVar.a;
                        l3f.b(obj2);
                        r2 = j5bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        yd3 yd3Var = vnd.a;
                        andSet = atomicReference2.getAndSet(yd3Var);
                        andSet.getClass();
                        if (andSet != vnd.b) {
                        }
                        if (i5bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = h5bVar.e;
                        hy5Var = h5bVar.d;
                        r2 = h5bVar.c;
                        no4Var2 = h5bVar.b;
                        i5bVar = h5bVar.a;
                        l3f.b(obj2);
                        if (i5bVar != null) {
                            Object objectVolatile = dx.a.getObjectVolatile(i5bVar, e);
                            if (hy5Var != null && !hy5Var.isActive()) {
                                throw hy5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == cmd.a ? null : objectVolatile;
                            h5bVar.a = i5bVar;
                            h5bVar.b = no4Var2;
                            h5bVar.c = r2;
                            h5bVar.d = hy5Var;
                            h5bVar.e = objectVolatile;
                            h5bVar.n = 2;
                            if (no4Var2.c(obj3, h5bVar) != zy2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                yd3 yd3Var2 = vnd.a;
                                andSet = atomicReference22.getAndSet(yd3Var2);
                                andSet.getClass();
                                if (andSet != vnd.b) {
                                    h5bVar.a = i5bVar;
                                    h5bVar.b = no4Var2;
                                    h5bVar.c = r2;
                                    h5bVar.d = hy5Var;
                                    h5bVar.e = obj;
                                    h5bVar.n = 3;
                                    jec jecVar = jec.a;
                                    jb1 jb1Var = new jb1(1, sve.a(h5bVar));
                                    jb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(yd3Var2, jb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != yd3Var2) {
                                            jb1Var.resumeWith(jecVar);
                                            break;
                                        }
                                    }
                                    Object q = jb1Var.q();
                                    if (q == zy2.a) {
                                    }
                                }
                                if (i5bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return zy2Var;
                        }
                    }
                    i5bVar = this;
                    no4Var2 = no4Var;
                    hy5Var = (hy5) h5bVar.getContext().get(qi5.c);
                    obj = null;
                    if (i5bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            i5bVar = this;
            no4Var2 = no4Var;
            hy5Var = (hy5) h5bVar.getContext().get(qi5.c);
            obj = null;
            if (i5bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        h5bVar = new h5b(this, dy2Var);
        Object obj22 = h5bVar.f;
        zy2 zy2Var2 = zy2.a;
        r2 = h5bVar.n;
    }
}
