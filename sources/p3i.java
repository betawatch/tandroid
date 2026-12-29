// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class p3i {
    public static final Object a(Task task, fx5 fx5Var) {
        if (!task.isComplete()) {
            mc1 mc1Var = new mc1(1, ish.a(fx5Var));
            mc1Var.s();
            task.addOnCompleteListener(ds3.b, new whe(mc1Var, (byte) 0));
            return mc1Var.q();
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
