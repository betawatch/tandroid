// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class f3f {
    public static y56 a() {
        x56 x56Var = (x56) cn7.c().a(x56.class);
        zle zleVar = x56Var.b;
        zleVar.getClass();
        ndf ndfVar = x56Var.a;
        y56 y56Var = new y56(zleVar, ndfVar, (Executor) x56Var.c.a.get());
        s9d s9dVar = new s9d();
        s9dVar.c = y56Var.f;
        dyd dydVar = new dyd((byte) 9);
        dydVar.c = y56.e();
        s9dVar.d = new b4f(dydVar);
        oy oyVar = new oy(s9dVar, 1);
        Task task = ndfVar.e;
        n4c.c(1, new re1(ndfVar, oyVar, dxe.c, task.isSuccessful() ? (String) task.getResult() : n96.c.a(ndfVar.g), (byte) 3));
        ((AtomicInteger) ((zle) y56Var.d.get()).b).incrementAndGet();
        return y56Var;
    }
}
