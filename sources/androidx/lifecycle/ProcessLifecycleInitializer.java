package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements fv5 {
    @Override // fv5
    public final List a() {
        return j54.a;
    }

    @Override // fv5
    public final Object b(Context context) {
        context.getClass();
        j37 S = j37.S(context);
        S.getClass();
        if (!((HashSet) S.c).contains(ProcessLifecycleInitializer.class)) {
            bqb.d("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!x86.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new w86());
        }
        rw8 rw8Var = rw8.r;
        rw8Var.getClass();
        rw8Var.e = new Handler();
        rw8Var.f.e(r86.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new qw8(rw8Var));
        return rw8Var;
    }
}
