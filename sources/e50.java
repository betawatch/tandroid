// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e50 implements c7g {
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
        if (!((wcc) this.b).p() && (obj = this.c) != null) {
            alf.f(((wcc) this.b).b(obj) != -1);
        }
        return new f50(this);
    }

    @Override // c7g
    public final tz zza() {
        jff jffVar = (jff) this.b;
        ayf ayfVar = (ayf) this.c;
        long j = this.a;
        oic oicVar = new oic((byte) 4);
        oicVar.d = jxf.b;
        g5e g5eVar = new g5e((byte) 17);
        g5eVar.d = jffVar.e.a();
        g5eVar.b = ayfVar;
        g5eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        oicVar.f = new y3g(g5eVar);
        return new tz(oicVar, 0);
    }

    public e50() {
        this.a = 0L;
        this.b = wcc.a;
        this.c = null;
    }

    public /* synthetic */ e50(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
