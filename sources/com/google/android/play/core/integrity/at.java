package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class at {
    private final ebd a;
    private final ebd b;

    public at(ebd ebdVar, ebd ebdVar2) {
        this.a = ebdVar;
        this.b = ebdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, qad qadVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        qadVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, qadVar);
    }
}
