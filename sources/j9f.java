// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class j9f {
    public static final Object a(Task task, zv5 zv5Var) {
        if (!task.isComplete()) {
            gc1 gc1Var = new gc1(1, ize.a(zv5Var));
            gc1Var.s();
            task.addOnCompleteListener(xq3.b, new wl8(gc1Var, (byte) 22));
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
