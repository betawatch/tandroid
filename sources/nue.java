// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class nue {
    public static f16 a() {
        e16 e16Var = (e16) ni7.c().a(e16.class);
        eee eeeVar = e16Var.b;
        eeeVar.getClass();
        s5f s5fVar = e16Var.a;
        f16 f16Var = new f16(eeeVar, s5fVar, (Executor) e16Var.c.a.get());
        nba nbaVar = new nba();
        nbaVar.c = f16Var.f;
        dvd dvdVar = new dvd((byte) 7);
        dvdVar.c = f16.e();
        nbaVar.d = new hwe(dvdVar);
        ry ryVar = new ry(nbaVar, 1);
        Task task = s5fVar.e;
        yqb.c(1, new ee1(s5fVar, ryVar, jpe.c, task.isSuccessful() ? (String) task.getResult() : s46.c.a(s5fVar.g), (byte) 2));
        ((eee) f16Var.d.get()).b.incrementAndGet();
        return f16Var;
    }
}
