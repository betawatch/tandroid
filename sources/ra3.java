// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ra3 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ra3 ra3Var = new ra3((bab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((qv4) obj2, qz2Var, (byte) 2);
                ra3Var3.b = obj;
                return ra3Var3;
            default:
                ra3 ra3Var4 = new ra3((Set) obj2, qz2Var, (byte) 3);
                ra3Var4.b = obj;
                return ra3Var4;
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((ra3) create((bab) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(fjcVar);
                return fjcVar;
            case 2:
                ((ra3) create((aq7) obj, (qz2) obj2)).invokeSuspend(fjcVar);
                return fjcVar;
            default:
                return ((ra3) create((aq7) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        fjc fjcVar = fjc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q8f.b(obj);
                bab babVar = (bab) this.b;
                if ((babVar instanceof f93) && babVar.a <= ((bab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                q8f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    g1c g1cVar = new g1c();
                    g1cVar.f = i1f.c(i1f.b(c), true, g1cVar);
                    try {
                        do {
                            unsafe = cy.a;
                            j = g1c.h;
                            intVolatile = unsafe.getIntVolatile(g1cVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    g1c.n(intVolatile);
                                    throw null;
                                }
                            }
                            rs2Var.invoke();
                            return fjcVar;
                        } while (!unsafe.compareAndSwapInt(g1cVar, j, intVolatile, 0));
                        rs2Var.invoke();
                        return fjcVar;
                    } finally {
                        g1cVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                q8f.b(obj);
                ((qv4) obj2).invoke((aq7) this.b);
                return fjcVar;
            default:
                q8f.b(obj);
                Set keySet = ((aq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((qs8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != xsa.a) {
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
