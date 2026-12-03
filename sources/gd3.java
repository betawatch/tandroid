// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gd3 implements kj5, lj5 {
    public final e66 a;
    public final Context b;
    public final e29 c;
    public final Set d;
    public final Executor e;

    public gd3(Context context, String str, Set set, e29 e29Var, Executor executor) {
        this.a = new e66(new ms2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = e29Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        nj5 nj5Var = (nj5) this.a.get();
        if (!nj5Var.g(currentTimeMillis)) {
            return 1;
        }
        nj5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ii0.k(this.b) : true) {
            return Tasks.call(this.e, new fd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ii0.k(this.b) : true) {
            Tasks.call(this.e, new fd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
