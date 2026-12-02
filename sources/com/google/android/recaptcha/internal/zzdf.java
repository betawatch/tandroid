package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final rf3 zza(Task task) {
        final lr2 a = g5e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hz2 hz2Var = kr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((lr2) hz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((pz5) hz2Var).cancel(null);
                } else {
                    ((lr2) hz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
