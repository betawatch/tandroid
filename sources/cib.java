// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cib implements du4, y05, eu4 {
    public static final /* synthetic */ long e = ey.a.objectFieldOffset(cib.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public dib[] a;
    public int b;
    public int c;
    public int d;

    public cib(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(dib dibVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            dibVar.getClass();
            dibVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = x1e.a;
        }
        e(null, obj);
    }

    @Override // eu4
    public final Object c(Object obj, v03 v03Var) {
        b(obj);
        return fsc.a;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [dib] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [dib] */
    /* JADX WARN: Type inference failed for: r2v16, types: [dib] */
    /* JADX WARN: Type inference failed for: r2v17, types: [dib] */
    /* JADX WARN: Type inference failed for: r2v19, types: [dib] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [cib] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // du4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eu4 eu4Var, v03 v03Var) {
        bib bibVar;
        ?? r2;
        dib dibVar;
        AtomicReference atomicReference;
        cib cibVar;
        eu4 eu4Var2;
        z66 z66Var;
        Object obj;
        Object andSet;
        try {
            if (v03Var instanceof bib) {
                bibVar = (bib) v03Var;
                int i = bibVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    bibVar.n = i - TLObject.FLAG_31;
                    Object obj2 = bibVar.f;
                    r13 r13Var = r13.a;
                    r2 = bibVar.n;
                    if (r2 != 0) {
                        wjf.b(obj2);
                        synchronized (this) {
                            dib[] dibVarArr = this.a;
                            if (dibVarArr == null) {
                                dibVarArr = new dib[2];
                                this.a = dibVarArr;
                            } else if (this.b >= dibVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(dibVarArr, dibVarArr.length << 1);
                                this.a = (dib[]) copyOf;
                                dibVarArr = (dib[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                dibVar = dibVarArr[i2];
                                if (dibVar == null) {
                                    dibVar = new dib();
                                    dibVarArr[i2] = dibVar;
                                }
                                i2++;
                                if (i2 >= dibVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = dibVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(o3e.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = dibVar;
                    } else if (r2 == 1) {
                        r2 = bibVar.c;
                        eu4Var = bibVar.b;
                        this = bibVar.a;
                        try {
                            wjf.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = bibVar.e;
                        z66Var = bibVar.d;
                        dib dibVar2 = bibVar.c;
                        eu4Var2 = bibVar.b;
                        cibVar = bibVar.a;
                        wjf.b(obj2);
                        r2 = dibVar2;
                        AtomicReference atomicReference2 = r2.a;
                        cv3 cv3Var = o3e.a;
                        andSet = atomicReference2.getAndSet(cv3Var);
                        andSet.getClass();
                        if (andSet != o3e.b) {
                        }
                        if (cibVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = bibVar.e;
                        z66Var = bibVar.d;
                        r2 = bibVar.c;
                        eu4Var2 = bibVar.b;
                        cibVar = bibVar.a;
                        wjf.b(obj2);
                        if (cibVar != null) {
                            Object objectVolatile = ey.a.getObjectVolatile(cibVar, e);
                            if (z66Var != null && !z66Var.isActive()) {
                                throw z66Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == x1e.a ? null : objectVolatile;
                            bibVar.a = cibVar;
                            bibVar.b = eu4Var2;
                            bibVar.c = r2;
                            bibVar.d = z66Var;
                            bibVar.e = objectVolatile;
                            bibVar.n = 2;
                            if (eu4Var2.c(obj3, bibVar) != r13Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                cv3 cv3Var2 = o3e.a;
                                andSet = atomicReference22.getAndSet(cv3Var2);
                                andSet.getClass();
                                if (andSet != o3e.b) {
                                    bibVar.a = cibVar;
                                    bibVar.b = eu4Var2;
                                    bibVar.c = r2;
                                    bibVar.d = z66Var;
                                    bibVar.e = obj;
                                    bibVar.n = 3;
                                    fsc fscVar = fsc.a;
                                    ad1 ad1Var = new ad1(1, wbf.a(bibVar));
                                    ad1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(cv3Var2, ad1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != cv3Var2) {
                                            ad1Var.resumeWith(fscVar);
                                            break;
                                        }
                                    }
                                    Object q = ad1Var.q();
                                    if (q == r13.a) {
                                    }
                                }
                                if (cibVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return r13Var;
                        }
                    }
                    cibVar = this;
                    eu4Var2 = eu4Var;
                    z66Var = (z66) bibVar.getContext().get(bt7.b);
                    obj = null;
                    if (cibVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            cibVar = this;
            eu4Var2 = eu4Var;
            z66Var = (z66) bibVar.getContext().get(bt7.b);
            obj = null;
            if (cibVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        bibVar = new bib(this, v03Var);
        Object obj22 = bibVar.f;
        r13 r13Var2 = r13.a;
        r2 = bibVar.n;
    }

    public final boolean e(Object obj, Object obj2) {
        int i;
        dib[] dibVarArr;
        cv3 cv3Var;
        synchronized (this) {
            Unsafe unsafe = ey.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !j36.a(objectVolatile, obj)) {
                return false;
            }
            if (j36.a(objectVolatile, obj2)) {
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
            dib[] dibVarArr2 = this.a;
            while (true) {
                if (dibVarArr2 != null) {
                    for (dib dibVar : dibVarArr2) {
                        if (dibVar != null) {
                            AtomicReference atomicReference = dibVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (cv3Var = o3e.b)) {
                                    cv3 cv3Var2 = o3e.a;
                                    if (obj3 != cv3Var2) {
                                        while (!atomicReference.compareAndSet(obj3, cv3Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((ad1) obj3).resumeWith(fsc.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, cv3Var)) {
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
                    dibVarArr = this.a;
                }
                dibVarArr2 = dibVarArr;
                i3 = i;
            }
        }
    }

    @Override // y05
    public final du4 o(int i, y21 y21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || y21Var != y21.b) && !((i == 0 || i == -3) && y21Var == y21.a)) ? new pk1(this, o84.a, i, y21Var, (byte) 1) : this;
    }
}
