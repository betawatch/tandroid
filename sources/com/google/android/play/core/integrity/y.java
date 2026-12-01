package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final abd a = new abd("IntegrityDialogWrapper");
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
            abd abdVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            abdVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", abd.d(abdVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle j = rw6.j(i, "dialog.intent.type");
            j.putString("package.name", this.b);
            j.putInt("playcore.integrity.version.major", 1);
            j.putInt("playcore.integrity.version.minor", 4);
            j.putInt("playcore.integrity.version.patch", 0);
            j.putLong("request.token.sid", this.c);
            return b(activity, j);
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
