// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mq9 extends uyb implements j15 {
    public byte a;
    public final /* synthetic */ nq9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ gl1 d;
    public final /* synthetic */ rc3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq9(nq9 nq9Var, Map map, gl1 gl1Var, rc3 rc3Var, o13 o13Var) {
        super(2, o13Var);
        this.b = nq9Var;
        this.c = map;
        this.d = gl1Var;
        this.e = rc3Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new mq9(this.b, this.c, this.d, this.e, o13Var);
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((mq9) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fce fceVar = fce.a;
        rc3 rc3Var = this.e;
        k23 k23Var = k23.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            rc3Var.invoke(message, this);
            if (fceVar == k23Var) {
            }
        }
        if (b == 0) {
            c4h.b(obj);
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
                gl1 gl1Var = this.d;
                this.a = (byte) 1;
                if (gl1Var.invoke(jSONObject, this) == k23Var) {
                    return k23Var;
                }
            } else {
                this.a = (byte) 2;
                rc3Var.invoke("Bad response code: " + responseCode, this);
                if (fceVar == k23Var) {
                    return k23Var;
                }
            }
        } else if (b == 1 || b == 2) {
            c4h.b(obj);
        } else {
            if (b != 3) {
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c4h.b(obj);
        }
        return fceVar;
    }
}
