// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class a9f {
    public static final Object a(Task task, yv5 yv5Var) {
        if (!task.isComplete()) {
            gc1 gc1Var = new gc1(1, zye.a(yv5Var));
            gc1Var.s();
            task.addOnCompleteListener(wq3.b, new tf8(gc1Var, (byte) 25));
            return gc1Var.q();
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
