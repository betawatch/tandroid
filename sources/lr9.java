// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lr9 extends b0c implements k15 {
    public byte a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ hl1 d;
    public final /* synthetic */ sc3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr9(mr9 mr9Var, Map map, hl1 hl1Var, sc3 sc3Var, p13 p13Var) {
        super(2, p13Var);
        this.b = mr9Var;
        this.c = map;
        this.d = hl1Var;
        this.e = sc3Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new lr9(this.b, this.c, this.d, this.e, p13Var);
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((lr9) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        sc3 sc3Var = this.e;
        l23 l23Var = l23.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            sc3Var.invoke(message, this);
            if (rdeVar == l23Var) {
            }
        }
        if (b == 0) {
            q5h.b(obj);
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
                hl1 hl1Var = this.d;
                this.a = (byte) 1;
                if (hl1Var.invoke(jSONObject, this) == l23Var) {
                    return l23Var;
                }
            } else {
                this.a = (byte) 2;
                sc3Var.invoke("Bad response code: " + responseCode, this);
                if (rdeVar == l23Var) {
                    return l23Var;
                }
            }
        } else if (b == 1 || b == 2) {
            q5h.b(obj);
        } else {
            if (b != 3) {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q5h.b(obj);
        }
        return rdeVar;
    }
}
