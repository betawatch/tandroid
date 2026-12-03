// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lf9 extends ulb implements av4 {
    public byte a;
    public final /* synthetic */ mf9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ jj1 d;
    public final /* synthetic */ u93 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf9(mf9 mf9Var, Map map, jj1 jj1Var, u93 u93Var, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = mf9Var;
        this.c = map;
        this.d = jj1Var;
        this.e = u93Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new lf9(this.b, this.c, this.d, this.e, wy2Var);
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        return ((lf9) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        u93 u93Var = this.e;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            u93Var.invoke(message, this);
            if (gfcVar == sz2Var) {
            }
        }
        if (b == 0) {
            k4f.b(obj);
            URLConnection openConnection = this.b.a().openConnection();
            openConnection.getClass();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry entry : this.c.entrySet()) {
                httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStream.close();
                JSONObject jSONObject = new JSONObject(sb.toString());
                jj1 jj1Var = this.d;
                this.a = (byte) 1;
                if (jj1Var.invoke(jSONObject, this) == sz2Var) {
                    return sz2Var;
                }
            } else {
                this.a = (byte) 2;
                u93Var.invoke("Bad response code: " + responseCode, this);
                if (gfcVar == sz2Var) {
                    return sz2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            k4f.b(obj);
        } else {
            if (b != 3) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k4f.b(obj);
        }
        return gfcVar;
    }
}
