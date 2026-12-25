package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        fpc.b(getApplicationContext());
        ma7 a2 = nd0.a();
        a2.r0(string);
        a2.d = w29.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        vc0 vc0Var = fpc.a().d;
        ((Executor) vc0Var.e).execute(new qwa((Object) vc0Var, (Object) a2.o(), i2, (Object) new af5(this, jobParameters, (byte) 26), (byte) 17));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
