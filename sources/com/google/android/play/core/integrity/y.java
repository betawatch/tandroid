package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final bsd a = new bsd("IntegrityDialogWrapper");
    private final Object d = new Object();

    public y(String str, long j) {
        this.b = str;
        this.c = j;
    }

    public final Task a(Activity activity, int i) {
        synchronized (this.d) {
            if (this.e) {
                return Tasks.forResult(0);
            }
            this.e = true;
            bsd bsdVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            bsdVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", bsd.d(bsdVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle i2 = hd9.i(i, "dialog.intent.type");
            i2.putString("package.name", this.b);
            i2.putInt("playcore.integrity.version.major", 1);
            i2.putInt("playcore.integrity.version.minor", 4);
            i2.putInt("playcore.integrity.version.patch", 0);
            i2.putLong("request.token.sid", this.c);
            return b(activity, i2);
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
