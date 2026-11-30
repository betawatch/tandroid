// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class i83 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i83 i83Var = new i83((c4b) obj2, kx2Var, (byte) 0);
                i83Var.b = obj;
                return i83Var;
            case 1:
                i83 i83Var2 = new i83((qq2) obj2, kx2Var, (byte) 1);
                i83Var2.b = obj;
                return i83Var2;
            case 2:
                i83 i83Var3 = new i83((ws4) obj2, kx2Var, (byte) 2);
                i83Var3.b = obj;
                return i83Var3;
            default:
                i83 i83Var4 = new i83((Set) obj2, kx2Var, (byte) 3);
                i83Var4.b = obj;
                return i83Var4;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((i83) create((c4b) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 1:
                ((i83) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
                return edcVar;
            case 2:
                ((i83) create((dm7) obj, (kx2) obj2)).invokeSuspend(edcVar);
                return edcVar;
            default:
                return ((i83) create((dm7) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        edc edcVar = edc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                e2f.b(obj);
                c4b c4bVar = (c4b) this.b;
                if ((c4bVar instanceof w63) && c4bVar.a <= ((c4b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                e2f.b(obj);
                xx2 c = ((fy2) this.b).c();
                qq2 qq2Var = (qq2) obj2;
                try {
                    dvb dvbVar = new dvb();
                    dvbVar.f = yue.c(yue.b(c), true, dvbVar);
                    try {
                        do {
                            unsafe = ex.a;
                            j = dvb.h;
                            intVolatile = unsafe.getIntVolatile(dvbVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    dvb.n(intVolatile);
                                    throw null;
                                }
                            }
                            qq2Var.invoke();
                            return edcVar;
                        } while (!unsafe.compareAndSwapInt(dvbVar, j, intVolatile, 0));
                        qq2Var.invoke();
                        return edcVar;
                    } finally {
                        dvbVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                e2f.b(obj);
                ((ws4) obj2).invoke((dm7) this.b);
                return edcVar;
            default:
                e2f.b(obj);
                Set keySet = ((dm7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(em2.c(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((kn8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != jna.a) {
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
