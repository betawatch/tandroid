// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class if3 {
    public String a;
    public String b;

    public if3(vz6 vz6Var) {
        Context context = (Context) vz6Var.b;
        int e = tn2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = b00.i("Unity Editor version is: ", string);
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

    public final z39 a() {
        if ("first_party".equals(this.b)) {
            wd6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            wd6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new z39(this);
        }
        wd6.i("Product type must be provided.");
        return null;
    }

    public if3(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
