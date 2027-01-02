package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        pcf.b(getApplicationContext());
        yy6 a2 = pc0.a();
        a2.n0(string);
        a2.d = vo8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        xb0 xb0Var = pcf.a().d;
        ((Executor) xb0Var.e).execute(new yba((Object) xb0Var, (Object) a2.q(), i2, (Object) new f65(this, jobParameters, (byte) 26), (byte) 20));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
