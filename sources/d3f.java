// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class d3f {
    public static w56 a() {
        v56 v56Var = (v56) an7.c().a(v56.class);
        xle xleVar = v56Var.b;
        xleVar.getClass();
        ldf ldfVar = v56Var.a;
        w56 w56Var = new w56(xleVar, ldfVar, (Executor) v56Var.c.a.get());
        q9d q9dVar = new q9d();
        q9dVar.c = w56Var.f;
        byd bydVar = new byd((byte) 9);
        bydVar.c = w56.e();
        q9dVar.d = new z3f(bydVar);
        oy oyVar = new oy(q9dVar, 1);
        Task task = ldfVar.e;
        l4c.c(1, new re1(ldfVar, oyVar, bxe.c, task.isSuccessful() ? (String) task.getResult() : l96.c.a(ldfVar.g), (byte) 3));
        ((AtomicInteger) ((xle) w56Var.d.get()).b).incrementAndGet();
        return w56Var;
    }
}
