// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class pef {
    public static final Object a(Task task, ix5 ix5Var) {
        if (!task.isComplete()) {
            gc1 gc1Var = new gc1(1, m4f.a(ix5Var));
            gc1Var.s();
            task.addOnCompleteListener(qr3.b, new oq9(gc1Var, (byte) 10));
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
