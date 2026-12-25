package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements c26 {
    @Override // c26
    public final List a() {
        return w94.a;
    }

    @Override // c26
    public final Object b(Context context) {
        context.getClass();
        ma7 T = ma7.T(context);
        T.getClass();
        if (!((HashSet) T.c).contains(ProcessLifecycleInitializer.class)) {
            qac.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!gg6.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new fg6());
        }
        w49 w49Var = w49.r;
        w49Var.getClass();
        w49Var.e = new Handler();
        w49Var.f.e(ag6.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new v49(w49Var));
        return w49Var;
    }
}
