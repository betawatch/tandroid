package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements cr5 {
    @Override // cr5
    public final List a() {
        return m24.a;
    }

    @Override // cr5
    public final Object b(Context context) {
        context.getClass();
        yy6 M = yy6.M(context);
        M.getClass();
        if (!((HashSet) M.c).contains(ProcessLifecycleInitializer.class)) {
            fce.b("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!n46.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new m46());
        }
        qq8 qq8Var = qq8.r;
        qq8Var.getClass();
        qq8Var.e = new Handler();
        qq8Var.f.e(h46.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new pq8(qq8Var));
        return qq8Var;
    }
}
