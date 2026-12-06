// default package

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bh9 extends pnb implements ov4 {
    public byte a;
    public final /* synthetic */ ch9 b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ pj1 d;
    public final /* synthetic */ z93 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh9(ch9 ch9Var, Map map, pj1 pj1Var, z93 z93Var, bz2 bz2Var) {
        super(2, bz2Var);
        this.b = ch9Var;
        this.c = map;
        this.d = pj1Var;
        this.e = z93Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new bh9(this.b, this.c, this.d, this.e, bz2Var);
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((bh9) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        z93 z93Var = this.e;
        xz2 xz2Var = xz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            z93Var.invoke(message, this);
            if (chcVar == xz2Var) {
            }
        }
        if (b == 0) {
            i6f.b(obj);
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
                pj1 pj1Var = this.d;
                this.a = (byte) 1;
                if (pj1Var.invoke(jSONObject, this) == xz2Var) {
                    return xz2Var;
                }
            } else {
                this.a = (byte) 2;
                z93Var.invoke("Bad response code: " + responseCode, this);
                if (chcVar == xz2Var) {
                    return xz2Var;
                }
            }
        } else if (b == 1 || b == 2) {
            i6f.b(obj);
        } else {
            if (b != 3) {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i6f.b(obj);
        }
        return chcVar;
    }
}
