// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sc3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sc3(Object obj, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                sc3 sc3Var = new sc3((sib) obj2, o13Var, (byte) 0);
                sc3Var.b = obj;
                return sc3Var;
            case 1:
                sc3 sc3Var2 = new sc3((qu2) obj2, o13Var, (byte) 1);
                sc3Var2.b = obj;
                return sc3Var2;
            case 2:
                sc3 sc3Var3 = new sc3((v05) obj2, o13Var, (byte) 2);
                sc3Var3.b = obj;
                return sc3Var3;
            default:
                sc3 sc3Var4 = new sc3((Set) obj2, o13Var, (byte) 3);
                sc3Var4.b = obj;
                return sc3Var4;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return ((sc3) create((sib) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 1:
                ((sc3) create((j23) obj, (o13) obj2)).invokeSuspend(fceVar);
                return fceVar;
            case 2:
                ((sc3) create((yw7) obj, (o13) obj2)).invokeSuspend(fceVar);
                return fceVar;
            default:
                return ((sc3) create((yw7) obj, (o13) obj2)).invokeSuspend(fceVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Unsafe unsafe;
        long j;
        int intVolatile;
        byte b = this.a;
        fce fceVar = fce.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c4h.b(obj);
                sib sibVar = (sib) this.b;
                if ((sibVar instanceof gb3) && sibVar.a <= ((sib) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                c4h.b(obj);
                b23 c = ((j23) this.b).c();
                qu2 qu2Var = (qu2) obj2;
                try {
                    std stdVar = new std();
                    stdVar.f = pxg.c(pxg.b(c), true, stdVar);
                    try {
                        do {
                            unsafe = cz.a;
                            j = std.h;
                            intVolatile = unsafe.getIntVolatile(stdVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    std.n(intVolatile);
                                    throw null;
                                }
                            }
                            qu2Var.invoke();
                            return fceVar;
                        } while (!unsafe.compareAndSwapInt(stdVar, j, intVolatile, 0));
                        qu2Var.invoke();
                        return fceVar;
                    } finally {
                        stdVar.m();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                c4h.b(obj);
                ((v05) obj2).invoke((yw7) this.b);
                return fceVar;
            default:
                c4h.b(obj);
                Set keySet = ((yw7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(cq2.d(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((xz8) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != d1b.a) {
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
