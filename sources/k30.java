// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class k30 implements mrf {
    public long a;
    public Object b;
    public Object c;

    public k30(File file, long j, byte[] bArr) {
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

    public static k30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new k30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new k30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final l30 a() {
        Object obj;
        if (!((nzb) this.b).p() && (obj = this.c) != null) {
            q4f.f(((nzb) this.b).b(obj) != -1);
        }
        return new l30(this);
    }

    @Override // mrf
    public final ey zza() {
        tze tzeVar = (tze) this.b;
        jif jifVar = (jif) this.c;
        long j = this.a;
        jg4 jg4Var = new jg4();
        jg4Var.c = shf.b;
        c0e c0eVar = new c0e((byte) 11);
        c0eVar.d = tzeVar.e.a();
        c0eVar.b = jifVar;
        c0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        jg4Var.e = new iof(c0eVar);
        return new ey(jg4Var, 0);
    }

    public k30() {
        this.a = 0L;
        this.b = nzb.a;
        this.c = null;
    }

    public /* synthetic */ k30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
