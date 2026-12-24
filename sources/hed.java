// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class hed implements Continuation {
    public static /* synthetic */ void b() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void c(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void d(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void e(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void f(Throwable th) {
        throw new is2(th);
    }

    public static /* synthetic */ void g(String str) {
        throw new xme(str);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task forException;
        String message;
        task.getClass();
        xg4 xg4Var = xg4.e;
        boolean isSuccessful = task.isSuccessful();
        vi0 vi0Var = ljd.b;
        if (isSuccessful) {
            vi0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(xg4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(vi0Var.b, vi0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null || jpb.f(0, 2, message, "test_number_token is invalid") < 0) {
            forException = Tasks.forException(new zl4(exception instanceof bp ? ((bp) exception).getStatus().a : 55501, "Failed to fetch the Verification Support Info"));
        } else {
            vi0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new zl4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        }
        forException.getClass();
        return forException;
    }
}
