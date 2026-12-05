// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gd3 implements uj5, vj5 {
    public final p66 a;
    public final Context b;
    public final m39 c;
    public final Set d;
    public final Executor e;

    public gd3(Context context, String str, Set set, m39 m39Var, Executor executor) {
        this.a = new p66(new ns2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = m39Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        xj5 xj5Var = (xj5) this.a.get();
        if (!xj5Var.g(currentTimeMillis)) {
            return 1;
        }
        xj5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ji0.k(this.b) : true) {
            return Tasks.call(this.e, new fd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ji0.k(this.b) : true) {
            Tasks.call(this.e, new fd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
