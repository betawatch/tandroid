package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements vr5 {
    @Override // vr5
    public final List a() {
        return j34.a;
    }

    @Override // vr5
    public final Object b(Context context) {
        context.getClass();
        wz6 O = wz6.O(context);
        O.getClass();
        if (!((HashSet) O.c).contains(ProcessLifecycleInitializer.class)) {
            llb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!j56.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new i56());
        }
        fs8 fs8Var = fs8.r;
        fs8Var.getClass();
        fs8Var.e = new Handler();
        fs8Var.f.e(d56.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new ds8(fs8Var));
        return fs8Var;
    }
}
