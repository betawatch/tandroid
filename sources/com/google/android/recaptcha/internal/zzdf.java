package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final sf3 zza(Task task) {
        final mr2 a = f5e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                iz2 iz2Var = lr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((mr2) iz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((qz5) iz2Var).cancel(null);
                } else {
                    ((mr2) iz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
