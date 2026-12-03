// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class c6b implements gp4, ov4, hp4 {
    public static final /* synthetic */ long e = rx.a.objectFieldOffset(c6b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public d6b[] a;
    public int b;
    public int c;
    public int d;

    public c6b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // ov4
    public final gp4 D(int i, w11 w11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || w11Var != w11.b) && !((i == 0 || i == -3) && w11Var == w11.a)) ? new lj1(this, y44.a, i, w11Var, (byte) 1) : this;
    }

    public final void a(d6b d6bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            d6bVar.getClass();
            d6bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = cnd.a;
        }
        d(null, obj);
    }

    @Override // hp4
    public final Object c(Object obj, xy2 xy2Var) {
        b(obj);
        return gfc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        d6b[] d6bVarArr;
        ju5 ju5Var;
        synchronized (this) {
            Unsafe unsafe = rx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !qv5.a(objectVolatile, obj)) {
                return false;
            }
            if (qv5.a(objectVolatile, obj2)) {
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
            d6b[] d6bVarArr2 = this.a;
            while (true) {
                if (d6bVarArr2 != null) {
                    for (d6b d6bVar : d6bVarArr2) {
                        if (d6bVar != null) {
                            AtomicReference atomicReference = d6bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (ju5Var = vod.b)) {
                                    ju5 ju5Var2 = vod.a;
                                    if (obj3 != ju5Var2) {
                                        while (!atomicReference.compareAndSet(obj3, ju5Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((wb1) obj3).resumeWith(gfc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, ju5Var)) {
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
                    d6bVarArr = this.a;
                }
                d6bVarArr2 = d6bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [d6b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [d6b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [d6b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [d6b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [d6b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [c6b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        b6b b6bVar;
        ?? r2;
        d6b d6bVar;
        AtomicReference atomicReference;
        c6b c6bVar;
        hp4 hp4Var2;
        cz5 cz5Var;
        Object obj;
        Object andSet;
        try {
            if (xy2Var instanceof b6b) {
                b6bVar = (b6b) xy2Var;
                int i = b6bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    b6bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = b6bVar.f;
                    tz2 tz2Var = tz2.a;
                    r2 = b6bVar.n;
                    if (r2 != 0) {
                        j4f.b(obj2);
                        synchronized (this) {
                            d6b[] d6bVarArr = this.a;
                            if (d6bVarArr == null) {
                                d6bVarArr = new d6b[2];
                                this.a = d6bVarArr;
                            } else if (this.b >= d6bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(d6bVarArr, d6bVarArr.length << 1);
                                this.a = (d6b[]) copyOf;
                                d6bVarArr = (d6b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                d6bVar = d6bVarArr[i2];
                                if (d6bVar == null) {
                                    d6bVar = new d6b();
                                    d6bVarArr[i2] = d6bVar;
                                }
                                i2++;
                                if (i2 >= d6bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = d6bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(vod.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = d6bVar;
                    } else if (r2 == 1) {
                        r2 = b6bVar.c;
                        hp4Var = b6bVar.b;
                        this = b6bVar.a;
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
                        obj = b6bVar.e;
                        cz5Var = b6bVar.d;
                        d6b d6bVar2 = b6bVar.c;
                        hp4Var2 = b6bVar.b;
                        c6bVar = b6bVar.a;
                        j4f.b(obj2);
                        r2 = d6bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        ju5 ju5Var = vod.a;
                        andSet = atomicReference2.getAndSet(ju5Var);
                        andSet.getClass();
                        if (andSet != vod.b) {
                        }
                        if (c6bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = b6bVar.e;
                        cz5Var = b6bVar.d;
                        r2 = b6bVar.c;
                        hp4Var2 = b6bVar.b;
                        c6bVar = b6bVar.a;
                        j4f.b(obj2);
                        if (c6bVar != null) {
                            Object objectVolatile = rx.a.getObjectVolatile(c6bVar, e);
                            if (cz5Var != null && !cz5Var.isActive()) {
                                throw cz5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == cnd.a ? null : objectVolatile;
                            b6bVar.a = c6bVar;
                            b6bVar.b = hp4Var2;
                            b6bVar.c = r2;
                            b6bVar.d = cz5Var;
                            b6bVar.e = objectVolatile;
                            b6bVar.n = 2;
                            if (hp4Var2.c(obj3, b6bVar) != tz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                ju5 ju5Var2 = vod.a;
                                andSet = atomicReference22.getAndSet(ju5Var2);
                                andSet.getClass();
                                if (andSet != vod.b) {
                                    b6bVar.a = c6bVar;
                                    b6bVar.b = hp4Var2;
                                    b6bVar.c = r2;
                                    b6bVar.d = cz5Var;
                                    b6bVar.e = obj;
                                    b6bVar.n = 3;
                                    gfc gfcVar = gfc.a;
                                    wb1 wb1Var = new wb1(1, qwe.a(b6bVar));
                                    wb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(ju5Var2, wb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != ju5Var2) {
                                            wb1Var.resumeWith(gfcVar);
                                            break;
                                        }
                                    }
                                    Object q = wb1Var.q();
                                    if (q == tz2.a) {
                                    }
                                }
                                if (c6bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return tz2Var;
                        }
                    }
                    c6bVar = this;
                    hp4Var2 = hp4Var;
                    cz5Var = (cz5) b6bVar.getContext().get(lj5.c);
                    obj = null;
                    if (c6bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            c6bVar = this;
            hp4Var2 = hp4Var;
            cz5Var = (cz5) b6bVar.getContext().get(lj5.c);
            obj = null;
            if (c6bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        b6bVar = new b6b(this, xy2Var);
        Object obj22 = b6bVar.f;
        tz2 tz2Var2 = tz2.a;
        r2 = b6bVar.n;
    }
}
