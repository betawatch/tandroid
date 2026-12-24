// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bd3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd3(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                bd3 bd3Var = new bd3((yjb) obj2, x13Var, (byte) 0);
                bd3Var.b = obj;
                return bd3Var;
            case 1:
                bd3 bd3Var2 = new bd3((zu2) obj2, x13Var, (byte) 1);
                bd3Var2.b = obj;
                return bd3Var2;
            case 2:
                bd3 bd3Var3 = new bd3((c15) obj2, x13Var, (byte) 2);
                bd3Var3.b = obj;
                return bd3Var3;
            default:
                bd3 bd3Var4 = new bd3((Set) obj2, x13Var, (byte) 3);
                bd3Var4.b = obj;
                return bd3Var4;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((bd3) create((yjb) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 1:
                ((bd3) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
                return nucVar;
            case 2:
                ((bd3) create((qx7) obj, (x13) obj2)).invokeSuspend(nucVar);
                return nucVar;
            default:
                return ((bd3) create((qx7) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        nuc nucVar = nuc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                jmf.b(obj);
                yjb yjbVar = (yjb) this.b;
                if ((yjbVar instanceof pb3) && yjbVar.a <= ((yjb) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                jmf.b(obj);
                k23 c = ((s23) this.b).c();
                zu2 zu2Var = (zu2) obj2;
                try {
                    ybc ybcVar = new ybc();
                    ybcVar.f = qff.c(qff.b(c), true, ybcVar);
                    try {
                        do {
                            unsafe = ez.a;
                            j = ybc.h;
                            intVolatile = unsafe.getIntVolatile(ybcVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    ybc.n(intVolatile);
                                    throw null;
                                }
                            }
                            zu2Var.invoke();
                            return nucVar;
                        } while (!unsafe.compareAndSwapInt(ybcVar, j, intVolatile, 0));
                        zu2Var.invoke();
                        return nucVar;
                    } finally {
                        ybcVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                jmf.b(obj);
                ((c15) obj2).invoke((qx7) this.b);
                return nucVar;
            default:
                jmf.b(obj);
                Set keySet = ((qx7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(lq2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a19) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != k2b.a) {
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
