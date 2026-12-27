// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class nx6 {
    public static volatile kv3 a;
    public static volatile kv3 b;
    public static final oc c = new oc(1);

    public static kv3 a() {
        if (b == null) {
            synchronized (nx6.class) {
                if (b == null) {
                    b = new kv3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static kv3 b() {
        if (a == null) {
            synchronized (nx6.class) {
                if (a == null) {
                    a = new kv3("mapNetwork", true);
                }
            }
        }
        return a;
    }

    public static Task c(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        wy2 wy2Var = new wy2((Object) taskCompletionSource, (Object) new AtomicBoolean(false), (Object) cancellationTokenSource, (byte) 1);
        oc ocVar = c;
        task.continueWithTask(ocVar, wy2Var);
        task2.continueWithTask(ocVar, wy2Var);
        return taskCompletionSource.getTask();
    }
}
