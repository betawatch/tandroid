// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class udi {
    public static final Object a(Task task, xr5 xr5Var) {
        if (!task.isComplete()) {
            rb1 rb1Var = new rb1(1, f1i.a(xr5Var));
            rb1Var.s();
            task.addOnCompleteListener(ep3.b, new dk8(rb1Var, (byte) 25));
            return rb1Var.q();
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
