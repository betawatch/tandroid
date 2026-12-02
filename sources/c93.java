// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class c93 extends blb implements gu4 {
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
                c93 c93Var = new c93((h5b) obj2, dy2Var, (byte) 0);
                c93Var.b = obj;
                return c93Var;
            case 1:
                c93 c93Var2 = new c93((jr2) obj2, dy2Var, (byte) 1);
                c93Var2.b = obj;
                return c93Var2;
            case 2:
                c93 c93Var3 = new c93((st4) obj2, dy2Var, (byte) 2);
                c93Var3.b = obj;
                return c93Var3;
            default:
                c93 c93Var4 = new c93((Set) obj2, dy2Var, (byte) 3);
                c93Var4.b = obj;
                return c93Var4;
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        switch (b) {
            case 0:
                return ((c93) create((h5b) obj, (dy2) obj2)).invokeSuspend(lecVar);
            case 1:
                ((c93) create((yy2) obj, (dy2) obj2)).invokeSuspend(lecVar);
                return lecVar;
            case 2:
                ((c93) create((dn7) obj, (dy2) obj2)).invokeSuspend(lecVar);
                return lecVar;
            default:
                return ((c93) create((dn7) obj, (dy2) obj2)).invokeSuspend(lecVar);
        }
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        lec lecVar = lec.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                m3f.b(obj);
                h5b h5bVar = (h5b) this.b;
                if ((h5bVar instanceof q73) && h5bVar.a <= ((h5b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                m3f.b(obj);
                qy2 c = ((yy2) this.b).c();
                jr2 jr2Var = (jr2) obj2;
                try {
                    kwb kwbVar = new kwb();
                    kwbVar.f = fwe.c(fwe.b(c), true, kwbVar);
                    try {
                        do {
                            unsafe = dx.a;
                            j = kwb.h;
                            intVolatile = unsafe.getIntVolatile(kwbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    kwb.n(intVolatile);
                                    throw null;
                                }
                            }
                            jr2Var.invoke();
                            return lecVar;
                        } while (!unsafe.compareAndSwapInt(kwbVar, j, intVolatile, 0));
                        jr2Var.invoke();
                        return lecVar;
                    } finally {
                        kwbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                m3f.b(obj);
                ((st4) obj2).invoke((dn7) this.b);
                return lecVar;
            default:
                m3f.b(obj);
                Set keySet = ((dn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(xm2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((qo8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != qoa.a) {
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
