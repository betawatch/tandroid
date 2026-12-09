// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class hjf {
    public static tcf a;

    public static synchronized whf a(dhf dhfVar) {
        whf whfVar;
        synchronized (hjf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 2);
                a = tcfVar;
            }
            whfVar = (whf) tcfVar.c(dhfVar);
        }
        return whfVar;
    }

    public static /* synthetic */ boolean b(Unsafe unsafe, qpf qpfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(qpfVar, j, obj, obj2)) {
            if (unsafe.getObject(qpfVar, j) != obj && unsafe.getObject(qpfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized whf c() {
        whf a2;
        synchronized (hjf.class) {
            a2 = a(new dhf());
        }
        return a2;
    }
}
