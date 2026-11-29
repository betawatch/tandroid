package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements nr5 {
    @Override // nr5
    public final List a() {
        return c44.a;
    }

    @Override // nr5
    public final Object b(Context context) {
        context.getClass();
        oz6 O = oz6.O(context);
        O.getClass();
        if (!((HashSet) O.c).contains(ProcessLifecycleInitializer.class)) {
            okb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!b56.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new a56());
        }
        er8 er8Var = er8.r;
        er8Var.getClass();
        er8Var.e = new Handler();
        er8Var.f.e(v46.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new cr8(er8Var));
        return er8Var;
    }
}
