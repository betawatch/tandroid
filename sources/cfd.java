// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cfd implements Runnable {
    public static final ji0 c = new ji0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final w7b b;

    public cfd(String str) {
        u2f.f(str);
        this.a = str;
        this.b = new w7b(null, (byte) 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ji0 ji0Var = c;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.e;
            } else {
                Log.e(ji0Var.b, ji0Var.b("Unable to revoke access!", new Object[0]));
            }
            ji0Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(ji0Var.b, ji0Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(ji0Var.b, ji0Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.a(status);
    }
}
