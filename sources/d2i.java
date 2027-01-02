// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d2i {
    public static u06 a() {
        t06 t06Var = (t06) ih7.c().a(t06.class);
        ijh ijhVar = t06Var.b;
        ijhVar.getClass();
        vai vaiVar = t06Var.a;
        u06 u06Var = new u06(ijhVar, vaiVar, (Executor) t06Var.c.a.get());
        m7g m7gVar = new m7g((byte) 25, false);
        m7gVar.d = u06Var.f;
        f8a f8aVar = new f8a();
        f8aVar.b = u06.i();
        m7gVar.e = new j1i(f8aVar);
        xy xyVar = new xy(m7gVar, 1);
        Task task = vaiVar.e;
        zlg.a(1, new zd1(vaiVar, xyVar, luh.c, task.isSuccessful() ? (String) task.getResult() : e46.c.a(vaiVar.g), (byte) 3));
        ((AtomicInteger) ((ijh) u06Var.d.get()).b).incrementAndGet();
        return u06Var;
    }
}
