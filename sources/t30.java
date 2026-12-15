// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t30 implements iuf {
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
        if (!((j2c) this.b).p() && (obj = this.c) != null) {
            m7f.f(((j2c) this.b).b(obj) != -1);
        }
        return new u30(this);
    }

    @Override // iuf
    public final oy zza() {
        n2f n2fVar = (n2f) this.b;
        elf elfVar = (elf) this.c;
        long j = this.a;
        hh4 hh4Var = new hh4();
        hh4Var.c = nkf.b;
        byd bydVar = new byd((byte) 13);
        bydVar.d = n2fVar.e.a();
        bydVar.b = elfVar;
        bydVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        hh4Var.e = new erf(bydVar);
        return new oy(hh4Var, 0);
    }

    public t30() {
        this.a = 0L;
        this.b = j2c.a;
        this.c = null;
    }

    public /* synthetic */ t30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
