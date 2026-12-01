// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ue9 extends alb implements hu4 {
    public byte a;
    public final /* synthetic */ ve9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ wi1 d;
    public final /* synthetic */ b93 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue9(ve9 ve9Var, Map map, wi1 wi1Var, b93 b93Var, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = ve9Var;
        this.c = map;
        this.d = wi1Var;
        this.e = b93Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new ue9(this.b, this.c, this.d, this.e, dy2Var);
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((ue9) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        b93 b93Var = this.e;
        zy2 zy2Var = zy2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            b93Var.invoke(message, this);
            if (jecVar == zy2Var) {
            }
        }
        if (b == 0) {
            l3f.b(obj);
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
                wi1 wi1Var = this.d;
                this.a = (byte) 1;
                if (wi1Var.invoke(jSONObject, this) == zy2Var) {
                    return zy2Var;
                }
            } else {
                this.a = (byte) 2;
                b93Var.invoke("Bad response code: " + responseCode, this);
                if (jecVar == zy2Var) {
                    return zy2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            l3f.b(obj);
        } else {
            if (b != 3) {
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l3f.b(obj);
        }
        return jecVar;
    }
}
