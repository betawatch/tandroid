package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final gk3 zza(Task task) {
        final ou2 a = q1f.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                h86 h86Var = nu2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((ou2) h86Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((v86) h86Var).cancel(null);
                } else {
                    ((ou2) h86Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
