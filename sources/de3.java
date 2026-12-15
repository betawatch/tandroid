// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class de3 implements dm5, em5 {
    public final a96 a;
    public final Context b;
    public final d69 c;
    public final Set d;
    public final Executor e;

    public de3(Context context, String str, Set set, d69 d69Var, Executor executor) {
        this.a = new a96(new ht2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = d69Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        gm5 gm5Var = (gm5) this.a.get();
        if (!gm5Var.g(currentTimeMillis)) {
            return 1;
        }
        gm5Var.e();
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
