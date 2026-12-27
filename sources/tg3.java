// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tg3 implements rr5, sr5 {
    public final df6 a;
    public final Context b;
    public final kd9 c;
    public final Set d;
    public final Executor e;

    public tg3(Context context, String str, Set set, kd9 kd9Var, Executor executor) {
        this.a = new df6(new gv2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = kd9Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        ur5 ur5Var = (ur5) this.a.get();
        if (!ur5Var.g(currentTimeMillis)) {
            return 1;
        }
        ur5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? dk0.k(this.b) : true) {
            return Tasks.call(this.e, new sg3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? dk0.k(this.b) : true) {
            Tasks.call(this.e, new sg3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
