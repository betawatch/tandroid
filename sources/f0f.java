// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class f0f {
    public static u36 a() {
        t36 t36Var = (t36) gl7.c().a(t36.class);
        gje gjeVar = t36Var.b;
        gjeVar.getClass();
        waf wafVar = t36Var.a;
        u36 u36Var = new u36(gjeVar, wafVar, (Executor) t36Var.c.a.get());
        zfa zfaVar = new zfa();
        zfaVar.c = u36Var.f;
        g0e g0eVar = new g0e((byte) 7);
        g0eVar.c = u36.e();
        zfaVar.d = new j1f(g0eVar);
        jy jyVar = new jy(zfaVar, 1);
        Task task = wafVar.e;
        pvb.c(1, new je1(wafVar, jyVar, lue.c, task.isSuccessful() ? (String) task.getResult() : h76.c.a(wafVar.g), (byte) 3));
        ((AtomicInteger) ((gje) u36Var.d.get()).b).incrementAndGet();
        return u36Var;
    }
}
