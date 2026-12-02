// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class j5b implements lo4, tu4, mo4 {
    public static final /* synthetic */ long e = dx.a.objectFieldOffset(j5b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public k5b[] a;
    public int b;
    public int c;
    public int d;

    public j5b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // tu4
    public final lo4 D(int i, j11 j11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || j11Var != j11.b) && !((i == 0 || i == -3) && j11Var == j11.a)) ? new xi1(this, c44.a, i, j11Var, (byte) 1) : this;
    }

    public final void a(k5b k5bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            k5bVar.getClass();
            k5bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = dmd.a;
        }
        d(null, obj);
    }

    @Override // mo4
    public final Object c(Object obj, dy2 dy2Var) {
        b(obj);
        return lec.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        k5b[] k5bVarArr;
        yd3 yd3Var;
        synchronized (this) {
            Unsafe unsafe = dx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !uu5.a(objectVolatile, obj)) {
                return false;
            }
            if (uu5.a(objectVolatile, obj2)) {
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
            k5b[] k5bVarArr2 = this.a;
            while (true) {
                if (k5bVarArr2 != null) {
                    for (k5b k5bVar : k5bVarArr2) {
                        if (k5bVar != null) {
                            AtomicReference atomicReference = k5bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (yd3Var = wnd.b)) {
                                    yd3 yd3Var2 = wnd.a;
                                    if (obj3 != yd3Var2) {
                                        while (!atomicReference.compareAndSet(obj3, yd3Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jb1) obj3).resumeWith(lec.a);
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
                    k5bVarArr = this.a;
                }
                k5bVarArr2 = k5bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [k5b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [k5b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [k5b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [k5b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [k5b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [j5b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // lo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(mo4 mo4Var, dy2 dy2Var) {
        i5b i5bVar;
        ?? r2;
        k5b k5bVar;
        AtomicReference atomicReference;
        j5b j5bVar;
        mo4 mo4Var2;
        gy5 gy5Var;
        Object obj;
        Object andSet;
        try {
            if (dy2Var instanceof i5b) {
                i5bVar = (i5b) dy2Var;
                int i = i5bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    i5bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = i5bVar.f;
                    zy2 zy2Var = zy2.a;
                    r2 = i5bVar.n;
                    if (r2 != 0) {
                        m3f.b(obj2);
                        synchronized (this) {
                            k5b[] k5bVarArr = this.a;
                            if (k5bVarArr == null) {
                                k5bVarArr = new k5b[2];
                                this.a = k5bVarArr;
                            } else if (this.b >= k5bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(k5bVarArr, k5bVarArr.length << 1);
                                this.a = (k5b[]) copyOf;
                                k5bVarArr = (k5b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                k5bVar = k5bVarArr[i2];
                                if (k5bVar == null) {
                                    k5bVar = new k5b();
                                    k5bVarArr[i2] = k5bVar;
                                }
                                i2++;
                                if (i2 >= k5bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = k5bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(wnd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = k5bVar;
                    } else if (r2 == 1) {
                        r2 = i5bVar.c;
                        mo4Var = i5bVar.b;
                        this = i5bVar.a;
                        try {
                            m3f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = i5bVar.e;
                        gy5Var = i5bVar.d;
                        k5b k5bVar2 = i5bVar.c;
                        mo4Var2 = i5bVar.b;
                        j5bVar = i5bVar.a;
                        m3f.b(obj2);
                        r2 = k5bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        yd3 yd3Var = wnd.a;
                        andSet = atomicReference2.getAndSet(yd3Var);
                        andSet.getClass();
                        if (andSet != wnd.b) {
                        }
                        if (j5bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = i5bVar.e;
                        gy5Var = i5bVar.d;
                        r2 = i5bVar.c;
                        mo4Var2 = i5bVar.b;
                        j5bVar = i5bVar.a;
                        m3f.b(obj2);
                        if (j5bVar != null) {
                            Object objectVolatile = dx.a.getObjectVolatile(j5bVar, e);
                            if (gy5Var != null && !gy5Var.isActive()) {
                                throw gy5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == dmd.a ? null : objectVolatile;
                            i5bVar.a = j5bVar;
                            i5bVar.b = mo4Var2;
                            i5bVar.c = r2;
                            i5bVar.d = gy5Var;
                            i5bVar.e = objectVolatile;
                            i5bVar.n = 2;
                            if (mo4Var2.c(obj3, i5bVar) != zy2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                yd3 yd3Var2 = wnd.a;
                                andSet = atomicReference22.getAndSet(yd3Var2);
                                andSet.getClass();
                                if (andSet != wnd.b) {
                                    i5bVar.a = j5bVar;
                                    i5bVar.b = mo4Var2;
                                    i5bVar.c = r2;
                                    i5bVar.d = gy5Var;
                                    i5bVar.e = obj;
                                    i5bVar.n = 3;
                                    lec lecVar = lec.a;
                                    jb1 jb1Var = new jb1(1, tve.a(i5bVar));
                                    jb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(yd3Var2, jb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != yd3Var2) {
                                            jb1Var.resumeWith(lecVar);
                                            break;
                                        }
                                    }
                                    Object q = jb1Var.q();
                                    if (q == zy2.a) {
                                    }
                                }
                                if (j5bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return zy2Var;
                        }
                    }
                    j5bVar = this;
                    mo4Var2 = mo4Var;
                    gy5Var = (gy5) i5bVar.getContext().get(pi5.c);
                    obj = null;
                    if (j5bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            j5bVar = this;
            mo4Var2 = mo4Var;
            gy5Var = (gy5) i5bVar.getContext().get(pi5.c);
            obj = null;
            if (j5bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        i5bVar = new i5b(this, dy2Var);
        Object obj22 = i5bVar.f;
        zy2 zy2Var2 = zy2.a;
        r2 = i5bVar.n;
    }
}
