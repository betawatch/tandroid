// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j30 implements xpf {
    public long a;
    public Object b;
    public Object c;

    public j30(File file, long j, byte[] bArr) {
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

    public static j30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new j30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new j30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final k30 a() {
        Object obj;
        if (!((wxb) this.b).p() && (obj = this.c) != null) {
            v2f.f(((wxb) this.b).b(obj) != -1);
        }
        return new k30(this);
    }

    @Override // xpf
    public final dy zza() {
        cye cyeVar = (cye) this.b;
        ugf ugfVar = (ugf) this.c;
        long j = this.a;
        yf4 yf4Var = new yf4();
        yf4Var.c = dgf.b;
        myd mydVar = new myd((byte) 11);
        mydVar.d = cyeVar.e.a();
        mydVar.b = ugfVar;
        mydVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        yf4Var.e = new tmf(mydVar);
        return new dy(yf4Var, 0);
    }

    public j30() {
        this.a = 0L;
        this.b = wxb.a;
        this.c = null;
    }

    public /* synthetic */ j30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
