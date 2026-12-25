// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bjb implements gv4, b25, hv4 {
    public static final /* synthetic */ long e = ez.a.objectFieldOffset(bjb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public cjb[] a;
    public int b;
    public int c;
    public int d;

    public bjb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(cjb cjbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            cjbVar.getClass();
            cjbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = g3e.a;
        }
        d(null, obj);
    }

    @Override // hv4
    public final Object c(Object obj, v13 v13Var) {
        b(obj);
        return etc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        cjb[] cjbVarArr;
        a36 a36Var;
        synchronized (this) {
            Unsafe unsafe = ez.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !n46.a(objectVolatile, obj)) {
                return false;
            }
            if (n46.a(objectVolatile, obj2)) {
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
            cjb[] cjbVarArr2 = this.a;
            while (true) {
                if (cjbVarArr2 != null) {
                    for (cjb cjbVar : cjbVarArr2) {
                        if (cjbVar != null) {
                            AtomicReference atomicReference = cjbVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (a36Var = x4e.b)) {
                                    a36 a36Var2 = x4e.a;
                                    if (obj3 != a36Var2) {
                                        while (!atomicReference.compareAndSet(obj3, a36Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((xd1) obj3).resumeWith(etc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, a36Var)) {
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
                    cjbVarArr = this.a;
                }
                cjbVarArr2 = cjbVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [cjb] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [cjb] */
    /* JADX WARN: Type inference failed for: r2v16, types: [cjb] */
    /* JADX WARN: Type inference failed for: r2v17, types: [cjb] */
    /* JADX WARN: Type inference failed for: r2v19, types: [cjb] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [bjb] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // gv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hv4 hv4Var, v13 v13Var) {
        ajb ajbVar;
        ?? r2;
        cjb cjbVar;
        AtomicReference atomicReference;
        bjb bjbVar;
        hv4 hv4Var2;
        e86 e86Var;
        Object obj;
        Object andSet;
        try {
            if (v13Var instanceof ajb) {
                ajbVar = (ajb) v13Var;
                int i = ajbVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    ajbVar.n = i - TLObject.FLAG_31;
                    Object obj2 = ajbVar.f;
                    r23 r23Var = r23.a;
                    r2 = ajbVar.n;
                    if (r2 != 0) {
                        blf.b(obj2);
                        synchronized (this) {
                            cjb[] cjbVarArr = this.a;
                            if (cjbVarArr == null) {
                                cjbVarArr = new cjb[2];
                                this.a = cjbVarArr;
                            } else if (this.b >= cjbVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(cjbVarArr, cjbVarArr.length << 1);
                                this.a = (cjb[]) copyOf;
                                cjbVarArr = (cjb[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                cjbVar = cjbVarArr[i2];
                                if (cjbVar == null) {
                                    cjbVar = new cjb();
                                    cjbVarArr[i2] = cjbVar;
                                }
                                i2++;
                                if (i2 >= cjbVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = cjbVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(x4e.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = cjbVar;
                    } else if (r2 == 1) {
                        r2 = ajbVar.c;
                        hv4Var = ajbVar.b;
                        this = ajbVar.a;
                        try {
                            blf.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = ajbVar.e;
                        e86Var = ajbVar.d;
                        cjb cjbVar2 = ajbVar.c;
                        hv4Var2 = ajbVar.b;
                        bjbVar = ajbVar.a;
                        blf.b(obj2);
                        r2 = cjbVar2;
                        AtomicReference atomicReference2 = r2.a;
                        a36 a36Var = x4e.a;
                        andSet = atomicReference2.getAndSet(a36Var);
                        andSet.getClass();
                        if (andSet != x4e.b) {
                        }
                        if (bjbVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = ajbVar.e;
                        e86Var = ajbVar.d;
                        r2 = ajbVar.c;
                        hv4Var2 = ajbVar.b;
                        bjbVar = ajbVar.a;
                        blf.b(obj2);
                        if (bjbVar != null) {
                            Object objectVolatile = ez.a.getObjectVolatile(bjbVar, e);
                            if (e86Var != null && !e86Var.isActive()) {
                                throw e86Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == g3e.a ? null : objectVolatile;
                            ajbVar.a = bjbVar;
                            ajbVar.b = hv4Var2;
                            ajbVar.c = r2;
                            ajbVar.d = e86Var;
                            ajbVar.e = objectVolatile;
                            ajbVar.n = 2;
                            if (hv4Var2.c(obj3, ajbVar) != r23Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                a36 a36Var2 = x4e.a;
                                andSet = atomicReference22.getAndSet(a36Var2);
                                andSet.getClass();
                                if (andSet != x4e.b) {
                                    ajbVar.a = bjbVar;
                                    ajbVar.b = hv4Var2;
                                    ajbVar.c = r2;
                                    ajbVar.d = e86Var;
                                    ajbVar.e = obj;
                                    ajbVar.n = 3;
                                    etc etcVar = etc.a;
                                    xd1 xd1Var = new xd1(1, fdf.a(ajbVar));
                                    xd1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(a36Var2, xd1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != a36Var2) {
                                            xd1Var.resumeWith(etcVar);
                                            break;
                                        }
                                    }
                                    Object q = xd1Var.q();
                                    if (q == r23.a) {
                                    }
                                }
                                if (bjbVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return r23Var;
                        }
                    }
                    bjbVar = this;
                    hv4Var2 = hv4Var;
                    e86Var = (e86) ajbVar.getContext().get(zt7.b);
                    obj = null;
                    if (bjbVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            bjbVar = this;
            hv4Var2 = hv4Var;
            e86Var = (e86) ajbVar.getContext().get(zt7.b);
            obj = null;
            if (bjbVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        ajbVar = new ajb(this, v13Var);
        Object obj22 = ajbVar.f;
        r23 r23Var2 = r23.a;
        r2 = ajbVar.n;
    }

    @Override // b25
    public final gv4 l(int i, w31 w31Var) {
        return ((((i < 0 || i >= 2) && i != -2) || w31Var != w31.b) && !((i == 0 || i == -3) && w31Var == w31.a)) ? new ml1(this, t94.a, i, w31Var, (byte) 1) : this;
    }
}
