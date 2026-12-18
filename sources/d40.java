// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d40 implements q4g {
    public long a;
    public Object b;
    public Object c;

    public d40(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static d40 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new d40(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new d40(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final e40 a() {
        Object obj;
        if (!((uac) this.b).p() && (obj = this.c) != null) {
            nif.f(((uac) this.b).b(obj) != -1);
        }
        return new e40(this);
    }

    @Override // q4g
    public final ty zza() {
        wcf wcfVar = (wcf) this.b;
        nvf nvfVar = (nvf) this.c;
        long j = this.a;
        wk4 wk4Var = new wk4();
        wk4Var.c = wuf.b;
        r2e r2eVar = new r2e((byte) 17);
        r2eVar.d = wcfVar.e.a();
        r2eVar.b = nvfVar;
        r2eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        wk4Var.e = new m1g(r2eVar);
        return new ty(wk4Var, 0);
    }

    public d40() {
        this.a = 0L;
        this.b = uac.a;
        this.c = null;
    }

    public /* synthetic */ d40(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
