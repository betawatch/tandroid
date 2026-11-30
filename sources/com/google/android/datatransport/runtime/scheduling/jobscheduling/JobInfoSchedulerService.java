package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        f9c.b(getApplicationContext());
        wz6 a2 = ta0.a();
        a2.k0(string);
        a2.d = dq8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        ba0 ba0Var = f9c.a().d;
        ((Executor) ba0Var.e).execute(new lja((Object) ba0Var, (Object) a2.u(), i2, (Object) new qi5(this, jobParameters, (byte) 14), (byte) 13));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
