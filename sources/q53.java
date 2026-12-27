// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q53 {
    public final /* synthetic */ byte a;
    public String b;
    public String c;

    public q53(ea7 ea7Var) {
        this.a = (byte) 1;
        Context context = (Context) ea7Var.b;
        int e = sr2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.b = "Unity";
            String string = context.getResources().getString(e);
            this.c = string;
            String i = w50.i("Unity Editor version is: ", string);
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
                this.b = "Flutter";
                this.c = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.b = null;
        this.c = null;
    }

    public final ah9 a() {
        if ("first_party".equals(this.c)) {
            no6.j("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.b == null) {
            no6.j("Product id must be provided.");
            return null;
        }
        if (this.c != null) {
            return new ah9(this);
        }
        no6.j("Product type must be provided.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q53(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    public q53(String str, String str2) {
        this.a = (byte) 0;
        this.b = str;
        this.c = str2;
        if (str.length() > 0) {
            return;
        }
        no6.j("userId should not be empty");
        throw null;
    }

    public /* synthetic */ q53() {
        this.a = (byte) 3;
    }
}
