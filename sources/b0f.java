// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class b0f {
    public static p36 a() {
        o36 o36Var = (o36) al7.c().a(o36.class);
        bje bjeVar = o36Var.b;
        bjeVar.getClass();
        qaf qafVar = o36Var.a;
        p36 p36Var = new p36(bjeVar, qafVar, (Executor) o36Var.c.a.get());
        ofa ofaVar = new ofa();
        ofaVar.c = p36Var.f;
        c0e c0eVar = new c0e((byte) 7);
        c0eVar.c = p36.e();
        ofaVar.d = new f1f(c0eVar);
        ey eyVar = new ey(ofaVar, 1);
        Task task = qafVar.e;
        wub.c(1, new ee1(qafVar, eyVar, gue.c, task.isSuccessful() ? (String) task.getResult() : c76.c.a(qafVar.g), (byte) 3));
        ((AtomicInteger) ((bje) p36Var.d.get()).b).incrementAndGet();
        return p36Var;
    }
}
