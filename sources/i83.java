// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i83 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i83(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i83 i83Var = new i83((i3b) obj2, hx2Var, (byte) 0);
                i83Var.b = obj;
                return i83Var;
            case 1:
                i83 i83Var2 = new i83((nq2) obj2, hx2Var, (byte) 1);
                i83Var2.b = obj;
                return i83Var2;
            case 2:
                i83 i83Var3 = new i83((hu4) obj2, hx2Var, (byte) 2);
                i83Var3.b = obj;
                return i83Var3;
            default:
                i83 i83Var4 = new i83((Set) obj2, hx2Var, (byte) 3);
                i83Var4.b = obj;
                return i83Var4;
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((i83) create((i3b) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 1:
                ((i83) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
                return fgfVar;
            case 2:
                ((i83) create((in7) obj, (hx2) obj2)).invokeSuspend(fgfVar);
                return fgfVar;
            default:
                return ((i83) create((in7) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                x7i.b(obj);
                i3b i3bVar = (i3b) this.b;
                if ((i3bVar instanceof w63) && i3bVar.a <= ((i3b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                x7i.b(obj);
                ux2 c = ((cy2) this.b).c();
                nq2 nq2Var = (nq2) obj2;
                try {
                    bye byeVar = new bye();
                    byeVar.f = s1i.c(s1i.b(c), true, byeVar);
                    try {
                        do {
                            unsafe = jy.a;
                            j = bye.h;
                            intVolatile = unsafe.getIntVolatile(byeVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    bye.n(intVolatile);
                                    throw null;
                                }
                            }
                            nq2Var.invoke();
                            return fgfVar;
                        } while (!unsafe.compareAndSwapInt(byeVar, j, intVolatile, 0));
                        nq2Var.invoke();
                        return fgfVar;
                    } finally {
                        byeVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                x7i.b(obj);
                ((hu4) obj2).invoke((in7) this.b);
                return fgfVar;
            default:
                x7i.b(obj);
                Set keySet = ((in7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(bm2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((hp8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != dma.a) {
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
