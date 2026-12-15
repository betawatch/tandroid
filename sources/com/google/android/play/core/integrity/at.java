package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class at {
    private final lfd a;
    private final lfd b;

    public at(lfd lfdVar, lfd lfdVar2) {
        this.a = lfdVar;
        this.b = lfdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, xed xedVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        xedVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, xedVar);
    }
}
