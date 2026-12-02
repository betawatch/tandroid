// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class j5 {
    public String a;
    public String b;

    public j5(ni2 ni2Var) {
        Context context = (Context) ni2Var.b;
        int e = lo2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = m00.i("Unity Editor version is: ", string);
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

    public final d59 a() {
        if ("first_party".equals(this.b)) {
            te6.i("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            te6.i("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new d59(this);
        }
        te6.i("Product type must be provided.");
        return null;
    }

    public /* synthetic */ j5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
