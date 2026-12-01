// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class mmd {
    public static Task a(BasePendingResult basePendingResult, cb8 cb8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new qdd(basePendingResult, taskCompletionSource, cb8Var));
        return taskCompletionSource.getTask();
    }
}
