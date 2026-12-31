// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k3b implements to4, iv4, uo4 {
    public static final /* synthetic */ long e = jy.a.objectFieldOffset(k3b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public l3b[] a;
    public int b;
    public int c;
    public int d;

    public k3b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // iv4
    public final to4 A(int i, f21 f21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || f21Var != f21.b) && !((i == 0 || i == -3) && f21Var == f21.a)) ? new hj1(this, c44.a, i, f21Var, (byte) 1) : this;
    }

    public final void a(l3b l3bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            l3bVar.getClass();
            l3bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = opg.a;
        }
        d(null, obj);
    }

    @Override // uo4
    public final Object c(Object obj, hx2 hx2Var) {
        b(obj);
        return fgf.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        l3b[] l3bVarArr;
        xt2 xt2Var;
        synchronized (this) {
            Unsafe unsafe = jy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !lv5.a(objectVolatile, obj)) {
                return false;
            }
            if (lv5.a(objectVolatile, obj2)) {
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
            l3b[] l3bVarArr2 = this.a;
            while (true) {
                if (l3bVarArr2 != null) {
                    for (l3b l3bVar : l3bVarArr2) {
                        if (l3bVar != null) {
                            AtomicReference atomicReference = l3bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (xt2Var = frg.b)) {
                                    xt2 xt2Var2 = frg.a;
                                    if (obj3 != xt2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, xt2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((xb1) obj3).resumeWith(fgf.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, xt2Var)) {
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
                    l3bVarArr = this.a;
                }
                l3bVarArr2 = l3bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [l3b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [l3b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [l3b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [l3b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [l3b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [k3b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // to4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        j3b j3bVar;
        ?? r2;
        l3b l3bVar;
        AtomicReference atomicReference;
        k3b k3bVar;
        uo4 uo4Var2;
        xy5 xy5Var;
        Object obj;
        Object andSet;
        try {
            if (hx2Var instanceof j3b) {
                j3bVar = (j3b) hx2Var;
                int i = j3bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    j3bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = j3bVar.f;
                    dy2 dy2Var = dy2.a;
                    r2 = j3bVar.n;
                    if (r2 != 0) {
                        x7i.b(obj2);
                        synchronized (this) {
                            l3b[] l3bVarArr = this.a;
                            if (l3bVarArr == null) {
                                l3bVarArr = new l3b[2];
                                this.a = l3bVarArr;
                            } else if (this.b >= l3bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(l3bVarArr, l3bVarArr.length << 1);
                                this.a = (l3b[]) copyOf;
                                l3bVarArr = (l3b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                l3bVar = l3bVarArr[i2];
                                if (l3bVar == null) {
                                    l3bVar = new l3b();
                                    l3bVarArr[i2] = l3bVar;
                                }
                                i2++;
                                if (i2 >= l3bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = l3bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(frg.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = l3bVar;
                    } else if (r2 == 1) {
                        r2 = j3bVar.c;
                        uo4Var = j3bVar.b;
                        this = j3bVar.a;
                        try {
                            x7i.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = j3bVar.e;
                        xy5Var = j3bVar.d;
                        l3b l3bVar2 = j3bVar.c;
                        uo4Var2 = j3bVar.b;
                        k3bVar = j3bVar.a;
                        x7i.b(obj2);
                        r2 = l3bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        xt2 xt2Var = frg.a;
                        andSet = atomicReference2.getAndSet(xt2Var);
                        andSet.getClass();
                        if (andSet != frg.b) {
                        }
                        if (k3bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = j3bVar.e;
                        xy5Var = j3bVar.d;
                        r2 = j3bVar.c;
                        uo4Var2 = j3bVar.b;
                        k3bVar = j3bVar.a;
                        x7i.b(obj2);
                        if (k3bVar != null) {
                            Object objectVolatile = jy.a.getObjectVolatile(k3bVar, e);
                            if (xy5Var != null && !xy5Var.isActive()) {
                                throw xy5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == opg.a ? null : objectVolatile;
                            j3bVar.a = k3bVar;
                            j3bVar.b = uo4Var2;
                            j3bVar.c = r2;
                            j3bVar.d = xy5Var;
                            j3bVar.e = objectVolatile;
                            j3bVar.n = 2;
                            if (uo4Var2.c(obj3, j3bVar) != dy2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                xt2 xt2Var2 = frg.a;
                                andSet = atomicReference22.getAndSet(xt2Var2);
                                andSet.getClass();
                                if (andSet != frg.b) {
                                    j3bVar.a = k3bVar;
                                    j3bVar.b = uo4Var2;
                                    j3bVar.c = r2;
                                    j3bVar.d = xy5Var;
                                    j3bVar.e = obj;
                                    j3bVar.n = 3;
                                    fgf fgfVar = fgf.a;
                                    xb1 xb1Var = new xb1(1, c1i.a(j3bVar));
                                    xb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(xt2Var2, xb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != xt2Var2) {
                                            xb1Var.resumeWith(fgfVar);
                                            break;
                                        }
                                    }
                                    Object q = xb1Var.q();
                                    if (q == dy2.a) {
                                    }
                                }
                                if (k3bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return dy2Var;
                        }
                    }
                    k3bVar = this;
                    uo4Var2 = uo4Var;
                    xy5Var = (xy5) j3bVar.getContext().get(fk7.c);
                    obj = null;
                    if (k3bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            k3bVar = this;
            uo4Var2 = uo4Var;
            xy5Var = (xy5) j3bVar.getContext().get(fk7.c);
            obj = null;
            if (k3bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        j3bVar = new j3b(this, hx2Var);
        Object obj22 = j3bVar.f;
        dy2 dy2Var2 = dy2.a;
        r2 = j3bVar.n;
    }
}
