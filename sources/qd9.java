// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qd9 extends vjb implements kt4 {
    public byte a;
    public final /* synthetic */ rd9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ ki1 d;
    public final /* synthetic */ h83 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd9(rd9 rd9Var, Map map, ki1 ki1Var, h83 h83Var, kx2 kx2Var) {
        super(2, kx2Var);
        this.b = rd9Var;
        this.c = map;
        this.d = ki1Var;
        this.e = h83Var;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new qd9(this.b, this.c, this.d, this.e, kx2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((qd9) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        h83 h83Var = this.e;
        gy2 gy2Var = gy2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            h83Var.invoke(message, this);
            if (edcVar == gy2Var) {
            }
        }
        if (b == 0) {
            e2f.b(obj);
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
                ki1 ki1Var = this.d;
                this.a = (byte) 1;
                if (ki1Var.invoke(jSONObject, this) == gy2Var) {
                    return gy2Var;
                }
            } else {
                this.a = (byte) 2;
                h83Var.invoke("Bad response code: " + responseCode, this);
                if (edcVar == gy2Var) {
                    return gy2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            e2f.b(obj);
        } else {
            if (b != 3) {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e2f.b(obj);
        }
        return edcVar;
    }
}
