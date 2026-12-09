package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class at {
    private final rdd a;
    private final rdd b;

    public at(rdd rddVar, rdd rddVar2) {
        this.a = rddVar;
        this.b = rddVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, ddd dddVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        dddVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, dddVar);
    }
}
