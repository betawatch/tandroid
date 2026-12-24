// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class akb implements iv4, d25, jv4 {
    public static final /* synthetic */ long e = ez.a.objectFieldOffset(akb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public bkb[] a;
    public int b;
    public int c;
    public int d;

    public akb(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(bkb bkbVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            bkbVar.getClass();
            bkbVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = l4e.a;
        }
        d(null, obj);
    }

    @Override // jv4
    public final Object c(Object obj, x13 x13Var) {
        b(obj);
        return nuc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        bkb[] bkbVarArr;
        e36 e36Var;
        synchronized (this) {
            Unsafe unsafe = ez.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !q46.a(objectVolatile, obj)) {
                return false;
            }
            if (q46.a(objectVolatile, obj2)) {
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
            bkb[] bkbVarArr2 = this.a;
            while (true) {
                if (bkbVarArr2 != null) {
                    for (bkb bkbVar : bkbVarArr2) {
                        if (bkbVar != null) {
                            AtomicReference atomicReference = bkbVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (e36Var = d6e.b)) {
                                    e36 e36Var2 = d6e.a;
                                    if (obj3 != e36Var2) {
                                        while (!atomicReference.compareAndSet(obj3, e36Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((zd1) obj3).resumeWith(nuc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, e36Var)) {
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
                    bkbVarArr = this.a;
                }
                bkbVarArr2 = bkbVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [bkb] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [bkb] */
    /* JADX WARN: Type inference failed for: r2v16, types: [bkb] */
    /* JADX WARN: Type inference failed for: r2v17, types: [bkb] */
    /* JADX WARN: Type inference failed for: r2v19, types: [bkb] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [akb] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // iv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, x13 x13Var) {
        zjb zjbVar;
        ?? r2;
        bkb bkbVar;
        AtomicReference atomicReference;
        akb akbVar;
        jv4 jv4Var2;
        h86 h86Var;
        Object obj;
        Object andSet;
        try {
            if (x13Var instanceof zjb) {
                zjbVar = (zjb) x13Var;
                int i = zjbVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    zjbVar.n = i - TLObject.FLAG_31;
                    Object obj2 = zjbVar.f;
                    t23 t23Var = t23.a;
                    r2 = zjbVar.n;
                    if (r2 != 0) {
                        jmf.b(obj2);
                        synchronized (this) {
                            bkb[] bkbVarArr = this.a;
                            if (bkbVarArr == null) {
                                bkbVarArr = new bkb[2];
                                this.a = bkbVarArr;
                            } else if (this.b >= bkbVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(bkbVarArr, bkbVarArr.length << 1);
                                this.a = (bkb[]) copyOf;
                                bkbVarArr = (bkb[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                bkbVar = bkbVarArr[i2];
                                if (bkbVar == null) {
                                    bkbVar = new bkb();
                                    bkbVarArr[i2] = bkbVar;
                                }
                                i2++;
                                if (i2 >= bkbVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = bkbVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(d6e.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = bkbVar;
                    } else if (r2 == 1) {
                        r2 = zjbVar.c;
                        jv4Var = zjbVar.b;
                        this = zjbVar.a;
                        try {
                            jmf.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = zjbVar.e;
                        h86Var = zjbVar.d;
                        bkb bkbVar2 = zjbVar.c;
                        jv4Var2 = zjbVar.b;
                        akbVar = zjbVar.a;
                        jmf.b(obj2);
                        r2 = bkbVar2;
                        AtomicReference atomicReference2 = r2.a;
                        e36 e36Var = d6e.a;
                        andSet = atomicReference2.getAndSet(e36Var);
                        andSet.getClass();
                        if (andSet != d6e.b) {
                        }
                        if (akbVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = zjbVar.e;
                        h86Var = zjbVar.d;
                        r2 = zjbVar.c;
                        jv4Var2 = zjbVar.b;
                        akbVar = zjbVar.a;
                        jmf.b(obj2);
                        if (akbVar != null) {
                            Object objectVolatile = ez.a.getObjectVolatile(akbVar, e);
                            if (h86Var != null && !h86Var.isActive()) {
                                throw h86Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == l4e.a ? null : objectVolatile;
                            zjbVar.a = akbVar;
                            zjbVar.b = jv4Var2;
                            zjbVar.c = r2;
                            zjbVar.d = h86Var;
                            zjbVar.e = objectVolatile;
                            zjbVar.n = 2;
                            if (jv4Var2.c(obj3, zjbVar) != t23Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                e36 e36Var2 = d6e.a;
                                andSet = atomicReference22.getAndSet(e36Var2);
                                andSet.getClass();
                                if (andSet != d6e.b) {
                                    zjbVar.a = akbVar;
                                    zjbVar.b = jv4Var2;
                                    zjbVar.c = r2;
                                    zjbVar.d = h86Var;
                                    zjbVar.e = obj;
                                    zjbVar.n = 3;
                                    nuc nucVar = nuc.a;
                                    zd1 zd1Var = new zd1(1, jef.a(zjbVar));
                                    zd1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(e36Var2, zd1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != e36Var2) {
                                            zd1Var.resumeWith(nucVar);
                                            break;
                                        }
                                    }
                                    Object q = zd1Var.q();
                                    if (q == t23.a) {
                                    }
                                }
                                if (akbVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return t23Var;
                        }
                    }
                    akbVar = this;
                    jv4Var2 = jv4Var;
                    h86Var = (h86) zjbVar.getContext().get(nu7.b);
                    obj = null;
                    if (akbVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            akbVar = this;
            jv4Var2 = jv4Var;
            h86Var = (h86) zjbVar.getContext().get(nu7.b);
            obj = null;
            if (akbVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        zjbVar = new zjb(this, x13Var);
        Object obj22 = zjbVar.f;
        t23 t23Var2 = t23.a;
        r2 = zjbVar.n;
    }

    @Override // d25
    public final iv4 l(int i, y31 y31Var) {
        return ((((i < 0 || i >= 2) && i != -2) || y31Var != y31.b) && !((i == 0 || i == -3) && y31Var == y31.a)) ? new ol1(this, v94.a, i, y31Var, (byte) 1) : this;
    }
}
