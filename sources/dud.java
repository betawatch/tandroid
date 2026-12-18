// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dud implements Runnable {
    public static final hj0 c = new hj0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final wjb b;

    public dud(String str) {
        mif.f(str);
        this.a = str;
        this.b = new wjb(null, (byte) 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        hj0 hj0Var = c;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.e;
            } else {
                Log.e(hj0Var.b, hj0Var.b("Unable to revoke access!", new Object[0]));
            }
            hj0Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(hj0Var.b, hj0Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(hj0Var.b, hj0Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.a(status);
    }
}
