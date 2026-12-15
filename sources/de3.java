// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class de3 implements yl5, zl5 {
    public final v86 a;
    public final Context b;
    public final x59 c;
    public final Set d;
    public final Executor e;

    public de3(Context context, String str, Set set, x59 x59Var, Executor executor) {
        this.a = new v86(new ht2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = x59Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        bm5 bm5Var = (bm5) this.a.get();
        if (!bm5Var.g(currentTimeMillis)) {
            return 1;
        }
        bm5Var.e();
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
