// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dyg {
    public static bc6 a() {
        ac6 ac6Var = (ac6) nt7.c().a(ac6.class);
        kgg kggVar = ac6Var.b;
        kggVar.getClass();
        x7h x7hVar = ac6Var.a;
        bc6 bc6Var = new bc6(kggVar, x7hVar, (Executor) ac6Var.c.a.get());
        jqa jqaVar = new jqa((byte) 22, false);
        jqaVar.d = bc6Var.f;
        ymf ymfVar = new ymf((byte) 13);
        ymfVar.c = bc6.f();
        jqaVar.e = new myg(ymfVar);
        rz rzVar = new rz(jqaVar, 1);
        Task task = x7hVar.e;
        vsf.a(1, new bg1(x7hVar, rzVar, org.c, task.isSuccessful() ? (String) task.getResult() : qf6.c.a(x7hVar.g), (byte) 3));
        ((AtomicInteger) ((kgg) bc6Var.d.get()).b).incrementAndGet();
        return bc6Var;
    }
}
