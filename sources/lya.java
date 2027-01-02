// default package

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lya implements zm4, ot4, an4 {
    public static final /* synthetic */ long e = iy.a.objectFieldOffset(lya.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public mya[] a;
    public int b;
    public int c;
    public int d;

    public lya(Object obj) {
        this._state$volatile = obj;
    }

    @Override // ot4
    public final zm4 I(int i, a21 a21Var) {
        return ((((i < 0 || i >= 2) && i != -2) || a21Var != a21.b) && !((i == 0 || i == -3) && a21Var == a21.a)) ? new aj1(this, j24.a, i, a21Var, (byte) 1) : this;
    }

    public final void a(mya myaVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            myaVar.getClass();
            myaVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = ipg.a;
        }
        d(null, obj);
    }

    @Override // an4
    public final Object c(Object obj, iw2 iw2Var) {
        b(obj);
        return egf.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        mya[] myaVarArr;
        za4 za4Var;
        synchronized (this) {
            Unsafe unsafe = iy.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !mt5.a(objectVolatile, obj)) {
                return false;
            }
            if (mt5.a(objectVolatile, obj2)) {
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
            mya[] myaVarArr2 = this.a;
            while (true) {
                if (myaVarArr2 != null) {
                    for (mya myaVar : myaVarArr2) {
                        if (myaVar != null) {
                            AtomicReference atomicReference = myaVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (za4Var = yqg.b)) {
                                    za4 za4Var2 = yqg.a;
                                    if (obj3 != za4Var2) {
                                        while (!atomicReference.compareAndSet(obj3, za4Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((rb1) obj3).resumeWith(egf.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, za4Var)) {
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
                    myaVarArr = this.a;
                }
                myaVarArr2 = myaVarArr;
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
    /* JADX WARN: Type inference failed for: r2v1, types: [mya] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [mya] */
    /* JADX WARN: Type inference failed for: r2v16, types: [mya] */
    /* JADX WARN: Type inference failed for: r2v17, types: [mya] */
    /* JADX WARN: Type inference failed for: r2v19, types: [mya] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [lya] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f6 -> B:14:0x00b0). Please report as a decompilation issue!!! */
    @Override // zm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(an4 an4Var, iw2 iw2Var) {
        kya kyaVar;
        ?? r2;
        mya myaVar;
        AtomicReference atomicReference;
        lya lyaVar;
        an4 an4Var2;
        vw5 vw5Var;
        Object obj;
        Object andSet;
        try {
            if (iw2Var instanceof kya) {
                kyaVar = (kya) iw2Var;
                int i = kyaVar.n;
                if ((i & TLObject.FLAG_31) != 0) {
                    kyaVar.n = i - TLObject.FLAG_31;
                    Object obj2 = kyaVar.f;
                    dx2 dx2Var = dx2.a;
                    r2 = kyaVar.n;
                    if (r2 != 0) {
                        d8i.b(obj2);
                        synchronized (this) {
                            mya[] myaVarArr = this.a;
                            if (myaVarArr == null) {
                                myaVarArr = new mya[2];
                                this.a = myaVarArr;
                            } else if (this.b >= myaVarArr.length) {
                                Object[] copyOf = Arrays.copyOf(myaVarArr, myaVarArr.length << 1);
                                this.a = (mya[]) copyOf;
                                myaVarArr = (mya[]) copyOf;
                            }
                            int i2 = this.c;
                            do {
                                myaVar = myaVarArr[i2];
                                if (myaVar == null) {
                                    myaVar = new mya();
                                    myaVarArr[i2] = myaVar;
                                }
                                i2++;
                                if (i2 >= myaVarArr.length) {
                                    i2 = 0;
                                }
                                atomicReference = myaVar.a;
                            } while (atomicReference.get() != null);
                            atomicReference.set(yqg.a);
                            this.c = i2;
                            this.b++;
                        }
                        r2 = myaVar;
                    } else if (r2 == 1) {
                        r2 = kyaVar.c;
                        an4Var = kyaVar.b;
                        this = kyaVar.a;
                        try {
                            d8i.b(obj2);
                            r2 = r2;
                        } catch (Throwable th) {
                            ?? r8 = this;
                            th = th;
                            r8.a(r2);
                            throw th;
                        }
                    } else if (r2 == 2) {
                        obj = kyaVar.e;
                        vw5Var = kyaVar.d;
                        mya myaVar2 = kyaVar.c;
                        an4Var2 = kyaVar.b;
                        lyaVar = kyaVar.a;
                        d8i.b(obj2);
                        r2 = myaVar2;
                        AtomicReference atomicReference2 = r2.a;
                        za4 za4Var = yqg.a;
                        andSet = atomicReference2.getAndSet(za4Var);
                        andSet.getClass();
                        if (andSet != yqg.b) {
                        }
                        if (lyaVar != null) {
                        }
                    } else {
                        if (r2 != 3) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = kyaVar.e;
                        vw5Var = kyaVar.d;
                        r2 = kyaVar.c;
                        an4Var2 = kyaVar.b;
                        lyaVar = kyaVar.a;
                        d8i.b(obj2);
                        if (lyaVar != null) {
                            Object objectVolatile = iy.a.getObjectVolatile(lyaVar, e);
                            if (vw5Var != null && !vw5Var.isActive()) {
                                throw vw5Var.getCancellationException();
                            }
                            if (obj != null) {
                                r2 = r2;
                            }
                            Object obj3 = objectVolatile == ipg.a ? null : objectVolatile;
                            kyaVar.a = lyaVar;
                            kyaVar.b = an4Var2;
                            kyaVar.c = r2;
                            kyaVar.d = vw5Var;
                            kyaVar.e = objectVolatile;
                            kyaVar.n = 2;
                            if (an4Var2.c(obj3, kyaVar) != dx2Var) {
                                obj = objectVolatile;
                                r2 = r2;
                                AtomicReference atomicReference22 = r2.a;
                                za4 za4Var2 = yqg.a;
                                andSet = atomicReference22.getAndSet(za4Var2);
                                andSet.getClass();
                                if (andSet != yqg.b) {
                                    kyaVar.a = lyaVar;
                                    kyaVar.b = an4Var2;
                                    kyaVar.c = r2;
                                    kyaVar.d = vw5Var;
                                    kyaVar.e = obj;
                                    kyaVar.n = 3;
                                    egf egfVar = egf.a;
                                    rb1 rb1Var = new rb1(1, f1i.a(kyaVar));
                                    rb1Var.s();
                                    AtomicReference atomicReference3 = r2.a;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(za4Var2, rb1Var)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != za4Var2) {
                                            rb1Var.resumeWith(egfVar);
                                            break;
                                        }
                                    }
                                    Object q = rb1Var.q();
                                    if (q == dx2.a) {
                                    }
                                }
                                if (lyaVar != null) {
                                    throw new ClassCastException();
                                }
                            }
                            return dx2Var;
                        }
                    }
                    lyaVar = this;
                    an4Var2 = an4Var;
                    vw5Var = (vw5) kyaVar.getContext().get(qh7.c);
                    obj = null;
                    if (lyaVar != null) {
                    }
                }
            }
            if (r2 != 0) {
            }
            lyaVar = this;
            an4Var2 = an4Var;
            vw5Var = (vw5) kyaVar.getContext().get(qh7.c);
            obj = null;
            if (lyaVar != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        kyaVar = new kya(this, iw2Var);
        Object obj22 = kyaVar.f;
        dx2 dx2Var2 = dx2.a;
        r2 = kyaVar.n;
    }
}
