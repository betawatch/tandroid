// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e73(Object obj, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e73 e73Var = new e73((jya) obj2, iw2Var, (byte) 0);
                e73Var.b = obj;
                return e73Var;
            case 1:
                e73 e73Var2 = new e73((rp2) obj2, iw2Var, (byte) 1);
                e73Var2.b = obj;
                return e73Var2;
            case 2:
                e73 e73Var3 = new e73((ns4) obj2, iw2Var, (byte) 2);
                e73Var3.b = obj;
                return e73Var3;
            default:
                e73 e73Var4 = new e73((Set) obj2, iw2Var, (byte) 3);
                e73Var4.b = obj;
                return e73Var4;
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return ((e73) create((jya) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 1:
                ((e73) create((cx2) obj, (iw2) obj2)).invokeSuspend(egfVar);
                return egfVar;
            case 2:
                ((e73) create((tk7) obj, (iw2) obj2)).invokeSuspend(egfVar);
                return egfVar;
            default:
                return ((e73) create((tk7) obj, (iw2) obj2)).invokeSuspend(egfVar);
        }
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        egf egfVar = egf.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                d8i.b(obj);
                jya jyaVar = (jya) this.b;
                if ((jyaVar instanceof s53) && jyaVar.a <= ((jya) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                d8i.b(obj);
                uw2 c = ((cx2) this.b).c();
                rp2 rp2Var = (rp2) obj2;
                try {
                    fye fyeVar = new fye();
                    fyeVar.f = r1i.c(r1i.b(c), true, fyeVar);
                    try {
                        do {
                            unsafe = iy.a;
                            j = fye.h;
                            intVolatile = unsafe.getIntVolatile(fyeVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    fye.n(intVolatile);
                                    throw null;
                                }
                            }
                            rp2Var.invoke();
                            return egfVar;
                        } while (!unsafe.compareAndSwapInt(fyeVar, j, intVolatile, 0));
                        rp2Var.invoke();
                        return egfVar;
                    } finally {
                        fyeVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                d8i.b(obj);
                ((ns4) obj2).invoke((tk7) this.b);
                return egfVar;
            default:
                d8i.b(obj);
                Set keySet = ((tk7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(fl2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((hm8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != iha.a) {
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
