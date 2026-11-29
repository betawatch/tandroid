// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j5 {
    public String a;
    public String b;

    public j5(si2 si2Var) {
        Context context = (Context) si2Var.b;
        int e = po2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = b10.i("Unity Editor version is: ", string);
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

    public final a39 a() {
        if ("first_party".equals(this.b)) {
            no5.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            no5.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new a39(this);
        }
        no5.i("Product type must be provided.");
        return null;
    }

    public /* synthetic */ j5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
