// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hab implements kq4, uw4, lq4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(hab.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public iab[] a;
    public int b;
    public int c;
    public int d;

    public hab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(iab iabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            iabVar.getClass();
            iabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = nrd.a;
        }
        d(null, obj);
    }

    @Override // lq4
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return ojc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        iab[] iabVarArr;
        zk9 zk9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !ey5.a(objectVolatile, obj)) {
                return false;
            }
            if (ey5.a(objectVolatile, obj2)) {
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
            iab[] iabVarArr2 = this.a;
            while (true) {
                if (iabVarArr2 != null) {
                    for (iab iabVar : iabVarArr2) {
                        if (iabVar != null) {
                            AtomicReference atomicReference = iabVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (zk9Var = ftd.b)) {
                                    zk9 zk9Var2 = ftd.a;
                                    if (obj3 != zk9Var2) {
                                        while (!atomicReference.compareAndSet(obj3, zk9Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jc1) obj3).resumeWith(ojc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, zk9Var)) {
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
                    iabVarArr = this.a;
                }
                iabVarArr2 = iabVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [iab] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [iab] */
    /* JADX WARN: Type inference failed for: r2v16, types: [iab] */
    /* JADX WARN: Type inference failed for: r2v17, types: [iab] */
    /* JADX WARN: Type inference failed for: r2v19, types: [iab] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [hab] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        gab gabVar;
        ?? r2;
        iab iabVar;
        AtomicReference atomicReference;
        hab habVar;
        lq4 lq4Var2;
        s16 s16Var;
        Object obj;
        Object andSet;
        try {
            if (qz2Var instanceof gab) {
                gabVar = (gab) qz2Var;
                int i = gabVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    gabVar.n = i - TLObject.FLAG_31;
                    Object obj2 = gabVar.f;
                    m03 m03Var = m03.a;
                    r2 = gabVar.n;
                    if (r2 != 0) {
                        c9f.b(obj2);
                        synchronized (this) {
                            iab[] iabVarArr = this.a;
                            if (iabVarArr == null) {
                                iabVarArr = new iab[2];
                                this.a = iabVarArr;
                            } else if (this.b >= iabVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(iabVarArr, iabVarArr.length << 1);
                                this.a = (iab[]) copyOf;
                                iabVarArr = (iab[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                iabVar = iabVarArr[i2];
                                if (iabVar == null) {
                                    iabVar = new iab();
                                    iabVarArr[i2] = iabVar;
                                }
                                i2++;
                                if (i2 >= iabVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = iabVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(ftd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = iabVar;
                    } else if (r2 == 1) {
                        r2 = gabVar.c;
                        lq4Var = gabVar.b;
                        this = gabVar.a;
                        try {
                            c9f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = gabVar.e;
                        s16Var = gabVar.d;
                        iab iabVar2 = gabVar.c;
                        lq4Var2 = gabVar.b;
                        habVar = gabVar.a;
                        c9f.b(obj2);
                        r2 = iabVar2;
                        AtomicReference atomicReference2 = r2.a;
                        zk9 zk9Var = ftd.a;
                        andSet = atomicReference2.getAndSet(zk9Var);
                        andSet.getClass();
                        if (andSet != ftd.b) {
                        }
                        if (habVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = gabVar.e;
                        s16Var = gabVar.d;
                        r2 = gabVar.c;
                        lq4Var2 = gabVar.b;
                        habVar = gabVar.a;
                        c9f.b(obj2);
                        if (habVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(habVar, e);
                            if (s16Var != null && !s16Var.isActive()) {
                                throw s16Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == nrd.a ? null : objectVolatile;
                            gabVar.a = habVar;
                            gabVar.b = lq4Var2;
                            gabVar.c = r2;
                            gabVar.d = s16Var;
                            gabVar.e = objectVolatile;
                            gabVar.n = 2;
                            if (lq4Var2.c(obj3, gabVar) != m03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                zk9 zk9Var2 = ftd.a;
                                andSet = atomicReference22.getAndSet(zk9Var2);
                                andSet.getClass();
                                if (andSet != ftd.b) {
                                    gabVar.a = habVar;
                                    gabVar.b = lq4Var2;
                                    gabVar.c = r2;
                                    gabVar.d = s16Var;
                                    gabVar.e = obj;
                                    gabVar.n = 3;
                                    ojc ojcVar = ojc.a;
                                    jc1 jc1Var = new jc1(1, f1f.a(gabVar));
                                    jc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(zk9Var2, jc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != zk9Var2) {
                                            jc1Var.resumeWith(ojcVar);
                                            break;
                                        }
                                    }
                                    Object q = jc1Var.q();
                                    if (q == m03.a) {
                                    }
                                }
                                if (habVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return m03Var;
                        }
                    }
                    habVar = this;
                    lq4Var2 = lq4Var;
                    s16Var = (s16) gabVar.getContext().get(am5.c);
                    obj = null;
                    if (habVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            habVar = this;
            lq4Var2 = lq4Var;
            s16Var = (s16) gabVar.getContext().get(am5.c);
            obj = null;
            if (habVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        gabVar = new gab(this, qz2Var);
        Object obj22 = gabVar.f;
        m03 m03Var2 = m03.a;
        r2 = gabVar.n;
    }

    @Override // uw4
    public final kq4 m(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new vj1(this, v54.a, i, g21Var, (byte) 1) : this;
    }
}
