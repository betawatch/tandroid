// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uib implements bv4, w15, cv4 {
    public static final /* synthetic */ long e = cz.a.objectFieldOffset(uib.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public vib[] a;
    public int b;
    public int c;
    public int d;

    public uib(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(vib vibVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            vibVar.getClass();
            vibVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = imf.a;
        }
        d(null, obj);
    }

    @Override // cv4
    public final Object c(Object obj, o13 o13Var) {
        b(obj);
        return fce.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        vib[] vibVarArr;
        cy2 cy2Var;
        synchronized (this) {
            Unsafe unsafe = cz.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !g46.a(objectVolatile, obj)) {
                return false;
            }
            if (g46.a(objectVolatile, obj2)) {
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
            vib[] vibVarArr2 = this.a;
            while (true) {
                if (vibVarArr2 != null) {
                    for (vib vibVar : vibVarArr2) {
                        if (vibVar != null) {
                            AtomicReference atomicReference = vibVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (cy2Var = znf.b)) {
                                    cy2 cy2Var2 = znf.a;
                                    if (obj3 != cy2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, cy2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((sd1) obj3).resumeWith(fce.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, cy2Var)) {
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
                    vibVarArr = this.a;
                }
                vibVarArr2 = vibVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [vib] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [vib] */
    /* JADX WARN: Type inference failed for: r2v16, types: [vib] */
    /* JADX WARN: Type inference failed for: r2v17, types: [vib] */
    /* JADX WARN: Type inference failed for: r2v19, types: [vib] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [uib] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // bv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cv4 cv4Var, o13 o13Var) {
        tib tibVar;
        ?? r2;
        vib vibVar;
        AtomicReference atomicReference;
        uib uibVar;
        cv4 cv4Var2;
        x76 x76Var;
        Object obj;
        Object andSet;
        try {
            if (o13Var instanceof tib) {
                tibVar = (tib) o13Var;
                int i = tibVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    tibVar.n = i - TLObject.FLAG_31;
                    Object obj2 = tibVar.f;
                    k23 k23Var = k23.a;
                    r2 = tibVar.n;
                    if (r2 != 0) {
                        c4h.b(obj2);
                        synchronized (this) {
                            vib[] vibVarArr = this.a;
                            if (vibVarArr == null) {
                                vibVarArr = new vib[2];
                                this.a = vibVarArr;
                            } else if (this.b >= vibVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(vibVarArr, vibVarArr.length << 1);
                                this.a = (vib[]) copyOf;
                                vibVarArr = (vib[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                vibVar = vibVarArr[i2];
                                if (vibVar == null) {
                                    vibVar = new vib();
                                    vibVarArr[i2] = vibVar;
                                }
                                i2++;
                                if (i2 >= vibVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = vibVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(znf.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = vibVar;
                    } else if (r2 == 1) {
                        r2 = tibVar.c;
                        cv4Var = tibVar.b;
                        this = tibVar.a;
                        try {
                            c4h.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = tibVar.e;
                        x76Var = tibVar.d;
                        vib vibVar2 = tibVar.c;
                        cv4Var2 = tibVar.b;
                        uibVar = tibVar.a;
                        c4h.b(obj2);
                        r2 = vibVar2;
                        AtomicReference atomicReference2 = r2.a;
                        cy2 cy2Var = znf.a;
                        andSet = atomicReference2.getAndSet(cy2Var);
                        andSet.getClass();
                        if (andSet != znf.b) {
                        }
                        if (uibVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = tibVar.e;
                        x76Var = tibVar.d;
                        r2 = tibVar.c;
                        cv4Var2 = tibVar.b;
                        uibVar = tibVar.a;
                        c4h.b(obj2);
                        if (uibVar != null) {
                            Object objectVolatile = cz.a.getObjectVolatile(uibVar, e);
                            if (x76Var != null && !x76Var.isActive()) {
                                throw x76Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == imf.a ? null : objectVolatile;
                            tibVar.a = uibVar;
                            tibVar.b = cv4Var2;
                            tibVar.c = r2;
                            tibVar.d = x76Var;
                            tibVar.e = objectVolatile;
                            tibVar.n = 2;
                            if (cv4Var2.c(obj3, tibVar) != k23Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                cy2 cy2Var2 = znf.a;
                                andSet = atomicReference22.getAndSet(cy2Var2);
                                andSet.getClass();
                                if (andSet != znf.b) {
                                    tibVar.a = uibVar;
                                    tibVar.b = cv4Var2;
                                    tibVar.c = r2;
                                    tibVar.d = x76Var;
                                    tibVar.e = obj;
                                    tibVar.n = 3;
                                    fce fceVar = fce.a;
                                    sd1 sd1Var = new sd1(1, hwg.a(tibVar));
                                    sd1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(cy2Var2, sd1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != cy2Var2) {
                                            sd1Var.resumeWith(fceVar);
                                            break;
                                        }
                                    }
                                    Object q = sd1Var.q();
                                    if (q == k23.a) {
                                    }
                                }
                                if (uibVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return k23Var;
                        }
                    }
                    uibVar = this;
                    cv4Var2 = cv4Var;
                    x76Var = (x76) tibVar.getContext().get(vt7.b);
                    obj = null;
                    if (uibVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            uibVar = this;
            cv4Var2 = cv4Var;
            x76Var = (x76) tibVar.getContext().get(vt7.b);
            obj = null;
            if (uibVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        tibVar = new tib(this, o13Var);
        Object obj22 = tibVar.f;
        k23 k23Var2 = k23.a;
        r2 = tibVar.n;
    }

    @Override // w15
    public final bv4 n(int i, r31 r31Var) {
        return ((((i < 0 || i >= 2) && i != -2) || r31Var != r31.b) && !((i == 0 || i == -3) && r31Var == r31.a)) ? new hl1(this, o94.a, i, r31Var, (byte) 1) : this;
    }
}
