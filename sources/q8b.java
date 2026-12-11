// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class q8b implements up4, ew4, vp4 {
    public static final /* synthetic */ long e = ay.a.objectFieldOffset(q8b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public r8b[] a;
    public int b;
    public int c;
    public int d;

    public q8b(Object obj) {
        this._state$volatile = obj;
    }

    @Override // ew4
    public final up4 C(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new sj1(this, e54.a, i, g21Var, (byte) 1) : this;
    }

    public final void a(r8b r8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            r8bVar.getClass();
            r8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = jpd.a;
        }
        d(null, obj);
    }

    @Override // vp4
    public final Object c(Object obj, dz2 dz2Var) {
        b(obj);
        return mhc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        r8b[] r8bVarArr;
        qv2 qv2Var;
        synchronized (this) {
            Unsafe unsafe = ay.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !fx5.a(objectVolatile, obj)) {
                return false;
            }
            if (fx5.a(objectVolatile, obj2)) {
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
            r8b[] r8bVarArr2 = this.a;
            while (true) {
                if (r8bVarArr2 != null) {
                    for (r8b r8bVar : r8bVarArr2) {
                        if (r8bVar != null) {
                            AtomicReference atomicReference = r8bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (qv2Var = brd.b)) {
                                    qv2 qv2Var2 = brd.a;
                                    if (obj3 != qv2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, qv2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((gc1) obj3).resumeWith(mhc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, qv2Var)) {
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
                    r8bVarArr = this.a;
                }
                r8bVarArr2 = r8bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [r8b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [r8b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [r8b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [r8b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [r8b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [q8b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // up4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        p8b p8bVar;
        ?? r2;
        r8b r8bVar;
        AtomicReference atomicReference;
        q8b q8bVar;
        vp4 vp4Var2;
        t06 t06Var;
        Object obj;
        Object andSet;
        try {
            if (dz2Var instanceof p8b) {
                p8bVar = (p8b) dz2Var;
                int i = p8bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    p8bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = p8bVar.f;
                    zz2 zz2Var = zz2.a;
                    r2 = p8bVar.n;
                    if (r2 != 0) {
                        w6f.b(obj2);
                        synchronized (this) {
                            r8b[] r8bVarArr = this.a;
                            if (r8bVarArr == null) {
                                r8bVarArr = new r8b[2];
                                this.a = r8bVarArr;
                            } else if (this.b >= r8bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(r8bVarArr, r8bVarArr.length << 1);
                                this.a = (r8b[]) copyOf;
                                r8bVarArr = (r8b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                r8bVar = r8bVarArr[i2];
                                if (r8bVar == null) {
                                    r8bVar = new r8b();
                                    r8bVarArr[i2] = r8bVar;
                                }
                                i2++;
                                if (i2 >= r8bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = r8bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(brd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = r8bVar;
                    } else if (r2 == 1) {
                        r2 = p8bVar.c;
                        vp4Var = p8bVar.b;
                        this = p8bVar.a;
                        try {
                            w6f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = p8bVar.e;
                        t06Var = p8bVar.d;
                        r8b r8bVar2 = p8bVar.c;
                        vp4Var2 = p8bVar.b;
                        q8bVar = p8bVar.a;
                        w6f.b(obj2);
                        r2 = r8bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        qv2 qv2Var = brd.a;
                        andSet = atomicReference2.getAndSet(qv2Var);
                        andSet.getClass();
                        if (andSet != brd.b) {
                        }
                        if (q8bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = p8bVar.e;
                        t06Var = p8bVar.d;
                        r2 = p8bVar.c;
                        vp4Var2 = p8bVar.b;
                        q8bVar = p8bVar.a;
                        w6f.b(obj2);
                        if (q8bVar != null) {
                            Object objectVolatile = ay.a.getObjectVolatile(q8bVar, e);
                            if (t06Var != null && !t06Var.isActive()) {
                                throw t06Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == jpd.a ? null : objectVolatile;
                            p8bVar.a = q8bVar;
                            p8bVar.b = vp4Var2;
                            p8bVar.c = r2;
                            p8bVar.d = t06Var;
                            p8bVar.e = objectVolatile;
                            p8bVar.n = 2;
                            if (vp4Var2.c(obj3, p8bVar) != zz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                qv2 qv2Var2 = brd.a;
                                andSet = atomicReference22.getAndSet(qv2Var2);
                                andSet.getClass();
                                if (andSet != brd.b) {
                                    p8bVar.a = q8bVar;
                                    p8bVar.b = vp4Var2;
                                    p8bVar.c = r2;
                                    p8bVar.d = t06Var;
                                    p8bVar.e = obj;
                                    p8bVar.n = 3;
                                    mhc mhcVar = mhc.a;
                                    gc1 gc1Var = new gc1(1, zye.a(p8bVar));
                                    gc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(qv2Var2, gc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != qv2Var2) {
                                            gc1Var.resumeWith(mhcVar);
                                            break;
                                        }
                                    }
                                    Object q = gc1Var.q();
                                    if (q == zz2.a) {
                                    }
                                }
                                if (q8bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return zz2Var;
                        }
                    }
                    q8bVar = this;
                    vp4Var2 = vp4Var;
                    t06Var = (t06) p8bVar.getContext().get(cl5.c);
                    obj = null;
                    if (q8bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            q8bVar = this;
            vp4Var2 = vp4Var;
            t06Var = (t06) p8bVar.getContext().get(cl5.c);
            obj = null;
            if (q8bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        p8bVar = new p8b(this, dz2Var);
        Object obj22 = p8bVar.f;
        zz2 zz2Var2 = zz2.a;
        r2 = p8bVar.n;
    }
}
