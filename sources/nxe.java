// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class nxe {
    public static k26 a() {
        j26 j26Var = (j26) vj7.c().a(j26.class);
        oge ogeVar = j26Var.b;
        ogeVar.getClass();
        c8f c8fVar = j26Var.a;
        k26 k26Var = new k26(ogeVar, c8fVar, (Executor) j26Var.c.a.get());
        sda sdaVar = new sda();
        sdaVar.c = k26Var.f;
        nxd nxdVar = new nxd((byte) 7);
        nxdVar.c = k26.e();
        sdaVar.d = new rye(nxdVar);
        px pxVar = new px(sdaVar, 1);
        Task task = c8fVar.e;
        psb.c(1, new rd1(c8fVar, pxVar, sre.c, task.isSuccessful() ? (String) task.getResult() : x56.c.a(c8fVar.g), (byte) 3));
        ((oge) k26Var.d.get()).b.incrementAndGet();
        return k26Var;
    }
}
