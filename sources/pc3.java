// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pc3 implements kh5, lh5 {
    public final f46 a;
    public final Context b;
    public final kz8 c;
    public final Set d;
    public final Executor e;

    public pc3(Context context, String str, Set set, kz8 kz8Var, Executor executor) {
        this.a = new f46(new cs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = kz8Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        nh5 nh5Var = (nh5) this.a.get();
        if (!nh5Var.g(currentTimeMillis)) {
            return 1;
        }
        nh5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? li0.j(this.b) : true) {
            return Tasks.call(this.e, new oc3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? li0.j(this.b) : true) {
            Tasks.call(this.e, new oc3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
