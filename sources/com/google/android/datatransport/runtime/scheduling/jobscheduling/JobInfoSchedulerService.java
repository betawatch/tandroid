package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        pdc.b(getApplicationContext());
        x27 a2 = bc0.a();
        a2.m0(string);
        a2.d = ku8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        jb0 jb0Var = pdc.a().d;
        ((Executor) jb0Var.e).execute(new cka((Object) jb0Var, (Object) a2.u(), i2, (Object) new ti5(this, jobParameters, (byte) 18), (byte) 17));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
