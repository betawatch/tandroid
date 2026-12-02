package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zzdf {
    public static final ye3 zza(Task task) {
        final yq2 a = h4e.a();
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                gy5 gy5Var = xq2.this;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((yq2) gy5Var).P(exception);
                } else if (task2.isCanceled()) {
                    ((uy5) gy5Var).cancel(null);
                } else {
                    ((yq2) gy5Var).B(task2.getResult());
                }
            }
        });
        return new zzde(a);
    }
}
