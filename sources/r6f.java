// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class r6f {
    public static final Object a(Task task, hu5 hu5Var) {
        if (!task.isComplete()) {
            wb1 wb1Var = new wb1(1, qwe.a(hu5Var));
            wb1Var.s();
            task.addOnCompleteListener(pq3.b, new gw8(wb1Var, (byte) 18));
            return wb1Var.q();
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
