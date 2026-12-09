// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class g1f {
    public static a56 a() {
        z46 z46Var = (z46) mm7.c().a(z46.class);
        zje zjeVar = z46Var.b;
        zjeVar.getClass();
        pbf pbfVar = z46Var.a;
        a56 a56Var = new a56(zjeVar, pbfVar, (Executor) z46Var.c.a.get());
        t7d t7dVar = new t7d();
        t7dVar.c = a56Var.f;
        z0e z0eVar = new z0e((byte) 7);
        z0eVar.c = a56.e();
        t7dVar.d = new d2f(z0eVar);
        oy oyVar = new oy(t7dVar, 1);
        Task task = pbfVar.e;
        kwb.c(1, new oe1(pbfVar, oyVar, eve.c, task.isSuccessful() ? (String) task.getResult() : o86.c.a(pbfVar.g), (byte) 3));
        ((AtomicInteger) ((zje) a56Var.d.get()).b).incrementAndGet();
        return a56Var;
    }
}
