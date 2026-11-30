package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class at {
    private final j7d a;
    private final j7d b;

    public at(j7d j7dVar, j7d j7dVar2) {
        this.a = j7dVar;
        this.b = j7dVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, v6d v6dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        v6dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, v6dVar);
    }
}
