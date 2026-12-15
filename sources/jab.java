// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jab implements kq4, ww4, lq4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(jab.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public kab[] a;
    public int b;
    public int c;
    public int d;

    public jab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(kab kabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            kabVar.getClass();
            kabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = prd.a;
        }
        d(null, obj);
    }

    @Override // lq4
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return qjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        kab[] kabVarArr;
        bl9 bl9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !gy5.a(objectVolatile, obj)) {
                return false;
            }
            if (gy5.a(objectVolatile, obj2)) {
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
            kab[] kabVarArr2 = this.a;
            while (true) {
                if (kabVarArr2 != null) {
                    for (kab kabVar : kabVarArr2) {
                        if (kabVar != null) {
                            AtomicReference atomicReference = kabVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (bl9Var = htd.b)) {
                                    bl9 bl9Var2 = htd.a;
                                    if (obj3 != bl9Var2) {
                                        while (!atomicReference.compareAndSet(obj3, bl9Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jc1) obj3).resumeWith(qjc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, bl9Var)) {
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
                    kabVarArr = this.a;
                }
                kabVarArr2 = kabVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [kab] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [kab] */
    /* JADX WARN: Type inference failed for: r2v16, types: [kab] */
    /* JADX WARN: Type inference failed for: r2v17, types: [kab] */
    /* JADX WARN: Type inference failed for: r2v19, types: [kab] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [jab] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        iab iabVar;
        ?? r2;
        kab kabVar;
        AtomicReference atomicReference;
        jab jabVar;
        lq4 lq4Var2;
        u16 u16Var;
        Object obj;
        Object andSet;
        try {
            if (qz2Var instanceof iab) {
                iabVar = (iab) qz2Var;
                int i = iabVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    iabVar.n = i - TLObject.FLAG_31;
                    Object obj2 = iabVar.f;
                    m03 m03Var = m03.a;
                    r2 = iabVar.n;
                    if (r2 != 0) {
                        e9f.b(obj2);
                        synchronized (this) {
                            kab[] kabVarArr = this.a;
                            if (kabVarArr == null) {
                                kabVarArr = new kab[2];
                                this.a = kabVarArr;
                            } else if (this.b >= kabVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(kabVarArr, kabVarArr.length << 1);
                                this.a = (kab[]) copyOf;
                                kabVarArr = (kab[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                kabVar = kabVarArr[i2];
                                if (kabVar == null) {
                                    kabVar = new kab();
                                    kabVarArr[i2] = kabVar;
                                }
                                i2++;
                                if (i2 >= kabVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = kabVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(htd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = kabVar;
                    } else if (r2 == 1) {
                        r2 = iabVar.c;
                        lq4Var = iabVar.b;
                        this = iabVar.a;
                        try {
                            e9f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = iabVar.e;
                        u16Var = iabVar.d;
                        kab kabVar2 = iabVar.c;
                        lq4Var2 = iabVar.b;
                        jabVar = iabVar.a;
                        e9f.b(obj2);
                        r2 = kabVar2;
                        AtomicReference atomicReference2 = r2.a;
                        bl9 bl9Var = htd.a;
                        andSet = atomicReference2.getAndSet(bl9Var);
                        andSet.getClass();
                        if (andSet != htd.b) {
                        }
                        if (jabVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = iabVar.e;
                        u16Var = iabVar.d;
                        r2 = iabVar.c;
                        lq4Var2 = iabVar.b;
                        jabVar = iabVar.a;
                        e9f.b(obj2);
                        if (jabVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(jabVar, e);
                            if (u16Var != null && !u16Var.isActive()) {
                                throw u16Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == prd.a ? null : objectVolatile;
                            iabVar.a = jabVar;
                            iabVar.b = lq4Var2;
                            iabVar.c = r2;
                            iabVar.d = u16Var;
                            iabVar.e = objectVolatile;
                            iabVar.n = 2;
                            if (lq4Var2.c(obj3, iabVar) != m03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                bl9 bl9Var2 = htd.a;
                                andSet = atomicReference22.getAndSet(bl9Var2);
                                andSet.getClass();
                                if (andSet != htd.b) {
                                    iabVar.a = jabVar;
                                    iabVar.b = lq4Var2;
                                    iabVar.c = r2;
                                    iabVar.d = u16Var;
                                    iabVar.e = obj;
                                    iabVar.n = 3;
                                    qjc qjcVar = qjc.a;
                                    jc1 jc1Var = new jc1(1, h1f.a(iabVar));
                                    jc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(bl9Var2, jc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != bl9Var2) {
                                            jc1Var.resumeWith(qjcVar);
                                            break;
                                        }
                                    }
                                    Object q = jc1Var.q();
                                    if (q == m03.a) {
                                    }
                                }
                                if (jabVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return m03Var;
                        }
                    }
                    jabVar = this;
                    lq4Var2 = lq4Var;
                    u16Var = (u16) iabVar.getContext().get(cm5.c);
                    obj = null;
                    if (jabVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            jabVar = this;
            lq4Var2 = lq4Var;
            u16Var = (u16) iabVar.getContext().get(cm5.c);
            obj = null;
            if (jabVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        iabVar = new iab(this, qz2Var);
        Object obj22 = iabVar.f;
        m03 m03Var2 = m03.a;
        r2 = iabVar.n;
    }

    @Override // ww4
    public final kq4 m(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new vj1(this, v54.a, i, g21Var, (byte) 1) : this;
    }
}
