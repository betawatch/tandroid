package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        i8c.b(getApplicationContext());
        oz6 a2 = tb0.a();
        a2.k0(string);
        a2.d = ep8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        bb0 bb0Var = i8c.a().d;
        ((Executor) bb0Var.e).execute(new yha((Object) bb0Var, (Object) a2.u(), i2, (Object) new hi5(this, jobParameters, (byte) 14), (byte) 14));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
