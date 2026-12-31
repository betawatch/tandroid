// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jc3 implements cj5, dj5 {
    public final w56 a;
    public final Context b;
    public final x19 c;
    public final Set d;
    public final Executor e;

    public jc3(Context context, String str, Set set, x19 x19Var, Executor executor) {
        this.a = new w56(new dr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = x19Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        fj5 fj5Var = (fj5) this.a.get();
        if (!fj5Var.g(currentTimeMillis)) {
            return 1;
        }
        fj5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ej0.k(this.b) : true) {
            return Tasks.call(this.e, new ic3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ej0.k(this.b) : true) {
            Tasks.call(this.e, new ic3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
