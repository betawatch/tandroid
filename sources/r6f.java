// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class r6f {
    public static final Object a(Task task, fu5 fu5Var) {
        if (!task.isComplete()) {
            vb1 vb1Var = new vb1(1, qwe.a(fu5Var));
            vb1Var.s();
            task.addOnCompleteListener(oq3.b, new fw8(vb1Var, (byte) 18));
            return vb1Var.q();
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
