package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        o17 a2 = qb0.a();
        a2.o0(string);
        a2.d = xr8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        ya0 ya0Var = gbc.a().d;
        ((Executor) ya0Var.e).execute(new tka((Object) ya0Var, (Object) a2.v(), i2, (Object) new ok5(this, jobParameters, (byte) 13), (byte) 14));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
