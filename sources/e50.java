// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e50 implements t5g {
    public long a;
    public Object b;
    public Object c;

    public e50(File file, long j, byte[] bArr) {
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

    public static e50 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new e50(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new e50(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final f50 a() {
        Object obj;
        if (!((lbc) this.b).p() && (obj = this.c) != null) {
            tjf.f(((lbc) this.b).b(obj) != -1);
        }
        return new f50(this);
    }

    @Override // t5g
    public final tz zza() {
        aef aefVar = (aef) this.b;
        rwf rwfVar = (rwf) this.c;
        long j = this.a;
        ehc ehcVar = new ehc((byte) 4);
        ehcVar.d = awf.b;
        x3e x3eVar = new x3e((byte) 17);
        x3eVar.d = aefVar.e.a();
        x3eVar.b = rwfVar;
        x3eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        ehcVar.f = new p2g(x3eVar);
        return new tz(ehcVar, 0);
    }

    public e50() {
        this.a = 0L;
        this.b = lbc.a;
        this.c = null;
    }

    public /* synthetic */ e50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
