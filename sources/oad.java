// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class oad implements Continuation {
    public static /* synthetic */ void b() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void c(int i, int i2, Throwable th) {
        throw new zzdm(i, i2, th);
    }

    public static /* synthetic */ void d(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void e(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void f(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void g(Throwable th) {
        throw new ks2(th);
    }

    public static /* synthetic */ void h() {
        throw new zzsw("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void i(String str) {
        throw new aje(str);
    }

    public static /* synthetic */ void j(String str) {
        throw new zzsx(str);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task forException;
        String message;
        task.getClass();
        xg4 xg4Var = xg4.e;
        boolean isSuccessful = task.isSuccessful();
        vi0 vi0Var = ofd.b;
        if (isSuccessful) {
            vi0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(xg4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(vi0Var.b, vi0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null || ymb.f(0, 2, message, "test_number_token is invalid") < 0) {
            forException = Tasks.forException(new cm4(exception instanceof bp ? ((bp) exception).getStatus().a : 55501, "Failed to fetch the Verification Support Info"));
        } else {
            vi0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new cm4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        }
        forException.getClass();
        return forException;
    }
}
