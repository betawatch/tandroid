// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ug3 implements tr5, ur5 {
    public final ff6 a;
    public final Context b;
    public final ke9 c;
    public final Set d;
    public final Executor e;

    public ug3(Context context, String str, Set set, ke9 ke9Var, Executor executor) {
        this.a = new ff6(new hv2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = ke9Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        wr5 wr5Var = (wr5) this.a.get();
        if (!wr5Var.g(currentTimeMillis)) {
            return 1;
        }
        wr5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? dk0.k(this.b) : true) {
            return Tasks.call(this.e, new tg3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? dk0.k(this.b) : true) {
            Tasks.call(this.e, new tg3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
