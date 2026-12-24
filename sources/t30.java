// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class t30 implements sxf {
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
        if (!((y4c) this.b).p() && (obj = this.c) != null) {
            uaf.f(((y4c) this.b).b(obj) != -1);
        }
        return new u30(this);
    }

    @Override // sxf
    public final oy zza() {
        x5f x5fVar = (x5f) this.b;
        oof oofVar = (oof) this.c;
        long j = this.a;
        qac qacVar = new qac((byte) 4);
        qacVar.d = xnf.b;
        b0e b0eVar = new b0e((byte) 14);
        b0eVar.d = x5fVar.e.a();
        b0eVar.b = oofVar;
        b0eVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        qacVar.f = new ouf(b0eVar);
        return new oy(qacVar, 0);
    }

    public t30() {
        this.a = 0L;
        this.b = y4c.a;
        this.c = null;
    }

    public /* synthetic */ t30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
