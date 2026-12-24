// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class oof {
    public static final Object a(Task task, c36 c36Var) {
        if (!task.isComplete()) {
            zd1 zd1Var = new zd1(1, jef.a(c36Var));
            zd1Var.s();
            task.addOnCompleteListener(jv3.b, new r39(zd1Var, (byte) 19));
            return zd1Var.q();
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
