package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class at {
    private final bqd a;
    private final bqd b;

    public at(bqd bqdVar, bqd bqdVar2) {
        this.a = bqdVar;
        this.b = bqdVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, npd npdVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        npdVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, npdVar);
    }
}
