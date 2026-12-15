// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class b3f {
    public static v56 a() {
        u56 u56Var = (u56) zm7.c().a(u56.class);
        vle vleVar = u56Var.b;
        vleVar.getClass();
        jdf jdfVar = u56Var.a;
        v56 v56Var = new v56(vleVar, jdfVar, (Executor) u56Var.c.a.get());
        o9d o9dVar = new o9d();
        o9dVar.c = v56Var.f;
        zxd zxdVar = new zxd((byte) 9);
        zxdVar.c = v56.e();
        o9dVar.d = new x3f(zxdVar);
        oy oyVar = new oy(o9dVar, 1);
        Task task = jdfVar.e;
        j4c.c(1, new re1(jdfVar, oyVar, zwe.c, task.isSuccessful() ? (String) task.getResult() : k96.c.a(jdfVar.g), (byte) 3));
        ((AtomicInteger) ((vle) v56Var.d.get()).b).incrementAndGet();
        return v56Var;
    }
}
