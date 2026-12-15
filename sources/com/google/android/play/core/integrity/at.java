package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class at {
    private final nfd a;
    private final nfd b;

    public at(nfd nfdVar, nfd nfdVar2) {
        this.a = nfdVar;
        this.b = nfdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, zed zedVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        zedVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, zedVar);
    }
}
