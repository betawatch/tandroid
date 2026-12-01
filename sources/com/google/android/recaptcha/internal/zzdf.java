package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ye3 zza(Task task) {
        final yq2 a = g4e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hy5 hy5Var = xq2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((yq2) hy5Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((vy5) hy5Var).cancel(null);
                } else {
                    ((yq2) hy5Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
