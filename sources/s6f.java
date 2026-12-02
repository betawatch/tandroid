// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
