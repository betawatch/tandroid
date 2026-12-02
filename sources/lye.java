// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class lye {
    public static f36 a() {
        e36 e36Var = (e36) pk7.c().a(e36.class);
        mhe mheVar = e36Var.b;
        mheVar.getClass();
        c9f c9fVar = e36Var.a;
        f36 f36Var = new f36(mheVar, c9fVar, (Executor) e36Var.c.a.get());
        hea heaVar = new hea();
        heaVar.c = f36Var.f;
        nyd nydVar = new nyd((byte) 7);
        nydVar.c = f36.e();
        heaVar.d = new pze(nydVar);
        dy dyVar = new dy(heaVar, 1);
        Task task = c9fVar.e;
        utb.c(1, new de1(c9fVar, dyVar, rse.c, task.isSuccessful() ? (String) task.getResult() : s66.c.a(c9fVar.g), (byte) 3));
        ((AtomicInteger) ((mhe) f36Var.d.get()).b).incrementAndGet();
        return f36Var;
    }
}
