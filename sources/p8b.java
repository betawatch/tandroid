// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p8b implements er4, xx4, fr4 {
    public static final /* synthetic */ long e = ny.a.objectFieldOffset(p8b.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public q8b[] a;
    public int b;
    public int c;
    public int d;

    public p8b(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(q8b q8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            q8bVar.getClass();
            q8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = feg.a;
        }
        d(null, obj);
    }

    @Override // fr4
    public final Object c(Object obj, uy2 uy2Var) {
        b(obj);
        return j4f.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        q8b[] q8bVarArr;
        lv2 lv2Var;
        synchronized (this) {
            Unsafe unsafe = ny.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !uy5.a(objectVolatile, obj)) {
                return false;
            }
            if (uy5.a(objectVolatile, obj2)) {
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
            q8b[] q8bVarArr2 = this.a;
            while (true) {
                if (q8bVarArr2 != null) {
                    for (q8b q8bVar : q8bVarArr2) {
                        if (q8bVar != null) {
                            AtomicReference atomicReference = q8bVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (lv2Var = ufg.b)) {
                                    lv2 lv2Var2 = ufg.a;
                                    if (obj3 != lv2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, lv2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((lc1) obj3).resumeWith(j4f.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, lv2Var)) {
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
                    q8bVarArr = this.a;
                }
                q8bVarArr2 = q8bVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [q8b] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [q8b] */
    /* JADX WARN: Type inference failed for: r2v16, types: [q8b] */
    /* JADX WARN: Type inference failed for: r2v17, types: [q8b] */
    /* JADX WARN: Type inference failed for: r2v19, types: [q8b] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [p8b] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // er4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        o8b o8bVar;
        ?? r2;
        q8b q8bVar;
        AtomicReference atomicReference;
        p8b p8bVar;
        fr4 fr4Var2;
        h26 h26Var;
        Object obj;
        Object andSet;
        try {
            if (uy2Var instanceof o8b) {
                o8bVar = (o8b) uy2Var;
                int i = o8bVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    o8bVar.n = i - TLObject.FLAG_31;
                    Object obj2 = o8bVar.f;
                    qz2 qz2Var = qz2.a;
                    r2 = o8bVar.n;
                    if (r2 != 0) {
                        gwh.b(obj2);
                        synchronized (this) {
                            q8b[] q8bVarArr = this.a;
                            if (q8bVarArr == null) {
                                q8bVarArr = new q8b[2];
                                this.a = q8bVarArr;
                            } else if (this.b >= q8bVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(q8bVarArr, q8bVarArr.length << 1);
                                this.a = (q8b[]) copyOf;
                                q8bVarArr = (q8b[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                q8bVar = q8bVarArr[i2];
                                if (q8bVar == null) {
                                    q8bVar = new q8b();
                                    q8bVarArr[i2] = q8bVar;
                                }
                                i2++;
                                if (i2 >= q8bVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = q8bVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(ufg.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = q8bVar;
                    } else if (r2 == 1) {
                        r2 = o8bVar.c;
                        fr4Var = o8bVar.b;
                        this = o8bVar.a;
                        try {
                            gwh.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = o8bVar.e;
                        h26Var = o8bVar.d;
                        q8b q8bVar2 = o8bVar.c;
                        fr4Var2 = o8bVar.b;
                        p8bVar = o8bVar.a;
                        gwh.b(obj2);
                        r2 = q8bVar2;
                        AtomicReference atomicReference2 = r2.a;
                        lv2 lv2Var = ufg.a;
                        andSet = atomicReference2.getAndSet(lv2Var);
                        andSet.getClass();
                        if (andSet != ufg.b) {
                        }
                        if (p8bVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = o8bVar.e;
                        h26Var = o8bVar.d;
                        r2 = o8bVar.c;
                        fr4Var2 = o8bVar.b;
                        p8bVar = o8bVar.a;
                        gwh.b(obj2);
                        if (p8bVar != null) {
                            Object objectVolatile = ny.a.getObjectVolatile(p8bVar, e);
                            if (h26Var != null && !h26Var.isActive()) {
                                throw h26Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == feg.a ? null : objectVolatile;
                            o8bVar.a = p8bVar;
                            o8bVar.b = fr4Var2;
                            o8bVar.c = r2;
                            o8bVar.d = h26Var;
                            o8bVar.e = objectVolatile;
                            o8bVar.n = 2;
                            if (fr4Var2.c(obj3, o8bVar) != qz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                lv2 lv2Var2 = ufg.a;
                                andSet = atomicReference22.getAndSet(lv2Var2);
                                andSet.getClass();
                                if (andSet != ufg.b) {
                                    o8bVar.a = p8bVar;
                                    o8bVar.b = fr4Var2;
                                    o8bVar.c = r2;
                                    o8bVar.d = h26Var;
                                    o8bVar.e = obj;
                                    o8bVar.n = 3;
                                    j4f j4fVar = j4f.a;
                                    lc1 lc1Var = new lc1(1, dph.a(o8bVar));
                                    lc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(lv2Var2, lc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != lv2Var2) {
                                            lc1Var.resumeWith(j4fVar);
                                            break;
                                        }
                                    }
                                    Object q = lc1Var.q();
                                    if (q == qz2.a) {
                                    }
                                }
                                if (p8bVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return qz2Var;
                        }
                    }
                    p8bVar = this;
                    fr4Var2 = fr4Var;
                    h26Var = (h26) o8bVar.getContext().get(gn7.b);
                    obj = null;
                    if (p8bVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            p8bVar = this;
            fr4Var2 = fr4Var;
            h26Var = (h26) o8bVar.getContext().get(gn7.b);
            obj = null;
            if (p8bVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        o8bVar = new o8b(this, uy2Var);
        Object obj22 = o8bVar.f;
        qz2 qz2Var2 = qz2.a;
        r2 = o8bVar.n;
    }

    @Override // xx4
    public final er4 l(int i, q21 q21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || q21Var != q21.b) && !((i == 0 || i == -3) && q21Var == q21.a)) ? new xj1(this, z54.a, i, q21Var, (byte) 1) : this;
    }
}
