package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class at {
    private final ead a;
    private final ead b;

    public at(ead eadVar, ead eadVar2) {
        this.a = eadVar;
        this.b = eadVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, q9d q9dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        q9dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, q9dVar);
    }
}
