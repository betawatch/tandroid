// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pd3 implements dl5, el5 {
    public final z76 a;
    public final Context b;
    public final v49 c;
    public final Set d;
    public final Executor e;

    public pd3(Context context, String str, Set set, v49 v49Var, Executor executor) {
        this.a = new z76(new vs2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = v49Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        gl5 gl5Var = (gl5) this.a.get();
        if (!gl5Var.g(currentTimeMillis)) {
            return 1;
        }
        gl5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            return Tasks.call(this.e, new od3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            Tasks.call(this.e, new od3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
