package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        ioc.b(getApplicationContext());
        p97 a2 = nc0.a();
        a2.p0(string);
        a2.d = j29.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        vb0 vb0Var = ioc.a().d;
        ((Executor) vb0Var.e).execute(new qta((Object) vb0Var, (Object) a2.n(), i2, (Object) new dg5(this, jobParameters, (byte) 24), (byte) 18));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
