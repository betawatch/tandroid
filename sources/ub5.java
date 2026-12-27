// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ub5 {
    public final Context a;
    public final String b;
    public final v00 c;
    public final zp d;
    public final wp e;
    public final gq f;
    public final Looper g;
    public final int h;
    public final icf i;
    public final nkb j;
    public final ac5 k;

    public ub5(Context context, zp zpVar, wp wpVar, tb5 tb5Var) {
        t2h.i(context, "Null context is not permitted.");
        t2h.i(zpVar, "Api must not be null.");
        t2h.i(tb5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        t2h.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String attributionTag = (i < 30 || i < 30) ? null : context.getAttributionTag();
        this.b = attributionTag;
        this.c = i >= 31 ? new v00(context.getAttributionSource()) : null;
        this.d = zpVar;
        this.e = wpVar;
        this.g = tb5Var.b;
        this.f = new gq(zpVar, wpVar, attributionTag);
        this.i = new icf(this);
        ac5 e = ac5.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = tb5Var.a;
        mp9 mp9Var = e.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(7, this));
    }

    public final fa7 a() {
        fa7 fa7Var = new fa7((byte) 28);
        Set set = Collections.EMPTY_SET;
        ru ruVar = (ru) fa7Var.b;
        if (ruVar == null) {
            ruVar = new ru(0);
            fa7Var.b = ruVar;
        }
        ruVar.addAll(set);
        Context context = this.a;
        fa7Var.d = context.getClass().getName();
        fa7Var.c = context.getPackageName();
        return fa7Var;
    }

    public final Task b(ts4 ts4Var) {
        t2h.i(((scf) ts4Var.b).a.b, "Listener has already been released.");
        y4b y4bVar = (y4b) ts4Var.c;
        t2h.i((wk6) y4bVar.b, "Listener has already been released.");
        scf scfVar = (scf) ts4Var.b;
        ac5 ac5Var = this.k;
        ac5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ac5Var.c(taskCompletionSource, scfVar.d, this);
        qcf qcfVar = new qcf(new ddf(new rcf(scfVar, y4bVar), taskCompletionSource), ac5Var.r.get(), this);
        mp9 mp9Var = ac5Var.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(8, qcfVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(wk6 wk6Var, int i) {
        t2h.i(wk6Var, "Listener key cannot be null.");
        ac5 ac5Var = this.k;
        ac5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ac5Var.c(taskCompletionSource, i, this);
        qcf qcfVar = new qcf(new ddf(wk6Var, taskCompletionSource), ac5Var.r.get(), this);
        mp9 mp9Var = ac5Var.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(13, qcfVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, cj0 cj0Var) {
        cj0Var.l();
        ac5 ac5Var = this.k;
        ac5Var.getClass();
        qcf qcfVar = new qcf(new zcf(i, cj0Var), ac5Var.r.get(), this);
        mp9 mp9Var = ac5Var.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(4, qcfVar));
    }

    public final Task e(int i, cmd cmdVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ac5 ac5Var = this.k;
        ac5Var.getClass();
        ac5Var.c(taskCompletionSource, cmdVar.c, this);
        qcf qcfVar = new qcf(new gdf(i, cmdVar, taskCompletionSource, this.j), ac5Var.r.get(), this);
        mp9 mp9Var = ac5Var.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(4, qcfVar));
        return taskCompletionSource.getTask();
    }

    public ub5(Context context, zp zpVar, wp wpVar, nkb nkbVar) {
        this(context, zpVar, wpVar, new tb5(nkbVar, Looper.getMainLooper()));
    }
}
