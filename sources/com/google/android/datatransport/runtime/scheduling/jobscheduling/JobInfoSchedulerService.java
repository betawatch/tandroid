package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        tfc.b(getApplicationContext());
        y37 a2 = cc0.a();
        a2.k0(string);
        a2.d = qv8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        kb0 kb0Var = tfc.a().d;
        ((Executor) kb0Var.e).execute(new sla((Object) kb0Var, (Object) a2.r(), i2, (Object) new uj5(this, jobParameters, (byte) 17), (byte) 18));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
