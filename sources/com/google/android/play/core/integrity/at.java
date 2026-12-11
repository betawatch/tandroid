package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class at {
    private final kdd a;
    private final kdd b;

    public at(kdd kddVar, kdd kddVar2) {
        this.a = kddVar;
        this.b = kddVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, wcd wcdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        wcdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, wcdVar);
    }
}
