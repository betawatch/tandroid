// default package

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pjd implements Runnable {
    public static final vi0 c = new vi0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final dcb b;

    public pjd(String str) {
        n7f.f(str);
        this.a = str;
        this.b = new dcb(null, (byte) 0);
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
