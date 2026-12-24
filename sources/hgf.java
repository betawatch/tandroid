// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hgf {
    public static lc6 a() {
        kc6 kc6Var = (kc6) fu7.c().a(kc6.class);
        tye tyeVar = kc6Var.b;
        tyeVar.getClass();
        gqf gqfVar = kc6Var.a;
        lc6 lc6Var = new lc6(tyeVar, gqfVar, (Executor) kc6Var.c.a.get());
        omd omdVar = new omd((byte) 21, false);
        omdVar.d = lc6Var.f;
        g5e g5eVar = new g5e((byte) 13);
        g5eVar.c = lc6.f();
        omdVar.e = new vgf(g5eVar);
        tz tzVar = new tz(omdVar, 1);
        Task task = gqfVar.e;
        ide.a(1, new ig1(gqfVar, tzVar, x9f.c, task.isSuccessful() ? (String) task.getResult() : ag6.c.a(gqfVar.g), (byte) 3));
        ((AtomicInteger) ((tye) lc6Var.d.get()).b).incrementAndGet();
        return lc6Var;
    }
}
