package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class at {
    private final b9d a;
    private final b9d b;

    public at(b9d b9dVar, b9d b9dVar2) {
        this.a = b9dVar;
        this.b = b9dVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, n8d n8dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        n8dVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, n8dVar);
    }
}
