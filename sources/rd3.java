// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rd3 implements el5, fl5 {
    public final b86 a;
    public final Context b;
    public final g59 c;
    public final Set d;
    public final Executor e;

    public rd3(Context context, String str, Set set, g59 g59Var, Executor executor) {
        this.a = new b86(new ws2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = g59Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        hl5 hl5Var = (hl5) this.a.get();
        if (!hl5Var.g(currentTimeMillis)) {
            return 1;
        }
        hl5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ti0.k(this.b) : true) {
            return Tasks.call(this.e, new qd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ti0.k(this.b) : true) {
            Tasks.call(this.e, new qd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
