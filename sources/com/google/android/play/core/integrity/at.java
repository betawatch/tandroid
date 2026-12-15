package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class at {
    private final pfd a;
    private final pfd b;

    public at(pfd pfdVar, pfd pfdVar2) {
        this.a = pfdVar;
        this.b = pfdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, bfd bfdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        bfdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, bfdVar);
    }
}
