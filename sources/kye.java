// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class kye {
    public static e36 a() {
        d36 d36Var = (d36) ok7.c().a(d36.class);
        lhe lheVar = d36Var.b;
        lheVar.getClass();
        b9f b9fVar = d36Var.a;
        e36 e36Var = new e36(lheVar, b9fVar, (Executor) d36Var.c.a.get());
        gea geaVar = new gea();
        geaVar.c = e36Var.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = e36.e();
        geaVar.d = new oze(mydVar);
        dy dyVar = new dy(geaVar, 1);
        Task task = b9fVar.e;
        ttb.c(1, new de1(b9fVar, dyVar, qse.c, task.isSuccessful() ? (String) task.getResult() : r66.c.a(b9fVar.g), (byte) 3));
        ((AtomicInteger) ((lhe) e36Var.d.get()).b).incrementAndGet();
        return e36Var;
    }
}
