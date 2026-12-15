// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dab implements hq4, rw4, iq4 {
    public static final /* synthetic */ long e = cy.a.objectFieldOffset(dab.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public eab[] a;
    public int b;
    public int c;
    public int d;

    public dab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(eab eabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            eabVar.getClass();
            eabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = brd.a;
        }
        d(null, obj);
    }

    @Override // iq4
    public final Object c(Object obj, qz2 qz2Var) {
        b(obj);
        return fjc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        eab[] eabVarArr;
        vk9 vk9Var;
        synchronized (this) {
            Unsafe unsafe = cy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !by5.a(objectVolatile, obj)) {
                return false;
            }
            if (by5.a(objectVolatile, obj2)) {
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
            eab[] eabVarArr2 = this.a;
            while (true) {
                if (eabVarArr2 != null) {
                    for (eab eabVar : eabVarArr2) {
                        if (eabVar != null) {
                            AtomicReference atomicReference = eabVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (vk9Var = tsd.b)) {
                                    vk9 vk9Var2 = tsd.a;
                                    if (obj3 != vk9Var2) {
                                        while (!atomicReference.compareAndSet(obj3, vk9Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((jc1) obj3).resumeWith(fjc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, vk9Var)) {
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
                    eabVarArr = this.a;
                }
                eabVarArr2 = eabVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [eab] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [eab] */
    /* JADX WARN: Type inference failed for: r2v16, types: [eab] */
    /* JADX WARN: Type inference failed for: r2v17, types: [eab] */
    /* JADX WARN: Type inference failed for: r2v19, types: [eab] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [dab] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // hq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(iq4 iq4Var, qz2 qz2Var) {
        cab cabVar;
        ?? r2;
        eab eabVar;
        AtomicReference atomicReference;
        dab dabVar;
        iq4 iq4Var2;
        p16 p16Var;
        Object obj;
        Object andSet;
        try {
            if (qz2Var instanceof cab) {
                cabVar = (cab) qz2Var;
                int i = cabVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    cabVar.n = i - TLObject.FLAG_31;
                    Object obj2 = cabVar.f;
                    m03 m03Var = m03.a;
                    r2 = cabVar.n;
                    if (r2 != 0) {
                        q8f.b(obj2);
                        synchronized (this) {
                            eab[] eabVarArr = this.a;
                            if (eabVarArr == null) {
                                eabVarArr = new eab[2];
                                this.a = eabVarArr;
                            } else if (this.b >= eabVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(eabVarArr, eabVarArr.length << 1);
                                this.a = (eab[]) copyOf;
                                eabVarArr = (eab[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                eabVar = eabVarArr[i2];
                                if (eabVar == null) {
                                    eabVar = new eab();
                                    eabVarArr[i2] = eabVar;
                                }
                                i2++;
                                if (i2 >= eabVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = eabVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(tsd.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = eabVar;
                    } else if (r2 == 1) {
                        r2 = cabVar.c;
                        iq4Var = cabVar.b;
                        this = cabVar.a;
                        try {
                            q8f.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = cabVar.e;
                        p16Var = cabVar.d;
                        eab eabVar2 = cabVar.c;
                        iq4Var2 = cabVar.b;
                        dabVar = cabVar.a;
                        q8f.b(obj2);
                        r2 = eabVar2;
                        AtomicReference atomicReference2 = r2.a;
                        vk9 vk9Var = tsd.a;
                        andSet = atomicReference2.getAndSet(vk9Var);
                        andSet.getClass();
                        if (andSet != tsd.b) {
                        }
                        if (dabVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = cabVar.e;
                        p16Var = cabVar.d;
                        r2 = cabVar.c;
                        iq4Var2 = cabVar.b;
                        dabVar = cabVar.a;
                        q8f.b(obj2);
                        if (dabVar != null) {
                            Object objectVolatile = cy.a.getObjectVolatile(dabVar, e);
                            if (p16Var != null && !p16Var.isActive()) {
                                throw p16Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == brd.a ? null : objectVolatile;
                            cabVar.a = dabVar;
                            cabVar.b = iq4Var2;
                            cabVar.c = r2;
                            cabVar.d = p16Var;
                            cabVar.e = objectVolatile;
                            cabVar.n = 2;
                            if (iq4Var2.c(obj3, cabVar) != m03Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                vk9 vk9Var2 = tsd.a;
                                andSet = atomicReference22.getAndSet(vk9Var2);
                                andSet.getClass();
                                if (andSet != tsd.b) {
                                    cabVar.a = dabVar;
                                    cabVar.b = iq4Var2;
                                    cabVar.c = r2;
                                    cabVar.d = p16Var;
                                    cabVar.e = obj;
                                    cabVar.n = 3;
                                    fjc fjcVar = fjc.a;
                                    jc1 jc1Var = new jc1(1, t0f.a(cabVar));
                                    jc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(vk9Var2, jc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != vk9Var2) {
                                            jc1Var.resumeWith(fjcVar);
                                            break;
                                        }
                                    }
                                    Object q = jc1Var.q();
                                    if (q == m03.a) {
                                    }
                                }
                                if (dabVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return m03Var;
                        }
                    }
                    dabVar = this;
                    iq4Var2 = iq4Var;
                    p16Var = (p16) cabVar.getContext().get(xl5.c);
                    obj = null;
                    if (dabVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            dabVar = this;
            iq4Var2 = iq4Var;
            p16Var = (p16) cabVar.getContext().get(xl5.c);
            obj = null;
            if (dabVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        cabVar = new cab(this, qz2Var);
        Object obj22 = cabVar.f;
        m03 m03Var2 = m03.a;
        r2 = cabVar.n;
    }

    @Override // rw4
    public final hq4 m(int i, g21 g21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || g21Var != g21.b) && !((i == 0 || i == -3) && g21Var == g21.a)) ? new vj1(this, s54.a, i, g21Var, (byte) 1) : this;
    }
}
