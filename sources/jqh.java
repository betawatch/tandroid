// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class jqh {
    public static f66 a() {
        e66 e66Var = (e66) ym7.c().a(e66.class);
        h8h h8hVar = e66Var.b;
        h8hVar.getClass();
        uzh uzhVar = e66Var.a;
        f66 f66Var = new f66(h8hVar, uzhVar, (Executor) e66Var.c.a.get());
        ewf ewfVar = new ewf((byte) 23, false);
        ewfVar.d = f66Var.f;
        y7g y7gVar = new y7g((byte) 18);
        y7gVar.c = f66.f();
        ewfVar.e = new iqh(y7gVar);
        cz czVar = new cz(ewfVar, 1);
        Task task = uzhVar.e;
        fhg.a(1, new te1(uzhVar, czVar, kjh.c, task.isSuccessful() ? (String) task.getResult() : q96.c.a(uzhVar.g), (byte) 3));
        ((AtomicInteger) ((h8h) f66Var.d.get()).b).incrementAndGet();
        return f66Var;
    }
}
