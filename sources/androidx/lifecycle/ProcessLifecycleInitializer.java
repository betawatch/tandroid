package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements rs5 {
    @Override // rs5
    public final List a() {
        return f44.a;
    }

    @Override // rs5
    public final Object b(Context context) {
        context.getClass();
        u07 Q = u07.Q(context);
        Q.getClass();
        if (!((HashSet) Q.c).contains(ProcessLifecycleInitializer.class)) {
            rmb.g("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!g66.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new f66());
        }
        jt8 jt8Var = jt8.r;
        jt8Var.getClass();
        jt8Var.e = new Handler();
        jt8Var.f.e(a66.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new it8(jt8Var));
        return jt8Var;
    }
}
