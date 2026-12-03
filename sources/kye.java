// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class kye {
    public static g36 a() {
        f36 f36Var = (f36) pk7.c().a(f36.class);
        lhe lheVar = f36Var.b;
        lheVar.getClass();
        b9f b9fVar = f36Var.a;
        g36 g36Var = new g36(lheVar, b9fVar, (Executor) f36Var.c.a.get());
        hea heaVar = new hea();
        heaVar.c = g36Var.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = g36.e();
        heaVar.d = new oze(mydVar);
        ey eyVar = new ey(heaVar, 1);
        Task task = b9fVar.e;
        zzb.c(1, new ee1(b9fVar, eyVar, qse.c, task.isSuccessful() ? (String) task.getResult() : t66.c.a(b9fVar.g), (byte) 3));
        ((AtomicInteger) ((lhe) g36Var.d.get()).b).incrementAndGet();
        return g36Var;
    }
}
