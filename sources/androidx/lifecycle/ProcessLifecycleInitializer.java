package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements iw5 {
    @Override // iw5
    public final List a() {
        return c64.a;
    }

    @Override // iw5
    public final Object b(Context context) {
        context.getClass();
        w37 M = w37.M(context);
        M.getClass();
        if (!((HashSet) M.c).contains(ProcessLifecycleInitializer.class)) {
            vce.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!z96.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new y96());
        }
        cx8 cx8Var = cx8.r;
        cx8Var.getClass();
        cx8Var.e = new Handler();
        cx8Var.f.e(t96.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new bx8(cx8Var));
        return cx8Var;
    }
}
