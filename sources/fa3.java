// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fa3 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa3(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                fa3 fa3Var = new fa3((t8b) obj2, gz2Var, (byte) 0);
                fa3Var.b = obj;
                return fa3Var;
            case 1:
                fa3 fa3Var2 = new fa3((gs2) obj2, gz2Var, (byte) 1);
                fa3Var2.b = obj;
                return fa3Var2;
            case 2:
                fa3 fa3Var3 = new fa3((fv4) obj2, gz2Var, (byte) 2);
                fa3Var3.b = obj;
                return fa3Var3;
            default:
                fa3 fa3Var4 = new fa3((Set) obj2, gz2Var, (byte) 3);
                fa3Var4.b = obj;
                return fa3Var4;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((fa3) create((t8b) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 1:
                ((fa3) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
                return whcVar;
            case 2:
                ((fa3) create((rp7) obj, (gz2) obj2)).invokeSuspend(whcVar);
                return whcVar;
            default:
                return ((fa3) create((rp7) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        whc whcVar = whc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f7f.b(obj);
                t8b t8bVar = (t8b) this.b;
                if ((t8bVar instanceof t83) && t8bVar.a <= ((t8b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                f7f.b(obj);
                tz2 c = ((b03) this.b).c();
                gs2 gs2Var = (gs2) obj2;
                try {
                    uzb uzbVar = new uzb();
                    uzbVar.f = wze.c(wze.b(c), true, uzbVar);
                    try {
                        do {
                            unsafe = cy.a;
                            j = uzb.h;
                            intVolatile = unsafe.getIntVolatile(uzbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    uzb.n(intVolatile);
                                    throw null;
                                }
                            }
                            gs2Var.invoke();
                            return whcVar;
                        } while (!unsafe.compareAndSwapInt(uzbVar, j, intVolatile, 0));
                        gs2Var.invoke();
                        return whcVar;
                    } finally {
                        uzbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                f7f.b(obj);
                ((fv4) obj2).invoke((rp7) this.b);
                return whcVar;
            default:
                f7f.b(obj);
                Set keySet = ((rp7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(un2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((as8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != vra.a) {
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
