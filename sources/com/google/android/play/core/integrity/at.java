package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class at {
    private final ldg a;
    private final ldg b;

    public at(ldg ldgVar, ldg ldgVar2) {
        this.a = ldgVar;
        this.b = ldgVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, xcg xcgVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        xcgVar.getClass();
        return new as(context, kVar, activity, taskCompletionSource, xcgVar);
    }
}
