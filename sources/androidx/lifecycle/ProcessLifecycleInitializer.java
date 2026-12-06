package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements bu5 {
    @Override // bu5
    public final List a() {
        return f54.a;
    }

    @Override // bu5
    public final Object b(Context context) {
        context.getClass();
        f27 P = f27.P(context);
        P.getClass();
        if (!((HashSet) P.c).contains(ProcessLifecycleInitializer.class)) {
            fpb.c("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!q76.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new p76());
        }
        mv8 mv8Var = mv8.r;
        mv8Var.getClass();
        mv8Var.e = new Handler();
        mv8Var.f.e(k76.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new lv8(mv8Var));
        return mv8Var;
    }
}
