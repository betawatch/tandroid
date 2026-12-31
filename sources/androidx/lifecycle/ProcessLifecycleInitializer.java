package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements at5 {
    @Override // at5
    public final List a() {
        return f44.a;
    }

    @Override // at5
    public final Object b(Context context) {
        context.getClass();
        f17 K = f17.K(context);
        K.getClass();
        if (!((HashSet) K.c).contains(ProcessLifecycleInitializer.class)) {
            une.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!s66.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new r66());
        }
        tt8 tt8Var = tt8.r;
        tt8Var.getClass();
        tt8Var.e = new Handler();
        tt8Var.f.e(m66.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new st8(tt8Var));
        return tt8Var;
    }
}
