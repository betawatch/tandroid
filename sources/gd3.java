// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gd3 implements lj5, mj5 {
    public final f66 a;
    public final Context b;
    public final f29 c;
    public final Set d;
    public final Executor e;

    public gd3(Context context, String str, Set set, f29 f29Var, Executor executor) {
        this.a = new f66(new ms2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = f29Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        oj5 oj5Var = (oj5) this.a.get();
        if (!oj5Var.g(currentTimeMillis)) {
            return 1;
        }
        oj5Var.e();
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
