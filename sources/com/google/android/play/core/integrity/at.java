package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class at {
    private final dbd a;
    private final dbd b;

    public at(dbd dbdVar, dbd dbdVar2) {
        this.a = dbdVar;
        this.b = dbdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, pad padVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        padVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, padVar);
    }
}
