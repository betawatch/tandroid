// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class k7h {
    public static final Object a(Task task, s26 s26Var) {
        if (!task.isComplete()) {
            sd1 sd1Var = new sd1(1, hwg.a(s26Var));
            sd1Var.s();
            task.addOnCompleteListener(cv3.b, new zk8(sd1Var, (byte) 26));
            return sd1Var.q();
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
