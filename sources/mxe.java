// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class mxe {
    public static l26 a() {
        k26 k26Var = (k26) vj7.c().a(k26.class);
        nge ngeVar = k26Var.b;
        ngeVar.getClass();
        b8f b8fVar = k26Var.a;
        l26 l26Var = new l26(ngeVar, b8fVar, (Executor) k26Var.c.a.get());
        rda rdaVar = new rda();
        rdaVar.c = l26Var.f;
        mxd mxdVar = new mxd((byte) 7);
        mxdVar.c = l26.e();
        rdaVar.d = new qye(mxdVar);
        px pxVar = new px(rdaVar, 1);
        Task task = b8fVar.e;
        nsb.c(1, new rd1(b8fVar, pxVar, rre.c, task.isSuccessful() ? (String) task.getResult() : y56.c.a(b8fVar.g), (byte) 3));
        ((nge) l26Var.d.get()).b.incrementAndGet();
        return l26Var;
    }
}
