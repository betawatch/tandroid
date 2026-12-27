package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final xj3 zza(Task task) {
        final gu2 a = blg.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                a23 a23Var = fu2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((gu2) a23Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((n86) a23Var).cancel(null);
                } else {
                    ((gu2) a23Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
