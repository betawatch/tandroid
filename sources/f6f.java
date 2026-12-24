// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class f6f {
    public static k66 a() {
        j66 j66Var = (j66) eo7.c().a(j66.class);
        hpe hpeVar = j66Var.b;
        hpeVar.getClass();
        vgf vgfVar = j66Var.a;
        k66 k66Var = new k66(hpeVar, vgfVar, (Executor) j66Var.c.a.get());
        xcd xcdVar = new xcd();
        xcdVar.c = k66Var.f;
        b0e b0eVar = new b0e((byte) 10);
        b0eVar.c = k66.f();
        xcdVar.d = new j7f(b0eVar);
        oy oyVar = new oy(xcdVar, 1);
        Task task = vgfVar.e;
        m0c.c(1, new ne1(vgfVar, oyVar, l0f.c, task.isSuccessful() ? (String) task.getResult() : z96.c.a(vgfVar.g), (byte) 3));
        ((AtomicInteger) ((hpe) k66Var.d.get()).b).incrementAndGet();
        return k66Var;
    }
}
