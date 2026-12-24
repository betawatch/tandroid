package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        iic.b(getApplicationContext());
        b57 a2 = cc0.a();
        a2.o0(string);
        a2.d = gx8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        kb0 kb0Var = iic.a().d;
        ((Executor) kb0Var.e).execute(new aqa((Object) kb0Var, (Object) a2.l(), i2, (Object) new ek5(this, jobParameters, (byte) 18), (byte) 17));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
