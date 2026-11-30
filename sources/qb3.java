// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qb3 implements pg5, qg5 {
    public final k36 a;
    public final Context b;
    public final bz8 c;
    public final Set d;
    public final Executor e;

    public qb3(Context context, String str, Set set, bz8 bz8Var, Executor executor) {
        this.a = new k36(new fr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = bz8Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        sg5 sg5Var = (sg5) this.a.get();
        if (!sg5Var.g(currentTimeMillis)) {
            return 1;
        }
        sg5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? lh0.j(this.b) : true) {
            return Tasks.call(this.e, new pb3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? lh0.j(this.b) : true) {
            Tasks.call(this.e, new pb3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
