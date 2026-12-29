package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzdf {
    public static final dh3 zza(Task task) {
        final sr2 a = agh.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                hz2 hz2Var = rr2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((sr2) hz2Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((w26) hz2Var).cancel(null);
                } else {
                    ((sr2) hz2Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
