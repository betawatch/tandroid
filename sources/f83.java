// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class f83 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f83(Object obj, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f83 f83Var = new f83((w2b) obj2, ix2Var, (byte) 0);
                f83Var.b = obj;
                return f83Var;
            case 1:
                f83 f83Var2 = new f83((pq2) obj2, ix2Var, (byte) 1);
                f83Var2.b = obj;
                return f83Var2;
            case 2:
                f83 f83Var3 = new f83((rs4) obj2, ix2Var, (byte) 2);
                f83Var3.b = obj;
                return f83Var3;
            default:
                f83 f83Var4 = new f83((Set) obj2, ix2Var, (byte) 3);
                f83Var4.b = obj;
                return f83Var4;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((f83) create((w2b) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 1:
                ((f83) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            case 2:
                ((f83) create((bl7) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            default:
                return ((f83) create((bl7) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        xbc xbcVar = xbc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k0f.b(obj);
                w2b w2bVar = (w2b) this.b;
                if ((w2bVar instanceof t63) && w2bVar.a <= ((w2b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                k0f.b(obj);
                vx2 c = ((dy2) this.b).c();
                pq2 pq2Var = (pq2) obj2;
                try {
                    vtb vtbVar = new vtb();
                    vtbVar.f = dte.c(dte.b(c), true, vtbVar);
                    try {
                        do {
                            unsafe = ex.a;
                            j = vtb.h;
                            intVolatile = unsafe.getIntVolatile(vtbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    vtb.n(intVolatile);
                                    throw null;
                                }
                            }
                            pq2Var.invoke();
                            return xbcVar;
                        } while (!unsafe.compareAndSwapInt(vtbVar, j, intVolatile, 0));
                        pq2Var.invoke();
                        return xbcVar;
                    } finally {
                        vtbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                k0f.b(obj);
                ((rs4) obj2).invoke((bl7) this.b);
                return xbcVar;
            default:
                k0f.b(obj);
                Set keySet = ((bl7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(dm2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bm8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != cma.a) {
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
