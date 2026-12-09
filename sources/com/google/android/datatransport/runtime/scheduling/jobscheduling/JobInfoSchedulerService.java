package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        udc.b(getApplicationContext());
        j37 a2 = bc0.a();
        a2.p0(string);
        a2.d = tu8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        jb0 jb0Var = udc.a().d;
        ((Executor) jb0Var.e).execute(new wka((Object) jb0Var, (Object) a2.q(), i2, (Object) new ui5(this, jobParameters, (byte) 18), (byte) 16));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
