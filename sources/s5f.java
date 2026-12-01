// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class s5f {
    public static final Object a(Task task, mt5 mt5Var) {
        if (!task.isComplete()) {
            jb1 jb1Var = new jb1(1, sve.a(mt5Var));
            jb1Var.s();
            task.addOnCompleteListener(up3.b, new ac9(jb1Var, (byte) 16));
            return jb1Var.q();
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
