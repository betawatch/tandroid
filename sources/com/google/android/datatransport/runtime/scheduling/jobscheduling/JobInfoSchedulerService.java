package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        adc.b(getApplicationContext());
        f27 a2 = wb0.a();
        a2.n0(string);
        a2.d = nt8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        eb0 eb0Var = adc.a().d;
        ((Executor) eb0Var.e).execute(new xla((Object) eb0Var, (Object) a2.m(), i2, (Object) new uh5(this, jobParameters, (byte) 15), (byte) 15));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
