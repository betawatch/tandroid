package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements ss5 {
    @Override // ss5
    public final List a() {
        return g44.a;
    }

    @Override // ss5
    public final Object b(Context context) {
        context.getClass();
        v07 Q = v07.Q(context);
        Q.getClass();
        if (!((HashSet) Q.c).contains(ProcessLifecycleInitializer.class)) {
            qmb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!h66.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new g66());
        }
        it8 it8Var = it8.r;
        it8Var.getClass();
        it8Var.e = new Handler();
        it8Var.f.e(b66.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new ht8(it8Var));
        return it8Var;
    }
}
