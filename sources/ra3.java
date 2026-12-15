// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ra3 extends zpb implements gw4 {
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
                ra3 ra3Var = new ra3((eab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((sv4) obj2, qz2Var, (byte) 2);
                ra3Var3.b = obj;
                return ra3Var3;
            default:
                ra3 ra3Var4 = new ra3((Set) obj2, qz2Var, (byte) 3);
                ra3Var4.b = obj;
                return ra3Var4;
        }
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        switch (b) {
            case 0:
                return ((ra3) create((eab) obj, (qz2) obj2)).invokeSuspend(mjcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(mjcVar);
                return mjcVar;
            case 2:
                ((ra3) create((dq7) obj, (qz2) obj2)).invokeSuspend(mjcVar);
                return mjcVar;
            default:
                return ((ra3) create((dq7) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        mjc mjcVar = mjc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a9f.b(obj);
                eab eabVar = (eab) this.b;
                if ((eabVar instanceof f93) && eabVar.a <= ((eab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                a9f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    n1c n1cVar = new n1c();
                    n1cVar.f = s1f.c(s1f.b(c), true, n1cVar);
                    try {
                        do {
                            unsafe = cy.a;
                            j = n1c.h;
                            intVolatile = unsafe.getIntVolatile(n1cVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    n1c.n(intVolatile);
                                    throw null;
                                }
                            }
                            rs2Var.invoke();
                            return mjcVar;
                        } while (!unsafe.compareAndSwapInt(n1cVar, j, intVolatile, 0));
                        rs2Var.invoke();
                        return mjcVar;
                    } finally {
                        n1cVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                a9f.b(obj);
                ((sv4) obj2).invoke((dq7) this.b);
                return mjcVar;
            default:
                a9f.b(obj);
                Set keySet = ((dq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ts8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != ata.a) {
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
