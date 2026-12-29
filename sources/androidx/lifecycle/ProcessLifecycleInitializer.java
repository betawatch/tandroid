package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements kw5 {
    @Override // kw5
    public final List a() {
        return d64.a;
    }

    @Override // kw5
    public final Object b(Context context) {
        context.getClass();
        d57 M = d57.M(context);
        M.getClass();
        if (!((HashSet) M.c).contains(ProcessLifecycleInitializer.class)) {
            rfe.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!da6.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new ca6());
        }
        ty8 ty8Var = ty8.r;
        ty8Var.getClass();
        ty8Var.e = new Handler();
        ty8Var.f.e(x96.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new sy8(ty8Var));
        return ty8Var;
    }
}
