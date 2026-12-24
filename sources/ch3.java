// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ch3 implements cs5, ds5 {
    public final nf6 a;
    public final Context b;
    public final ne9 c;
    public final Set d;
    public final Executor e;

    public ch3(Context context, String str, Set set, ne9 ne9Var, Executor executor) {
        this.a = new nf6(new pv2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = ne9Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        fs5 fs5Var = (fs5) this.a.get();
        if (!fs5Var.g(currentTimeMillis)) {
            return 1;
        }
        fs5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? gk0.k(this.b) : true) {
            return Tasks.call(this.e, new bh3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? gk0.k(this.b) : true) {
            Tasks.call(this.e, new bh3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
