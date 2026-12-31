package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzdf {
    public static final mf3 zza(Task task) {
        final cq2 a = eph.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                xy5 xy5Var = bq2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((cq2) xy5Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((lz5) xy5Var).cancel(null);
                } else {
                    ((cq2) xy5Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
