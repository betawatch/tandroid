// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c93 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c93 c93Var = new c93((g5b) obj2, dy2Var, (byte) 0);
                c93Var.b = obj;
                return c93Var;
            case 1:
                c93 c93Var2 = new c93((jr2) obj2, dy2Var, (byte) 1);
                c93Var2.b = obj;
                return c93Var2;
            case 2:
                c93 c93Var3 = new c93((tt4) obj2, dy2Var, (byte) 2);
                c93Var3.b = obj;
                return c93Var3;
            default:
                c93 c93Var4 = new c93((Set) obj2, dy2Var, (byte) 3);
                c93Var4.b = obj;
                return c93Var4;
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((c93) create((g5b) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 1:
                ((c93) create((yy2) obj, (dy2) obj2)).invokeSuspend(jecVar);
                return jecVar;
            case 2:
                ((c93) create((dn7) obj, (dy2) obj2)).invokeSuspend(jecVar);
                return jecVar;
            default:
                return ((c93) create((dn7) obj, (dy2) obj2)).invokeSuspend(jecVar);
        }
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        jec jecVar = jec.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                l3f.b(obj);
                g5b g5bVar = (g5b) this.b;
                if ((g5bVar instanceof q73) && g5bVar.a <= ((g5b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                l3f.b(obj);
                qy2 c = ((yy2) this.b).c();
                jr2 jr2Var = (jr2) obj2;
                try {
                    iwb iwbVar = new iwb();
                    iwbVar.f = ewe.c(ewe.b(c), true, iwbVar);
                    try {
                        do {
                            unsafe = dx.a;
                            j = iwb.h;
                            intVolatile = unsafe.getIntVolatile(iwbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    iwb.n(intVolatile);
                                    throw null;
                                }
                            }
                            jr2Var.invoke();
                            return jecVar;
                        } while (!unsafe.compareAndSwapInt(iwbVar, j, intVolatile, 0));
                        jr2Var.invoke();
                        return jecVar;
                    } finally {
                        iwbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                l3f.b(obj);
                ((tt4) obj2).invoke((dn7) this.b);
                return jecVar;
            default:
                l3f.b(obj);
                Set keySet = ((dn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((po8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != poa.a) {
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
