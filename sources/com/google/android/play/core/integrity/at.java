package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class at {
    private final f2g a;
    private final f2g b;

    public at(f2g f2gVar, f2g f2gVar2) {
        this.a = f2gVar;
        this.b = f2gVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, r1g r1gVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        r1gVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, r1gVar);
    }
}
