// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class cff {
    public static ic6 a() {
        hc6 hc6Var = (hc6) rt7.c().a(hc6.class);
        kxe kxeVar = hc6Var.b;
        kxeVar.getClass();
        xof xofVar = hc6Var.a;
        ic6 ic6Var = new ic6(kxeVar, xofVar, (Executor) hc6Var.c.a.get());
        fld fldVar = new fld((byte) 21, false);
        fldVar.d = ic6Var.f;
        x3e x3eVar = new x3e((byte) 13);
        x3eVar.c = ic6.f();
        fldVar.e = new mff(x3eVar);
        tz tzVar = new tz(fldVar, 1);
        Task task = xofVar.e;
        u9e.a(1, new gg1(xofVar, tzVar, o8f.c, task.isSuccessful() ? (String) task.getResult() : xf6.c.a(xofVar.g), (byte) 3));
        ((AtomicInteger) ((kxe) ic6Var.d.get()).b).incrementAndGet();
        return ic6Var;
    }
}
