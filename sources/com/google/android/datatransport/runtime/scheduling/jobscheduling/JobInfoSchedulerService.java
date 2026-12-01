package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        kac.b(getApplicationContext());
        v07 a2 = db0.a();
        a2.o0(string);
        a2.d = hr8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        la0 la0Var = kac.a().d;
        ((Executor) la0Var.e).execute(new qka((Object) la0Var, (Object) a2.v(), i2, (Object) new uj5(this, jobParameters, (byte) 13), (byte) 13));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
