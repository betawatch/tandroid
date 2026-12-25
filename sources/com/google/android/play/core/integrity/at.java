package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class at {
    private final grd a;
    private final grd b;

    public at(grd grdVar, grd grdVar2) {
        this.a = grdVar;
        this.b = grdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, sqd sqdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        sqdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, sqdVar);
    }
}
