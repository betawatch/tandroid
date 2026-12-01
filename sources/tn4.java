// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tn4 {
    public static tn4 b;
    public static tn4 c;
    public final SharedPreferences a;

    public tn4(Context context) {
        boolean isEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.a = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                a();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    public static tn4 b(boolean z) {
        if (z) {
            tn4 tn4Var = c;
            if (tn4Var != null) {
                return tn4Var;
            }
            Point point = gl.q;
            tn4 tn4Var2 = new tn4("pip_round_", point.x, point.y);
            c = tn4Var2;
            return tn4Var2;
        }
        tn4 tn4Var3 = b;
        if (tn4Var3 != null) {
            return tn4Var3;
        }
        Point point2 = gl.q;
        tn4 tn4Var4 = new tn4("pip_floating_", point2.x, point2.y);
        b = tn4Var4;
        return tn4Var4;
    }

    public final synchronized void a() {
        this.a.edit().clear().commit();
    }

    public tn4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(m00.h(i, i2, str, "_"), 0);
    }
}
