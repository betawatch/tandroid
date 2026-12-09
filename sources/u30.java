// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u30 implements lsf {
    public long a;
    public Object b;
    public Object c;

    public u30(File file, long j, byte[] bArr) {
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

    public static u30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new u30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new u30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final v30 a() {
        Object obj;
        if (!((o0c) this.b).p() && (obj = this.c) != null) {
            p5f.f(((o0c) this.b).b(obj) != -1);
        }
        return new v30(this);
    }

    @Override // lsf
    public final oy zza() {
        r0f r0fVar = (r0f) this.b;
        ijf ijfVar = (ijf) this.c;
        long j = this.a;
        rg4 rg4Var = new rg4();
        rg4Var.c = rif.b;
        z0e z0eVar = new z0e((byte) 11);
        z0eVar.d = r0fVar.e.a();
        z0eVar.b = ijfVar;
        z0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        rg4Var.e = new hpf(z0eVar);
        return new oy(rg4Var, 0);
    }

    public u30() {
        this.a = 0L;
        this.b = o0c.a;
        this.c = null;
    }

    public /* synthetic */ u30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
