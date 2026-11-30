// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class o4f {
    public static final Object a(Task task, ps5 ps5Var) {
        if (!task.isComplete()) {
            xa1 xa1Var = new xa1(1, pue.a(ps5Var));
            xa1Var.s();
            task.addOnCompleteListener(ap3.b, new r23(xa1Var));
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
