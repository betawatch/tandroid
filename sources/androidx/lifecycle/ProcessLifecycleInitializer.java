package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements nt5 {
    @Override // nt5
    public final List a() {
        return b54.a;
    }

    @Override // nt5
    public final Object b(Context context) {
        context.getClass();
        p17 P = p17.P(context);
        P.getClass();
        if (!((HashSet) P.c).contains(ProcessLifecycleInitializer.class)) {
            knb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!c76.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new b76());
        }
        zt8 zt8Var = zt8.r;
        zt8Var.getClass();
        zt8Var.e = new Handler();
        zt8Var.f.e(w66.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new xt8(zt8Var));
        return zt8Var;
    }
}
