// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ibf {
    public static final Object a(Task task, ww5 ww5Var) {
        if (!task.isComplete()) {
            jc1 jc1Var = new jc1(1, f1f.a(ww5Var));
            jc1Var.s();
            task.addOnCompleteListener(nr3.b, new a09(jc1Var, (byte) 18));
            return jc1Var.q();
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
