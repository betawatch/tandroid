// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class oef {
    public static final Object a(Task task, ix5 ix5Var) {
        if (!task.isComplete()) {
            gc1 gc1Var = new gc1(1, l4f.a(ix5Var));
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
