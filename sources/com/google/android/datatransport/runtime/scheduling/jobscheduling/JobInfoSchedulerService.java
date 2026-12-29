package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        h4f.b(getApplicationContext());
        d57 a2 = vc0.a();
        a2.g0(string);
        a2.d = xw8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        dc0 dc0Var = h4f.a().d;
        ((Executor) dc0Var.e).execute(new xma((Object) dc0Var, (Object) a2.u(), i2, (Object) new va5(this, jobParameters, (byte) 26), (byte) 20));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
