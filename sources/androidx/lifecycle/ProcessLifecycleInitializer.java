package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements mt5 {
    @Override // mt5
    public final List a() {
        return a54.a;
    }

    @Override // mt5
    public final Object b(Context context) {
        context.getClass();
        o17 P = o17.P(context);
        P.getClass();
        if (!((HashSet) P.c).contains(ProcessLifecycleInitializer.class)) {
            knb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!b76.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new a76());
        }
        zt8 zt8Var = zt8.r;
        zt8Var.getClass();
        zt8Var.e = new Handler();
        zt8Var.f.e(v66.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new xt8(zt8Var));
        return zt8Var;
    }
}
