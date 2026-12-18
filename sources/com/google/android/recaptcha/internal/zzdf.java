package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final bj3 zza(Task task) {
        final lt2 a = cze.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                g13 g13Var = kt2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((lt2) g13Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((n76) g13Var).cancel(null);
                } else {
                    ((lt2) g13Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
