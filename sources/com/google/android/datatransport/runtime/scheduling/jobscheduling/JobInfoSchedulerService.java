package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        ifc.b(getApplicationContext());
        s37 a2 = cc0.a();
        a2.k0(string);
        a2.d = kv8.b(i);
        if (string2 != null) {
            a2.c = Base64.decode(string2, 0);
        }
        kb0 kb0Var = ifc.a().d;
        ((Executor) kb0Var.e).execute(new mla((Object) kb0Var, (Object) a2.r(), i2, (Object) new pj5(this, jobParameters, (byte) 17), (byte) 17));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
