// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class h3f {
    public static final Object a(Task task, hs5 hs5Var) {
        if (!task.isComplete()) {
            xb1 xb1Var = new xb1(1, hte.a(hs5Var));
            xb1Var.s();
            task.addOnCompleteListener(up3.b, new n33(xb1Var));
            return xb1Var.q();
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
