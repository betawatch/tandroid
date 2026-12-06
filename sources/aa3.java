// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aa3 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa3(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                aa3 aa3Var = new aa3((x7b) obj2, bz2Var, (byte) 0);
                aa3Var.b = obj;
                return aa3Var;
            case 1:
                aa3 aa3Var2 = new aa3((bs2) obj2, bz2Var, (byte) 1);
                aa3Var2.b = obj;
                return aa3Var2;
            case 2:
                aa3 aa3Var3 = new aa3((av4) obj2, bz2Var, (byte) 2);
                aa3Var3.b = obj;
                return aa3Var3;
            default:
                aa3 aa3Var4 = new aa3((Set) obj2, bz2Var, (byte) 3);
                aa3Var4.b = obj;
                return aa3Var4;
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((aa3) create((x7b) obj, (bz2) obj2)).invokeSuspend(chcVar);
            case 1:
                ((aa3) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
                return chcVar;
            case 2:
                ((aa3) create((ko7) obj, (bz2) obj2)).invokeSuspend(chcVar);
                return chcVar;
            default:
                return ((aa3) create((ko7) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        chc chcVar = chc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i6f.b(obj);
                x7b x7bVar = (x7b) this.b;
                if ((x7bVar instanceof o83) && x7bVar.a <= ((x7b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                i6f.b(obj);
                oz2 c = ((wz2) this.b).c();
                bs2 bs2Var = (bs2) obj2;
                try {
                    azb azbVar = new azb();
                    azbVar.f = xye.c(xye.b(c), true, azbVar);
                    try {
                        do {
                            unsafe = wx.a;
                            j = azb.h;
                            intVolatile = unsafe.getIntVolatile(azbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    azb.n(intVolatile);
                                    throw null;
                                }
                            }
                            bs2Var.invoke();
                            return chcVar;
                        } while (!unsafe.compareAndSwapInt(azbVar, j, intVolatile, 0));
                        bs2Var.invoke();
                        return chcVar;
                    } finally {
                        azbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                i6f.b(obj);
                ((av4) obj2).invoke((ko7) this.b);
                return chcVar;
            default:
                i6f.b(obj);
                Set keySet = ((ko7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((vq8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != zqa.a) {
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
