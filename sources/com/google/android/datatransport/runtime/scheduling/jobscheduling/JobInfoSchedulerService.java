package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        s9e.b(getApplicationContext());
        ta7 a2 = ld0.a();
        a2.p0(string);
        a2.d = r39.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        tc0 tc0Var = s9e.a().d;
        ((Executor) tc0Var.e).execute(new ixa((Object) tc0Var, (Object) a2.q(), i2, (Object) new xe5(this, jobParameters, (byte) 26), (byte) 17));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
