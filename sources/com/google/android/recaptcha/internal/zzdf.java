package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ch3 zza(Task task) {
        final rr2 a = mch.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hz2 hz2Var = qr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((rr2) hz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((v26) hz2Var).cancel(null);
                } else {
                    ((rr2) hz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
