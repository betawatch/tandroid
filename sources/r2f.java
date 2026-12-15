// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class r2f {
    public static t56 a() {
        s56 s56Var = (s56) wm7.c().a(s56.class);
        lle lleVar = s56Var.b;
        lleVar.getClass();
        zcf zcfVar = s56Var.a;
        t56 t56Var = new t56(lleVar, zcfVar, (Executor) s56Var.c.a.get());
        f9d f9dVar = new f9d();
        f9dVar.c = t56Var.f;
        pxd pxdVar = new pxd((byte) 9);
        pxdVar.c = t56.e();
        f9dVar.d = new n3f(pxdVar);
        oy oyVar = new oy(f9dVar, 1);
        Task task = zcfVar.e;
        c4c.c(1, new re1(zcfVar, oyVar, pwe.c, task.isSuccessful() ? (String) task.getResult() : i96.c.a(zcfVar.g), (byte) 3));
        ((AtomicInteger) ((lle) t56Var.d.get()).b).incrementAndGet();
        return t56Var;
    }
}
