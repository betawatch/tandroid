// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ccb implements jq4, bx4, kq4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(ccb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public dcb[] a;
    public int b;
    public int c;
    public int d;

    public ccb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(dcb dcbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            dcbVar.getClass();
            dcbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = hud.c;
        }
        d(null, obj);
    }

    @Override // kq4
    public final Object c(Object obj, nz2 nz2Var) {
        b(obj);
        return emc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        dcb[] dcbVarArr;
        kf3 kf3Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ry5.a(objectVolatile, obj)) {
                return false;
            }
            if (ry5.a(objectVolatile, obj2)) {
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
            dcb[] dcbVarArr2 = this.a;
            while (true) {
                if (dcbVarArr2 != null) {
                    for (dcb dcbVar : dcbVarArr2) {
                        if (dcbVar != null) {
                            AtomicReference atomicReference = dcbVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (kf3Var = lwd.b)) {
                                    kf3 kf3Var2 = lwd.a;
                                    if (obj3 != kf3Var2) {
                                        while (!atomicReference.compareAndSet(obj3, kf3Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((gc1) obj3).resumeWith(emc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, kf3Var)) {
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
                    dcbVarArr = this.a;
                }
                dcbVarArr2 = dcbVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [dcb] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [dcb] */
    /* JADX WARN: Type inference failed for: r2v16, types: [dcb] */
    /* JADX WARN: Type inference failed for: r2v17, types: [dcb] */
    /* JADX WARN: Type inference failed for: r2v19, types: [dcb] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [ccb] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // jq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        bcb bcbVar;
        ?? r2;
        dcb dcbVar;
        AtomicReference atomicReference;
        ccb ccbVar;
        kq4 kq4Var2;
        f26 f26Var;
        Object obj;
        Object andSet;
        try {
            if (nz2Var instanceof bcb) {
                bcbVar = (bcb) nz2Var;
                int i = bcbVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    bcbVar.n = i - TLObject.FLAG_31;
                    Object obj2 = bcbVar.f;
                    j03 j03Var = j03.a;
                    r2 = bcbVar.n;
                    if (r2 != 0) {
                        jcf.b(obj2);
                        synchronized (this) {
                            dcb[] dcbVarArr = this.a;
                            if (dcbVarArr == null) {
                                dcbVarArr = new dcb[2];
                                this.a = dcbVarArr;
                            } else if (this.b >= dcbVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(dcbVarArr, dcbVarArr.length << 1);
                                this.a = (dcb[]) copyOf;
                                dcbVarArr = (dcb[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                dcbVar = dcbVarArr[i2];
                                if (dcbVar == null) {
                                    dcbVar = new dcb();
                                    dcbVarArr[i2] = dcbVar;
                                }
                                i2++;
                                if (i2 >= dcbVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = dcbVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(lwd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = dcbVar;
                    } else if (r2 == 1) {
                        r2 = bcbVar.c;
                        kq4Var = bcbVar.b;
                        this = bcbVar.a;
                        try {
                            jcf.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = bcbVar.e;
                        f26Var = bcbVar.d;
                        dcb dcbVar2 = bcbVar.c;
                        kq4Var2 = bcbVar.b;
                        ccbVar = bcbVar.a;
                        jcf.b(obj2);
                        r2 = dcbVar2;
                        AtomicReference atomicReference2 = r2.a;
                        kf3 kf3Var = lwd.a;
                        andSet = atomicReference2.getAndSet(kf3Var);
                        andSet.getClass();
                        if (andSet != lwd.b) {
                        }
                        if (ccbVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = bcbVar.e;
                        f26Var = bcbVar.d;
                        r2 = bcbVar.c;
                        kq4Var2 = bcbVar.b;
                        ccbVar = bcbVar.a;
                        jcf.b(obj2);
                        if (ccbVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(ccbVar, e);
                            if (f26Var != null && !f26Var.isActive()) {
                                throw f26Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == hud.c ? null : objectVolatile;
                            bcbVar.a = ccbVar;
                            bcbVar.b = kq4Var2;
                            bcbVar.c = r2;
                            bcbVar.d = f26Var;
                            bcbVar.e = objectVolatile;
                            bcbVar.n = 2;
                            if (kq4Var2.c(obj3, bcbVar) != j03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                kf3 kf3Var2 = lwd.a;
                                andSet = atomicReference22.getAndSet(kf3Var2);
                                andSet.getClass();
                                if (andSet != lwd.b) {
                                    bcbVar.a = ccbVar;
                                    bcbVar.b = kq4Var2;
                                    bcbVar.c = r2;
                                    bcbVar.d = f26Var;
                                    bcbVar.e = obj;
                                    bcbVar.n = 3;
                                    emc emcVar = emc.a;
                                    gc1 gc1Var = new gc1(1, m4f.a(bcbVar));
                                    gc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(kf3Var2, gc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != kf3Var2) {
                                            gc1Var.resumeWith(emcVar);
                                            break;
                                        }
                                    }
                                    Object q = gc1Var.q();
                                    if (q == j03.a) {
                                    }
                                }
                                if (ccbVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return j03Var;
                        }
                    }
                    ccbVar = this;
                    kq4Var2 = kq4Var;
                    f26Var = (f26) bcbVar.getContext().get(nm5.c);
                    obj = null;
                    if (ccbVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            ccbVar = this;
            kq4Var2 = kq4Var;
            f26Var = (f26) bcbVar.getContext().get(nm5.c);
            obj = null;
            if (ccbVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        bcbVar = new bcb(this, nz2Var);
        Object obj22 = bcbVar.f;
        j03 j03Var2 = j03.a;
        r2 = bcbVar.n;
    }

    @Override // bx4
    public final jq4 q(int i, d21 d21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || d21Var != d21.b) && !((i == 0 || i == -3) && d21Var == d21.a)) ? new sj1(this, t54.a, i, d21Var, (byte) 1) : this;
    }
}
