// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class b2i {
    public static x26 a() {
        w26 w26Var = (w26) xj7.c().a(w26.class);
        pjh pjhVar = w26Var.b;
        pjhVar.getClass();
        bbi bbiVar = w26Var.a;
        x26 x26Var = new x26(pjhVar, bbiVar, (Executor) w26Var.c.a.get());
        sca scaVar = new sca((byte) 24, false);
        scaVar.d = x26Var.f;
        r7g r7gVar = new r7g();
        r7gVar.b = x26.i();
        scaVar.e = new q1i(r7gVar);
        yy yyVar = new yy(scaVar, 1);
        Task task = bbiVar.e;
        emg.a(1, new fe1(bbiVar, yyVar, suh.c, task.isSuccessful() ? (String) task.getResult() : j66.c.a(bbiVar.g), (byte) 3));
        ((AtomicInteger) ((pjh) x26Var.d.get()).b).incrementAndGet();
        return x26Var;
    }
}
