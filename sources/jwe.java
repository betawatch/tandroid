// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class jwe {
    public static n16 a() {
        m16 m16Var = (m16) ui7.c().a(m16.class);
        kfe kfeVar = m16Var.b;
        kfeVar.getClass();
        z6f z6fVar = m16Var.a;
        n16 n16Var = new n16(kfeVar, z6fVar, (Executor) m16Var.c.a.get());
        nca ncaVar = new nca();
        ncaVar.c = n16Var.f;
        jwd jwdVar = new jwd((byte) 7);
        jwdVar.c = n16.e();
        ncaVar.d = new oxe(jwdVar);
        qx qxVar = new qx(ncaVar, 1);
        Task task = z6fVar.e;
        irb.c(1, new fd1(z6fVar, qxVar, pqe.c, task.isSuccessful() ? (String) task.getResult() : a56.c.a(z6fVar.g), (byte) 2));
        ((kfe) n16Var.d.get()).b.incrementAndGet();
        return n16Var;
    }
}
