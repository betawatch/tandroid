// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tb3 implements th5, uh5 {
    public final n46 a;
    public final Context b;
    public final k09 c;
    public final Set d;
    public final Executor e;

    public tb3(Context context, String str, Set set, k09 k09Var, Executor executor) {
        this.a = new n46(new gr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = k09Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        wh5 wh5Var = (wh5) this.a.get();
        if (!wh5Var.g(currentTimeMillis)) {
            return 1;
        }
        wh5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? lh0.j(this.b) : true) {
            return Tasks.call(this.e, new sb3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? lh0.j(this.b) : true) {
            Tasks.call(this.e, new sb3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
