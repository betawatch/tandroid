// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lf9 extends ulb implements bv4 {
    public byte a;
    public final /* synthetic */ mf9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ kj1 d;
    public final /* synthetic */ v93 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf9(mf9 mf9Var, Map map, kj1 kj1Var, v93 v93Var, xy2 xy2Var) {
        super(2, xy2Var);
        this.b = mf9Var;
        this.c = map;
        this.d = kj1Var;
        this.e = v93Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new lf9(this.b, this.c, this.d, this.e, xy2Var);
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        return ((lf9) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        v93 v93Var = this.e;
        tz2 tz2Var = tz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            v93Var.invoke(message, this);
            if (gfcVar == tz2Var) {
            }
        }
        if (b == 0) {
            j4f.b(obj);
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
                kj1 kj1Var = this.d;
                this.a = (byte) 1;
                if (kj1Var.invoke(jSONObject, this) == tz2Var) {
                    return tz2Var;
                }
            } else {
                this.a = (byte) 2;
                v93Var.invoke("Bad response code: " + responseCode, this);
                if (gfcVar == tz2Var) {
                    return tz2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            j4f.b(obj);
        } else {
            if (b != 3) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4f.b(obj);
        }
        return gfcVar;
    }
}
