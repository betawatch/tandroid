// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jhg implements Runnable {
    public static final ej0 c = new ej0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final yza b;

    public jhg(String str) {
        c7i.f(str);
        this.a = str;
        this.b = new yza(null, (byte) 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ej0 ej0Var = c;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.e;
            } else {
                Log.e(ej0Var.b, ej0Var.b("Unable to revoke access!", new Object[0]));
            }
            ej0Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(ej0Var.b, ej0Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(ej0Var.b, ej0Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.a(status);
    }
}
