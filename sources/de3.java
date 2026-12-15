// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class de3 implements am5, bm5 {
    public final x86 a;
    public final Context b;
    public final a69 c;
    public final Set d;
    public final Executor e;

    public de3(Context context, String str, Set set, a69 a69Var, Executor executor) {
        this.a = new x86(new ht2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = a69Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        dm5 dm5Var = (dm5) this.a.get();
        if (!dm5Var.g(currentTimeMillis)) {
            return 1;
        }
        dm5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            return Tasks.call(this.e, new ce3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            Tasks.call(this.e, new ce3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
