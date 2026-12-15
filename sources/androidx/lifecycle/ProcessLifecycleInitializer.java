package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements zv5 {
    @Override // zv5
    public final List a() {
        return v54.a;
    }

    @Override // zv5
    public final Object b(Context context) {
        context.getClass();
        s37 O = s37.O(context);
        O.getClass();
        if (!((HashSet) O.c).contains(ProcessLifecycleInitializer.class)) {
            irb.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!r96.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new q96());
        }
        ix8 ix8Var = ix8.r;
        ix8Var.getClass();
        ix8Var.e = new Handler();
        ix8Var.f.e(l96.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new gx8(ix8Var));
        return ix8Var;
    }
}
