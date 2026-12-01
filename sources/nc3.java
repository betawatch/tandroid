// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nc3 implements ri5, si5 {
    public final l56 a;
    public final Context b;
    public final n19 c;
    public final Set d;
    public final Executor e;

    public nc3(Context context, String str, Set set, n19 n19Var, Executor executor) {
        this.a = new l56(new zr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = n19Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        ui5 ui5Var = (ui5) this.a.get();
        if (!ui5Var.g(currentTimeMillis)) {
            return 1;
        }
        ui5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? vh0.k(this.b) : true) {
            return Tasks.call(this.e, new mc3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? vh0.k(this.b) : true) {
            Tasks.call(this.e, new mc3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
