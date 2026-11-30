// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class v2f {
    public static final Object a(Task task, mr5 mr5Var) {
        if (!task.isComplete()) {
            xa1 xa1Var = new xa1(1, use.a(mr5Var));
            xa1Var.s();
            task.addOnCompleteListener(xo3.b, new r29(xa1Var, (byte) 18));
            return xa1Var.q();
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
