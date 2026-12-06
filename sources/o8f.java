// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class o8f {
    public static final Object a(Task task, vu5 vu5Var) {
        if (!task.isComplete()) {
            bc1 bc1Var = new bc1(1, lye.a(vu5Var));
            bc1Var.s();
            task.addOnCompleteListener(uq3.b, new n59(bc1Var, (byte) 19));
            return bc1Var.q();
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
