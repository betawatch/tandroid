// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ra3 extends fqb implements jw4 {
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
                ra3 ra3Var = new ra3((hab) obj2, qz2Var, (byte) 0);
                ra3Var.b = obj;
                return ra3Var;
            case 1:
                ra3 ra3Var2 = new ra3((rs2) obj2, qz2Var, (byte) 1);
                ra3Var2.b = obj;
                return ra3Var2;
            case 2:
                ra3 ra3Var3 = new ra3((vv4) obj2, qz2Var, (byte) 2);
                ra3Var3.b = obj;
                return ra3Var3;
            default:
                ra3 ra3Var4 = new ra3((Set) obj2, qz2Var, (byte) 3);
                ra3Var4.b = obj;
                return ra3Var4;
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                return ((ra3) create((hab) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 1:
                ((ra3) create((l03) obj, (qz2) obj2)).invokeSuspend(qjcVar);
                return qjcVar;
            case 2:
                ((ra3) create((gq7) obj, (qz2) obj2)).invokeSuspend(qjcVar);
                return qjcVar;
            default:
                return ((ra3) create((gq7) obj, (qz2) obj2)).invokeSuspend(qjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        qjc qjcVar = qjc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e9f.b(obj);
                hab habVar = (hab) this.b;
                if ((habVar instanceof f93) && habVar.a <= ((hab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                e9f.b(obj);
                d03 c = ((l03) this.b).c();
                rs2 rs2Var = (rs2) obj2;
                try {
                    r1c r1cVar = new r1c();
                    r1cVar.f = w1f.c(w1f.b(c), true, r1cVar);
                    try {
                        do {
                            unsafe = cy.a;
                            j = r1c.h;
                            intVolatile = unsafe.getIntVolatile(r1cVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    r1c.n(intVolatile);
                                    throw null;
                                }
                            }
                            rs2Var.invoke();
                            return qjcVar;
                        } while (!unsafe.compareAndSwapInt(r1cVar, j, intVolatile, 0));
                        rs2Var.invoke();
                        return qjcVar;
                    } finally {
                        r1cVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                e9f.b(obj);
                ((vv4) obj2).invoke((gq7) this.b);
                return qjcVar;
            default:
                e9f.b(obj);
                Set keySet = ((gq7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ws8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != dta.a) {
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
