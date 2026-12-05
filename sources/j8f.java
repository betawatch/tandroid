// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class j8f {
    public static final Object a(Task task, ou5 ou5Var) {
        if (!task.isComplete()) {
            wb1 wb1Var = new wb1(1, hye.a(ou5Var));
            wb1Var.s();
            task.addOnCompleteListener(pq3.b, new e43(wb1Var));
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
