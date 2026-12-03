// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b6b implements ep4, mv4, fp4 {
    public static final /* synthetic */ long e = qx.a.objectFieldOffset(b6b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public c6b[] a;
    public int b;
    public int c;
    public int d;

    public b6b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // mv4
    public final ep4 D(int i, v11 v11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || v11Var != v11.b) && !((i == 0 || i == -3) && v11Var == v11.a)) ? new kj1(this, x44.a, i, v11Var, (byte) 1) : this;
    }

    public final void a(c6b c6bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            c6bVar.getClass();
            c6bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = cnd.a;
        }
        d(null, obj);
    }

    @Override // fp4
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return ffc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        c6b[] c6bVarArr;
        hu5 hu5Var;
        synchronized (this) {
            Unsafe unsafe = qx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ov5.a(objectVolatile, obj)) {
                return false;
            }
            if (ov5.a(objectVolatile, obj2)) {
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
            c6b[] c6bVarArr2 = this.a;
            while (true) {
                if (c6bVarArr2 != null) {
                    for (c6b c6bVar : c6bVarArr2) {
                        if (c6bVar != null) {
                            AtomicReference atomicReference = c6bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (hu5Var = vod.b)) {
                                    hu5 hu5Var2 = vod.a;
                                    if (obj3 != hu5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, hu5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((vb1) obj3).resumeWith(ffc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, hu5Var)) {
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
                    c6bVarArr = this.a;
                }
                c6bVarArr2 = c6bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [c6b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [c6b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [c6b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [c6b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [c6b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [b6b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // ep4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fp4 fp4Var, wy2 wy2Var) {
        a6b a6bVar;
        ?? r2;
        c6b c6bVar;
        AtomicReference atomicReference;
        b6b b6bVar;
        fp4 fp4Var2;
        az5 az5Var;
        Object obj;
        Object andSet;
        try {
            if (wy2Var instanceof a6b) {
                a6bVar = (a6b) wy2Var;
                int i = a6bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    a6bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = a6bVar.f;
                    sz2 sz2Var = sz2.a;
                    r2 = a6bVar.n;
                    if (r2 != 0) {
                        j4f.b(obj2);
                        synchronized (this) {
                            c6b[] c6bVarArr = this.a;
                            if (c6bVarArr == null) {
                                c6bVarArr = new c6b[2];
                                this.a = c6bVarArr;
                            } else if (this.b >= c6bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(c6bVarArr, c6bVarArr.length << 1);
                                this.a = (c6b[]) copyOf;
                                c6bVarArr = (c6b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                c6bVar = c6bVarArr[i2];
                                if (c6bVar == null) {
                                    c6bVar = new c6b();
                                    c6bVarArr[i2] = c6bVar;
                                }
                                i2++;
                                if (i2 >= c6bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = c6bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(vod.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = c6bVar;
                    } else if (r2 == 1) {
                        r2 = a6bVar.c;
                        fp4Var = a6bVar.b;
                        this = a6bVar.a;
                        try {
                            j4f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = a6bVar.e;
                        az5Var = a6bVar.d;
                        c6b c6bVar2 = a6bVar.c;
                        fp4Var2 = a6bVar.b;
                        b6bVar = a6bVar.a;
                        j4f.b(obj2);
                        r2 = c6bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        hu5 hu5Var = vod.a;
                        andSet = atomicReference2.getAndSet(hu5Var);
                        andSet.getClass();
                        if (andSet != vod.b) {
                        }
                        if (b6bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = a6bVar.e;
                        az5Var = a6bVar.d;
                        r2 = a6bVar.c;
                        fp4Var2 = a6bVar.b;
                        b6bVar = a6bVar.a;
                        j4f.b(obj2);
                        if (b6bVar != null) {
                            Object objectVolatile = qx.a.getObjectVolatile(b6bVar, e);
                            if (az5Var != null && !az5Var.isActive()) {
                                throw az5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == cnd.a ? null : objectVolatile;
                            a6bVar.a = b6bVar;
                            a6bVar.b = fp4Var2;
                            a6bVar.c = r2;
                            a6bVar.d = az5Var;
                            a6bVar.e = objectVolatile;
                            a6bVar.n = 2;
                            if (fp4Var2.c(obj3, a6bVar) != sz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                hu5 hu5Var2 = vod.a;
                                andSet = atomicReference22.getAndSet(hu5Var2);
                                andSet.getClass();
                                if (andSet != vod.b) {
                                    a6bVar.a = b6bVar;
                                    a6bVar.b = fp4Var2;
                                    a6bVar.c = r2;
                                    a6bVar.d = az5Var;
                                    a6bVar.e = obj;
                                    a6bVar.n = 3;
                                    ffc ffcVar = ffc.a;
                                    vb1 vb1Var = new vb1(1, qwe.a(a6bVar));
                                    vb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(hu5Var2, vb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != hu5Var2) {
                                            vb1Var.resumeWith(ffcVar);
                                            break;
                                        }
                                    }
                                    Object q = vb1Var.q();
                                    if (q == sz2.a) {
                                    }
                                }
                                if (b6bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return sz2Var;
                        }
                    }
                    b6bVar = this;
                    fp4Var2 = fp4Var;
                    az5Var = (az5) a6bVar.getContext().get(jj5.c);
                    obj = null;
                    if (b6bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            b6bVar = this;
            fp4Var2 = fp4Var;
            az5Var = (az5) a6bVar.getContext().get(jj5.c);
            obj = null;
            if (b6bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        a6bVar = new a6b(this, wy2Var);
        Object obj22 = a6bVar.f;
        sz2 sz2Var2 = sz2.a;
        r2 = a6bVar.n;
    }
}
