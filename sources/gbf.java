// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gbf {
    public static final Object a(Task task, vw5 vw5Var) {
        if (!task.isComplete()) {
            jc1 jc1Var = new jc1(1, d1f.a(vw5Var));
            jc1Var.s();
            task.addOnCompleteListener(mr3.b, new zz8(jc1Var, (byte) 18));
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
