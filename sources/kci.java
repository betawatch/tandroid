// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class kci {
    public static final Object a(Task task, vt5 vt5Var) {
        if (!task.isComplete()) {
            xb1 xb1Var = new xb1(1, c1i.a(vt5Var));
            xb1Var.s();
            task.addOnCompleteListener(nq3.b, new ina((Object) xb1Var, (byte) 5));
            return xb1Var.q();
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
