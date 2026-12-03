// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class s6f {
    public static final Object a(Task task, gu5 gu5Var) {
        if (!task.isComplete()) {
            vb1 vb1Var = new vb1(1, rwe.a(gu5Var));
            vb1Var.s();
            task.addOnCompleteListener(oq3.b, new gw8(vb1Var, (byte) 18));
            return vb1Var.q();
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
