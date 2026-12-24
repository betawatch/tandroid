package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements g26 {
    @Override // g26
    public final List a() {
        return y94.a;
    }

    @Override // g26
    public final Object b(Context context) {
        context.getClass();
        bb7 T = bb7.T(context);
        T.getClass();
        if (!((HashSet) T.c).contains(ProcessLifecycleInitializer.class)) {
            w5c.h("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!jg6.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new ig6());
        }
        v59 v59Var = v59.r;
        v59Var.getClass();
        v59Var.e = new Handler();
        v59Var.f.e(dg6.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new u59(v59Var));
        return v59Var;
    }
}
