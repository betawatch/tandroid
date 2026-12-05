package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements ut5 {
    @Override // ut5
    public final List a() {
        return b54.a;
    }

    @Override // ut5
    public final Object b(Context context) {
        context.getClass();
        z17 Q = z17.Q(context);
        Q.getClass();
        if (!((HashSet) Q.c).contains(ProcessLifecycleInitializer.class)) {
            xob.c("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!l76.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new k76());
        }
        hv8 hv8Var = hv8.r;
        hv8Var.getClass();
        hv8Var.e = new Handler();
        hv8Var.f.e(f76.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new gv8(hv8Var));
        return hv8Var;
    }
}
