// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nc3 implements qi5, ri5 {
    public final k56 a;
    public final Context b;
    public final o19 c;
    public final Set d;
    public final Executor e;

    public nc3(Context context, String str, Set set, o19 o19Var, Executor executor) {
        this.a = new k56(new zr2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = o19Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        ti5 ti5Var = (ti5) this.a.get();
        if (!ti5Var.g(currentTimeMillis)) {
            return 1;
        }
        ti5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? vh0.k(this.b) : true) {
            return Tasks.call(this.e, new mc3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? vh0.k(this.b) : true) {
            Tasks.call(this.e, new mc3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
