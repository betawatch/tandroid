// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q7b implements op4, wv4, pp4 {
    public static final /* synthetic */ long e = rx.a.objectFieldOffset(q7b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public r7b[] a;
    public int b;
    public int c;
    public int d;

    public q7b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // wv4
    public final op4 D(int i, w11 w11Var) {
        return ((((i < 0 || i >= 2) && i != -2) || w11Var != w11.b) && !((i == 0 || i == -3) && w11Var == w11.a)) ? new kj1(this, y44.a, i, w11Var, (byte) 1) : this;
    }

    public final void a(r7b r7bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            r7bVar.getClass();
            r7bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = sod.a;
        }
        d(null, obj);
    }

    @Override // pp4
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return vgc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        r7b[] r7bVarArr;
        ct8 ct8Var;
        synchronized (this) {
            Unsafe unsafe = rx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !yv5.a(objectVolatile, obj)) {
                return false;
            }
            if (yv5.a(objectVolatile, obj2)) {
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
            r7b[] r7bVarArr2 = this.a;
            while (true) {
                if (r7bVarArr2 != null) {
                    for (r7b r7bVar : r7bVarArr2) {
                        if (r7bVar != null) {
                            AtomicReference atomicReference = r7bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (ct8Var = lqd.b)) {
                                    ct8 ct8Var2 = lqd.a;
                                    if (obj3 != ct8Var2) {
                                        while (!atomicReference.compareAndSet(obj3, ct8Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((wb1) obj3).resumeWith(vgc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, ct8Var)) {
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
                    r7bVarArr = this.a;
                }
                r7bVarArr2 = r7bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [r7b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [r7b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [r7b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [r7b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [r7b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [q7b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // op4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        p7b p7bVar;
        ?? r2;
        r7b r7bVar;
        AtomicReference atomicReference;
        q7b q7bVar;
        pp4 pp4Var2;
        mz5 mz5Var;
        Object obj;
        Object andSet;
        try {
            if (wy2Var instanceof p7b) {
                p7bVar = (p7b) wy2Var;
                int i = p7bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    p7bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = p7bVar.f;
                    sz2 sz2Var = sz2.a;
                    r2 = p7bVar.n;
                    if (r2 != 0) {
                        e6f.b(obj2);
                        synchronized (this) {
                            r7b[] r7bVarArr = this.a;
                            if (r7bVarArr == null) {
                                r7bVarArr = new r7b[2];
                                this.a = r7bVarArr;
                            } else if (this.b >= r7bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(r7bVarArr, r7bVarArr.length << 1);
                                this.a = (r7b[]) copyOf;
                                r7bVarArr = (r7b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                r7bVar = r7bVarArr[i2];
                                if (r7bVar == null) {
                                    r7bVar = new r7b();
                                    r7bVarArr[i2] = r7bVar;
                                }
                                i2++;
                                if (i2 >= r7bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = r7bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(lqd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = r7bVar;
                    } else if (r2 == 1) {
                        r2 = p7bVar.c;
                        pp4Var = p7bVar.b;
                        this = p7bVar.a;
                        try {
                            e6f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = p7bVar.e;
                        mz5Var = p7bVar.d;
                        r7b r7bVar2 = p7bVar.c;
                        pp4Var2 = p7bVar.b;
                        q7bVar = p7bVar.a;
                        e6f.b(obj2);
                        r2 = r7bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        ct8 ct8Var = lqd.a;
                        andSet = atomicReference2.getAndSet(ct8Var);
                        andSet.getClass();
                        if (andSet != lqd.b) {
                        }
                        if (q7bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = p7bVar.e;
                        mz5Var = p7bVar.d;
                        r2 = p7bVar.c;
                        pp4Var2 = p7bVar.b;
                        q7bVar = p7bVar.a;
                        e6f.b(obj2);
                        if (q7bVar != null) {
                            Object objectVolatile = rx.a.getObjectVolatile(q7bVar, e);
                            if (mz5Var != null && !mz5Var.isActive()) {
                                throw mz5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == sod.a ? null : objectVolatile;
                            p7bVar.a = q7bVar;
                            p7bVar.b = pp4Var2;
                            p7bVar.c = r2;
                            p7bVar.d = mz5Var;
                            p7bVar.e = objectVolatile;
                            p7bVar.n = 2;
                            if (pp4Var2.c(obj3, p7bVar) != sz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                ct8 ct8Var2 = lqd.a;
                                andSet = atomicReference22.getAndSet(ct8Var2);
                                andSet.getClass();
                                if (andSet != lqd.b) {
                                    p7bVar.a = q7bVar;
                                    p7bVar.b = pp4Var2;
                                    p7bVar.c = r2;
                                    p7bVar.d = mz5Var;
                                    p7bVar.e = obj;
                                    p7bVar.n = 3;
                                    vgc vgcVar = vgc.a;
                                    wb1 wb1Var = new wb1(1, hye.a(p7bVar));
                                    wb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(ct8Var2, wb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != ct8Var2) {
                                            wb1Var.resumeWith(vgcVar);
                                            break;
                                        }
                                    }
                                    Object q = wb1Var.q();
                                    if (q == sz2.a) {
                                    }
                                }
                                if (q7bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return sz2Var;
                        }
                    }
                    q7bVar = this;
                    pp4Var2 = pp4Var;
                    mz5Var = (mz5) p7bVar.getContext().get(tj5.c);
                    obj = null;
                    if (q7bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            q7bVar = this;
            pp4Var2 = pp4Var;
            mz5Var = (mz5) p7bVar.getContext().get(tj5.c);
            obj = null;
            if (q7bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        p7bVar = new p7b(this, wy2Var);
        Object obj22 = p7bVar.f;
        sz2 sz2Var2 = sz2.a;
        r2 = p7bVar.n;
    }
}
