// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class njd implements Runnable {
    public static final vi0 c = new vi0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final bcb b;

    public njd(String str) {
        l7f.f(str);
        this.a = str;
        this.b = new bcb(null, (byte) 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi0 vi0Var = c;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.e;
            } else {
                Log.e(vi0Var.b, vi0Var.b("Unable to revoke access!", new Object[0]));
            }
            vi0Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(vi0Var.b, vi0Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(vi0Var.b, vi0Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.a(status);
    }
}
