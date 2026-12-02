// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class j5 {
    public String a;
    public String b;

    public j5(aj2 aj2Var) {
        Context context = (Context) aj2Var.b;
        int e = yo2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = z00.i("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (open != null) {
                    open.close();
                }
                this.a = "Flutter";
                this.b = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.a = null;
        this.b = null;
    }

    public final u59 a() {
        if ("first_party".equals(this.b)) {
            of6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            of6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new u59(this);
        }
        of6.i("Product type must be provided.");
        return null;
    }

    public /* synthetic */ j5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
