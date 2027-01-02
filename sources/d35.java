// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d35 {
    public final Context a;
    public final String b;
    public final b00 c;
    public final op d;
    public final lp e;
    public final vp f;
    public final Looper g;
    public final int h;
    public final nfg i;
    public final cj2 j;
    public final j35 k;

    public d35(Context context, op opVar, lp lpVar, c35 c35Var) {
        c7i.i(context, "Null context is not permitted.");
        c7i.i(opVar, "Api must not be null.");
        c7i.i(c35Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        c7i.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String attributionTag = (i < 30 || i < 30) ? null : context.getAttributionTag();
        this.b = attributionTag;
        this.c = i >= 31 ? new b00(context.getAttributionSource()) : null;
        this.d = opVar;
        this.e = lpVar;
        this.g = c35Var.b;
        this.f = new vp(opVar, lpVar, attributionTag);
        this.i = new nfg(this);
        j35 e = j35.e(applicationContext);
        this.k = e;
        this.h = e.n.getAndIncrement();
        this.j = c35Var.a;
        v99 v99Var = e.y;
        v99Var.sendMessage(v99Var.obtainMessage(7, this));
    }

    public final qg2 a() {
        qg2 qg2Var = new qg2((byte) 3, false);
        Set set = Collections.EMPTY_SET;
        eu euVar = (eu) qg2Var.b;
        if (euVar == null) {
            euVar = new eu(0);
            qg2Var.b = euVar;
        }
        euVar.addAll(set);
        Context context = this.a;
        qg2Var.d = context.getClass().getName();
        qg2Var.c = context.getPackageName();
        return qg2Var;
    }

    public final Task b(lq8 lq8Var) {
        c7i.i(((xfg) lq8Var.b).a.b, "Listener has already been released.");
        lq8 lq8Var2 = (lq8) lq8Var.c;
        c7i.i((g96) lq8Var2.b, "Listener has already been released.");
        xfg xfgVar = (xfg) lq8Var.b;
        j35 j35Var = this.k;
        j35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j35Var.c(taskCompletionSource, xfgVar.d, this);
        vfg vfgVar = new vfg(new igg(new wfg(xfgVar, lq8Var2), taskCompletionSource), j35Var.r.get(), this);
        v99 v99Var = j35Var.y;
        v99Var.sendMessage(v99Var.obtainMessage(8, vfgVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(g96 g96Var, int i) {
        c7i.i(g96Var, "Listener key cannot be null.");
        j35 j35Var = this.k;
        j35Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j35Var.c(taskCompletionSource, i, this);
        vfg vfgVar = new vfg(new igg(g96Var, taskCompletionSource), j35Var.r.get(), this);
        v99 v99Var = j35Var.y;
        v99Var.sendMessage(v99Var.obtainMessage(13, vfgVar));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, ci0 ci0Var) {
        ci0Var.l();
        j35 j35Var = this.k;
        j35Var.getClass();
        vfg vfgVar = new vfg(new egg(i, ci0Var), j35Var.r.get(), this);
        v99 v99Var = j35Var.y;
        v99Var.sendMessage(v99Var.obtainMessage(4, vfgVar));
    }

    public final Task e(int i, cre creVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j35 j35Var = this.k;
        j35Var.getClass();
        j35Var.c(taskCompletionSource, creVar.c, this);
        vfg vfgVar = new vfg(new lgg(i, creVar, taskCompletionSource, this.j), j35Var.r.get(), this);
        v99 v99Var = j35Var.y;
        v99Var.sendMessage(v99Var.obtainMessage(4, vfgVar));
        return taskCompletionSource.getTask();
    }

    public d35(Context context, op opVar, lp lpVar, cj2 cj2Var) {
        this(context, opVar, lpVar, new c35(cj2Var, Looper.getMainLooper()));
    }
}
