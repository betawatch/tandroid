package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
abstract class y {
    private final String b;
    private final long c;
    private boolean e;
    private final zbd a = new zbd("IntegrityDialogWrapper");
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
            zbd zbdVar = this.a;
            Object[] objArr = {Integer.valueOf(i)};
            zbdVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", zbd.d(zbdVar.a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle j = ny6.j(i, "dialog.intent.type");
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
