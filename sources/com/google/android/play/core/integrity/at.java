package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class at {
    private final cfd a;
    private final cfd b;

    public at(cfd cfdVar, cfd cfdVar2) {
        this.a = cfdVar;
        this.b = cfdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, oed oedVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        oedVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, oedVar);
    }
}
