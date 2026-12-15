// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t30 implements guf {
    public long a;
    public Object b;
    public Object c;

    public t30(File file, long j, byte[] bArr) {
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

    public static t30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new t30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new t30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final u30 a() {
        Object obj;
        if (!((h2c) this.b).p() && (obj = this.c) != null) {
            k7f.f(((h2c) this.b).b(obj) != -1);
        }
        return new u30(this);
    }

    @Override // guf
    public final oy zza() {
        l2f l2fVar = (l2f) this.b;
        clf clfVar = (clf) this.c;
        long j = this.a;
        gh4 gh4Var = new gh4();
        gh4Var.c = lkf.b;
        zxd zxdVar = new zxd((byte) 13);
        zxdVar.d = l2fVar.e.a();
        zxdVar.b = clfVar;
        zxdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        gh4Var.e = new crf(zxdVar);
        return new oy(gh4Var, 0);
    }

    public t30() {
        this.a = 0L;
        this.b = h2c.a;
        this.c = null;
    }

    public /* synthetic */ t30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
