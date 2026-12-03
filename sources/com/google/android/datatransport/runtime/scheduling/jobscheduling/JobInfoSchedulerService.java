package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        gbc.b(getApplicationContext());
        p17 a2 = rb0.a();
        a2.o0(string);
        a2.d = xr8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        za0 za0Var = gbc.a().d;
        ((Executor) za0Var.e).execute(new tka((Object) za0Var, (Object) a2.v(), i2, (Object) new pk5(this, jobParameters, (byte) 13), (byte) 14));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
