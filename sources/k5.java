// default package

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k5 {
    public String a;
    public String b;

    public k5(nf3 nf3Var) {
        Context context = (Context) nf3Var.b;
        int e = vm2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = b50.i("Unity Editor version is: ", string);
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

    public final z19 a() {
        if ("first_party".equals(this.b)) {
            ld6.l("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.a == null) {
            ld6.l("Product id must be provided.");
            return null;
        }
        if (this.b != null) {
            return new z19(this);
        }
        ld6.l("Product type must be provided.");
        return null;
    }

    public k5(String str, String str2, byte b) {
        switch (b) {
            case 3:
                c7i.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            default:
                this.a = str;
                this.b = str2;
                if (str.length() > 0) {
                    return;
                }
                ld6.l("userId should not be empty");
                throw null;
        }
    }

    public /* synthetic */ k5(String str, String str2, char c) {
        this.a = str;
        this.b = str2;
    }
}
