package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements rq5 {
    @Override // rq5
    public final List a() {
        return g34.a;
    }

    @Override // rq5
    public final Object b(Context context) {
        context.getClass();
        vy6 O = vy6.O(context);
        O.getClass();
        if (!((HashSet) O.c).contains(ProcessLifecycleInitializer.class)) {
            wtb.i("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!g46.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new f46());
        }
        wq8 wq8Var = wq8.r;
        wq8Var.getClass();
        wq8Var.e = new Handler();
        wq8Var.f.e(a46.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new vq8(wq8Var));
        return wq8Var;
    }
}
