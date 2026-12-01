// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class aod {
    public static final Object a = new Object();
    public static ytc b;

    public static void a(Context context) {
        if (b == null) {
            ytc ytcVar = new ytc(context);
            b = ytcVar;
            synchronized (ytcVar.a) {
                ytcVar.g = true;
            }
        }
    }

    public static void b(Intent intent) {
        synchronized (a) {
            if (b != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                b.c();
            }
        }
    }

    public static void c(Context context, y8d y8dVar, Intent intent) {
        synchronized (a) {
            a(context);
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            if (!booleanExtra) {
                b.a();
            }
            y8dVar.b(intent).addOnCompleteListener(new lyb(intent, (byte) 14));
        }
    }

    public static ComponentName d(Context context, Intent intent) {
        synchronized (a) {
            a(context);
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            if (!booleanExtra) {
                b.a();
            }
            return startService;
        }
    }
}
