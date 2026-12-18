package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements z06 {
    @Override // z06
    public final List a() {
        return r84.a;
    }

    @Override // z06
    public final Object b(Context context) {
        context.getClass();
        p97 T = p97.T(context);
        T.getClass();
        if (!((HashSet) T.c).contains(ProcessLifecycleInitializer.class)) {
            wzb.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!af6.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new ze6());
        }
        g49 g49Var = g49.r;
        g49Var.getClass();
        g49Var.e = new Handler();
        g49Var.f.e(ue6.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new f49(g49Var));
        return g49Var;
    }
}
