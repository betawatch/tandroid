// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class md3 implements ak5, bk5 {
    public final u66 a;
    public final Context b;
    public final v39 c;
    public final Set d;
    public final Executor e;

    public md3(Context context, String str, Set set, v39 v39Var, Executor executor) {
        this.a = new u66(new rs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = v39Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        dk5 dk5Var = (dk5) this.a.get();
        if (!dk5Var.g(currentTimeMillis)) {
            return 1;
        }
        dk5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? oi0.k(this.b) : true) {
            return Tasks.call(this.e, new ld3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? oi0.k(this.b) : true) {
            Tasks.call(this.e, new ld3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
