package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
final class at {
    private final fad a;
    private final fad b;

    public at(fad fadVar, fad fadVar2) {
        this.a = fadVar;
        this.b = fadVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, r9d r9dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        r9dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, r9dVar);
    }
}
