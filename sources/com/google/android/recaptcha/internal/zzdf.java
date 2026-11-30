package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ae3 zza(Task task) {
        final eq2 a = uzd.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                vx2 vx2Var = dq2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((eq2) vx2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((tw5) vx2Var).cancel(null);
                } else {
                    ((eq2) vx2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
