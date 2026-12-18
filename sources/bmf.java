// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class bmf {
    public static final Object a(Task task, v16 v16Var) {
        if (!task.isComplete()) {
            ad1 ad1Var = new ad1(1, wbf.a(v16Var));
            ad1Var.s();
            task.addOnCompleteListener(cu3.b, new d99(ad1Var, (byte) 15));
            return ad1Var.q();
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
