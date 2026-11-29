// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tc9 extends yib implements kt4 {
    public byte a;
    public final /* synthetic */ uc9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ ij1 d;
    public final /* synthetic */ d93 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc9(uc9 uc9Var, Map map, ij1 ij1Var, d93 d93Var, fy2 fy2Var) {
        super(2, fy2Var);
        this.b = uc9Var;
        this.c = map;
        this.d = ij1Var;
        this.e = d93Var;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new tc9(this.b, this.c, this.d, this.e, fy2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((tc9) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        d93 d93Var = this.e;
        bz2 bz2Var = bz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            d93Var.invoke(message, this);
            if (iccVar == bz2Var) {
            }
        }
        if (b == 0) {
            w0f.b(obj);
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
                ij1 ij1Var = this.d;
                this.a = (byte) 1;
                if (ij1Var.invoke(jSONObject, this) == bz2Var) {
                    return bz2Var;
                }
            } else {
                this.a = (byte) 2;
                d93Var.invoke("Bad response code: " + responseCode, this);
                if (iccVar == bz2Var) {
                    return bz2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            w0f.b(obj);
        } else {
            if (b != 3) {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w0f.b(obj);
        }
        return iccVar;
    }
}
