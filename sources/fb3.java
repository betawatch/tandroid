// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fb3 implements gh5, hh5 {
    public final r36 a;
    public final Context b;
    public final oy8 c;
    public final Set d;
    public final Executor e;

    public fb3(Context context, String str, Set set, oy8 oy8Var, Executor executor) {
        this.a = new r36(new hq2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = oy8Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        jh5 jh5Var = (jh5) this.a.get();
        if (!jh5Var.g(currentTimeMillis)) {
            return 1;
        }
        jh5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? dj0.s(this.b) : true) {
            return Tasks.call(this.e, new eb3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? dj0.s(this.b) : true) {
            Tasks.call(this.e, new eb3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
