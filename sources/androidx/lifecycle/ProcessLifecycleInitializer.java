package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
