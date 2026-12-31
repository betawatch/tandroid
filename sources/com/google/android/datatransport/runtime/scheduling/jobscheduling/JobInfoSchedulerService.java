package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        ocf.b(getApplicationContext());
        f17 a2 = qc0.a();
        a2.l0(string);
        a2.d = yr8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        yb0 yb0Var = ocf.a().d;
        ((Executor) yb0Var.e).execute(new mga((Object) yb0Var, (Object) a2.n(), i2, (Object) new b85(this, jobParameters, (byte) 26), (byte) 20));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
