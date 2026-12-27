// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rzg {
    public static dc6 a() {
        cc6 cc6Var = (cc6) bu7.c().a(cc6.class);
        zhg zhgVar = cc6Var.b;
        zhgVar.getClass();
        m9h m9hVar = cc6Var.a;
        dc6 dc6Var = new dc6(zhgVar, m9hVar, (Executor) cc6Var.c.a.get());
        ira iraVar = new ira((byte) 22, false);
        iraVar.d = dc6Var.f;
        nof nofVar = new nof((byte) 13);
        nofVar.c = dc6.f();
        iraVar.e = new b0h(nofVar);
        rz rzVar = new rz(iraVar, 1);
        Task task = m9hVar.e;
        kuf.a(1, new cg1(m9hVar, rzVar, dtg.c, task.isSuccessful() ? (String) task.getResult() : sf6.c.a(m9hVar.g), (byte) 3));
        ((AtomicInteger) ((zhg) dc6Var.d.get()).b).incrementAndGet();
        return dc6Var;
    }
}
