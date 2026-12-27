// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tjb implements cv4, x15, dv4 {
    public static final /* synthetic */ long e = cz.a.objectFieldOffset(tjb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public ujb[] a;
    public int b;
    public int c;
    public int d;

    public tjb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(ujb ujbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            ujbVar.getClass();
            ujbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = wnf.a;
        }
        d(null, obj);
    }

    @Override // dv4
    public final Object c(Object obj, p13 p13Var) {
        b(obj);
        return rde.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        ujb[] ujbVarArr;
        dy2 dy2Var;
        synchronized (this) {
            Unsafe unsafe = cz.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !i46.a(objectVolatile, obj)) {
                return false;
            }
            if (i46.a(objectVolatile, obj2)) {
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
            ujb[] ujbVarArr2 = this.a;
            while (true) {
                if (ujbVarArr2 != null) {
                    for (ujb ujbVar : ujbVarArr2) {
                        if (ujbVar != null) {
                            AtomicReference atomicReference = ujbVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (dy2Var = npf.b)) {
                                    dy2 dy2Var2 = npf.a;
                                    if (obj3 != dy2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, dy2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((td1) obj3).resumeWith(rde.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, dy2Var)) {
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
                    ujbVarArr = this.a;
                }
                ujbVarArr2 = ujbVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [ujb] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [ujb] */
    /* JADX WARN: Type inference failed for: r2v16, types: [ujb] */
    /* JADX WARN: Type inference failed for: r2v17, types: [ujb] */
    /* JADX WARN: Type inference failed for: r2v19, types: [ujb] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [tjb] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dv4 dv4Var, p13 p13Var) {
        sjb sjbVar;
        ?? r2;
        ujb ujbVar;
        AtomicReference atomicReference;
        tjb tjbVar;
        dv4 dv4Var2;
        z76 z76Var;
        Object obj;
        Object andSet;
        try {
            if (p13Var instanceof sjb) {
                sjbVar = (sjb) p13Var;
                int i = sjbVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    sjbVar.n = i - TLObject.FLAG_31;
                    Object obj2 = sjbVar.f;
                    l23 l23Var = l23.a;
                    r2 = sjbVar.n;
                    if (r2 != 0) {
                        q5h.b(obj2);
                        synchronized (this) {
                            ujb[] ujbVarArr = this.a;
                            if (ujbVarArr == null) {
                                ujbVarArr = new ujb[2];
                                this.a = ujbVarArr;
                            } else if (this.b >= ujbVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(ujbVarArr, ujbVarArr.length << 1);
                                this.a = (ujb[]) copyOf;
                                ujbVarArr = (ujb[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                ujbVar = ujbVarArr[i2];
                                if (ujbVar == null) {
                                    ujbVar = new ujb();
                                    ujbVarArr[i2] = ujbVar;
                                }
                                i2++;
                                if (i2 >= ujbVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = ujbVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(npf.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = ujbVar;
                    } else if (r2 == 1) {
                        r2 = sjbVar.c;
                        dv4Var = sjbVar.b;
                        this = sjbVar.a;
                        try {
                            q5h.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = sjbVar.e;
                        z76Var = sjbVar.d;
                        ujb ujbVar2 = sjbVar.c;
                        dv4Var2 = sjbVar.b;
                        tjbVar = sjbVar.a;
                        q5h.b(obj2);
                        r2 = ujbVar2;
                        AtomicReference atomicReference2 = r2.a;
                        dy2 dy2Var = npf.a;
                        andSet = atomicReference2.getAndSet(dy2Var);
                        andSet.getClass();
                        if (andSet != npf.b) {
                        }
                        if (tjbVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = sjbVar.e;
                        z76Var = sjbVar.d;
                        r2 = sjbVar.c;
                        dv4Var2 = sjbVar.b;
                        tjbVar = sjbVar.a;
                        q5h.b(obj2);
                        if (tjbVar != null) {
                            Object objectVolatile = cz.a.getObjectVolatile(tjbVar, e);
                            if (z76Var != null && !z76Var.isActive()) {
                                throw z76Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == wnf.a ? null : objectVolatile;
                            sjbVar.a = tjbVar;
                            sjbVar.b = dv4Var2;
                            sjbVar.c = r2;
                            sjbVar.d = z76Var;
                            sjbVar.e = objectVolatile;
                            sjbVar.n = 2;
                            if (dv4Var2.c(obj3, sjbVar) != l23Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                dy2 dy2Var2 = npf.a;
                                andSet = atomicReference22.getAndSet(dy2Var2);
                                andSet.getClass();
                                if (andSet != npf.b) {
                                    sjbVar.a = tjbVar;
                                    sjbVar.b = dv4Var2;
                                    sjbVar.c = r2;
                                    sjbVar.d = z76Var;
                                    sjbVar.e = obj;
                                    sjbVar.n = 3;
                                    rde rdeVar = rde.a;
                                    td1 td1Var = new td1(1, uxg.a(sjbVar));
                                    td1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(dy2Var2, td1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != dy2Var2) {
                                            td1Var.resumeWith(rdeVar);
                                            break;
                                        }
                                    }
                                    Object q = td1Var.q();
                                    if (q == l23.a) {
                                    }
                                }
                                if (tjbVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return l23Var;
                        }
                    }
                    tjbVar = this;
                    dv4Var2 = dv4Var;
                    z76Var = (z76) sjbVar.getContext().get(ju7.b);
                    obj = null;
                    if (tjbVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            tjbVar = this;
            dv4Var2 = dv4Var;
            z76Var = (z76) sjbVar.getContext().get(ju7.b);
            obj = null;
            if (tjbVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        sjbVar = new sjb(this, p13Var);
        Object obj22 = sjbVar.f;
        l23 l23Var2 = l23.a;
        r2 = sjbVar.n;
    }

    @Override // x15
    public final cv4 n(int i, s31 s31Var) {
        return ((((i < 0 || i >= 2) && i != -2) || s31Var != s31.b) && !((i == 0 || i == -3) && s31Var == s31.a)) ? new il1(this, p94.a, i, s31Var, (byte) 1) : this;
    }
}
