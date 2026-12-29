// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iab implements fr4, yx4, gr4 {
    public static final /* synthetic */ long e = ny.a.objectFieldOffset(iab.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public jab[] a;
    public int b;
    public int c;
    public int d;

    public iab(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(jab jabVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            jabVar.getClass();
            jabVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = yhg.a;
        }
        d(null, obj);
    }

    @Override // gr4
    public final Object c(Object obj, wy2 wy2Var) {
        b(obj);
        return a8f.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        jab[] jabVarArr;
        mv2 mv2Var;
        synchronized (this) {
            Unsafe unsafe = ny.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !vy5.a(objectVolatile, obj)) {
                return false;
            }
            if (vy5.a(objectVolatile, obj2)) {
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
            jab[] jabVarArr2 = this.a;
            while (true) {
                if (jabVarArr2 != null) {
                    for (jab jabVar : jabVarArr2) {
                        if (jabVar != null) {
                            AtomicReference atomicReference = jabVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (mv2Var = njg.b)) {
                                    mv2 mv2Var2 = njg.a;
                                    if (obj3 != mv2Var2) {
                                        while (!atomicReference.compareAndSet(obj3, mv2Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((mc1) obj3).resumeWith(a8f.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, mv2Var)) {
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
                    jabVarArr = this.a;
                }
                jabVarArr2 = jabVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [jab] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [jab] */
    /* JADX WARN: Type inference failed for: r2v16, types: [jab] */
    /* JADX WARN: Type inference failed for: r2v17, types: [jab] */
    /* JADX WARN: Type inference failed for: r2v19, types: [jab] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [iab] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        hab habVar;
        ?? r2;
        jab jabVar;
        AtomicReference atomicReference;
        iab iabVar;
        gr4 gr4Var2;
        i26 i26Var;
        Object obj;
        Object andSet;
        try {
            if (wy2Var instanceof hab) {
                habVar = (hab) wy2Var;
                int i = habVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    habVar.n = i - TLObject.FLAG_31;
                    Object obj2 = habVar.f;
                    sz2 sz2Var = sz2.a;
                    r2 = habVar.n;
                    if (r2 != 0) {
                        wzh.b(obj2);
                        synchronized (this) {
                            jab[] jabVarArr = this.a;
                            if (jabVarArr == null) {
                                jabVarArr = new jab[2];
                                this.a = jabVarArr;
                            } else if (this.b >= jabVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(jabVarArr, jabVarArr.length << 1);
                                this.a = (jab[]) copyOf;
                                jabVarArr = (jab[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                jabVar = jabVarArr[i2];
                                if (jabVar == null) {
                                    jabVar = new jab();
                                    jabVarArr[i2] = jabVar;
                                }
                                i2++;
                                if (i2 >= jabVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = jabVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(njg.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = jabVar;
                    } else if (r2 == 1) {
                        r2 = habVar.c;
                        gr4Var = habVar.b;
                        this = habVar.a;
                        try {
                            wzh.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = habVar.e;
                        i26Var = habVar.d;
                        jab jabVar2 = habVar.c;
                        gr4Var2 = habVar.b;
                        iabVar = habVar.a;
                        wzh.b(obj2);
                        r2 = jabVar2;
                        AtomicReference atomicReference2 = r2.a;
                        mv2 mv2Var = njg.a;
                        andSet = atomicReference2.getAndSet(mv2Var);
                        andSet.getClass();
                        if (andSet != njg.b) {
                        }
                        if (iabVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = habVar.e;
                        i26Var = habVar.d;
                        r2 = habVar.c;
                        gr4Var2 = habVar.b;
                        iabVar = habVar.a;
                        wzh.b(obj2);
                        if (iabVar != null) {
                            Object objectVolatile = ny.a.getObjectVolatile(iabVar, e);
                            if (i26Var != null && !i26Var.isActive()) {
                                throw i26Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == yhg.a ? null : objectVolatile;
                            habVar.a = iabVar;
                            habVar.b = gr4Var2;
                            habVar.c = r2;
                            habVar.d = i26Var;
                            habVar.e = objectVolatile;
                            habVar.n = 2;
                            if (gr4Var2.c(obj3, habVar) != sz2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                mv2 mv2Var2 = njg.a;
                                andSet = atomicReference22.getAndSet(mv2Var2);
                                andSet.getClass();
                                if (andSet != njg.b) {
                                    habVar.a = iabVar;
                                    habVar.b = gr4Var2;
                                    habVar.c = r2;
                                    habVar.d = i26Var;
                                    habVar.e = obj;
                                    habVar.n = 3;
                                    a8f a8fVar = a8f.a;
                                    mc1 mc1Var = new mc1(1, ish.a(habVar));
                                    mc1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(mv2Var2, mc1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != mv2Var2) {
                                            mc1Var.resumeWith(a8fVar);
                                            break;
                                        }
                                    }
                                    Object q = mc1Var.q();
                                    if (q == sz2.a) {
                                    }
                                }
                                if (iabVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return sz2Var;
                        }
                    }
                    iabVar = this;
                    gr4Var2 = gr4Var;
                    i26Var = (i26) habVar.getContext().get(lo7.b);
                    obj = null;
                    if (iabVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            iabVar = this;
            gr4Var2 = gr4Var;
            i26Var = (i26) habVar.getContext().get(lo7.b);
            obj = null;
            if (iabVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        habVar = new hab(this, wy2Var);
        Object obj22 = habVar.f;
        sz2 sz2Var2 = sz2.a;
        r2 = habVar.n;
    }

    @Override // yx4
    public final fr4 l(int i, r21 r21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || r21Var != r21.b) && !((i == 0 || i == -3) && r21Var == r21.a)) ? new yj1(this, a64.a, i, r21Var, (byte) 1) : this;
    }
}
