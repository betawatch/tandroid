// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class t5f {
    public static final Object a(Task task, lt5 lt5Var) {
        if (!task.isComplete()) {
            jb1 jb1Var = new jb1(1, tve.a(lt5Var));
            jb1Var.s();
            task.addOnCompleteListener(tp3.b, new bc9(jb1Var, (byte) 16));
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
