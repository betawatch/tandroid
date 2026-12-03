package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
