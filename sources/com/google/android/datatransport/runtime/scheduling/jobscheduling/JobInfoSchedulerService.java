package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        y7c.b(getApplicationContext());
        vy6 a2 = ta0.a();
        a2.o0(string);
        a2.d = vo8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        ba0 ba0Var = y7c.a().d;
        ((Executor) ba0Var.e).execute(new fia((Object) ba0Var, (Object) a2.t(), i2, (Object) new sh5(this, jobParameters, (byte) 13), (byte) 13));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
