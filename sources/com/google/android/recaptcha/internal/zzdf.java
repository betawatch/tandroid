package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final de3 zza(Task task) {
        final fq2 a = x2e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                vx2 vx2Var = eq2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((fq2) vx2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((wx5) vx2Var).cancel(null);
                } else {
                    ((fq2) vx2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
