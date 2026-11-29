// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e93 e93Var = new e93((c3b) obj2, fy2Var, (byte) 0);
                e93Var.b = obj;
                return e93Var;
            case 1:
                e93 e93Var2 = new e93((mr2) obj2, fy2Var, (byte) 1);
                e93Var2.b = obj;
                return e93Var2;
            case 2:
                e93 e93Var3 = new e93((ws4) obj2, fy2Var, (byte) 2);
                e93Var3.b = obj;
                return e93Var3;
            default:
                e93 e93Var4 = new e93((Set) obj2, fy2Var, (byte) 3);
                e93Var4.b = obj;
                return e93Var4;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((e93) create((c3b) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                ((e93) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            case 2:
                ((e93) create((wl7) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            default:
                return ((e93) create((wl7) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        icc iccVar = icc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w0f.b(obj);
                c3b c3bVar = (c3b) this.b;
                if ((c3bVar instanceof s73) && c3bVar.a <= ((c3b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                w0f.b(obj);
                sy2 c = ((az2) this.b).c();
                mr2 mr2Var = (mr2) obj2;
                try {
                    iub iubVar = new iub();
                    iubVar.f = qte.c(qte.b(c), true, iubVar);
                    try {
                        do {
                            unsafe = fy.a;
                            j = iub.h;
                            intVolatile = unsafe.getIntVolatile(iubVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    iub.n(intVolatile);
                                    throw null;
                                }
                            }
                            mr2Var.invoke();
                            return iccVar;
                        } while (!unsafe.compareAndSwapInt(iubVar, j, intVolatile, 0));
                        mr2Var.invoke();
                        return iccVar;
                    } finally {
                        iubVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                w0f.b(obj);
                ((ws4) obj2).invoke((wl7) this.b);
                return iccVar;
            default:
                w0f.b(obj);
                Set keySet = ((wl7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(bn2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((lm8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != kma.a) {
                    if (!set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = true;
                return Boolean.valueOf(z);
        }
    }
}
