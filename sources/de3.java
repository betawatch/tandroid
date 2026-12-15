// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class de3 implements bm5, cm5 {
    public final y86 a;
    public final Context b;
    public final b69 c;
    public final Set d;
    public final Executor e;

    public de3(Context context, String str, Set set, b69 b69Var, Executor executor) {
        this.a = new y86(new ht2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = b69Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        em5 em5Var = (em5) this.a.get();
        if (!em5Var.g(currentTimeMillis)) {
            return 1;
        }
        em5Var.e();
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
