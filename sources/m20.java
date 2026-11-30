// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m20 implements dmf {
    public long a;
    public Object b;
    public Object c;

    public m20(File file, long j, byte[] bArr) {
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

    public static m20 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new m20(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new m20(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final n20 a() {
        Object obj;
        if (!((qub) this.b).p() && (obj = this.c) != null) {
            yye.f(((qub) this.b).b(obj) != -1);
        }
        return new n20(this);
    }

    @Override // dmf
    public final qx zza() {
        jue jueVar = (jue) this.b;
        adf adfVar = (adf) this.c;
        long j = this.a;
        f0c f0cVar = new f0c();
        f0cVar.c = jcf.b;
        ewd ewdVar = new ewd((byte) 10);
        ewdVar.d = jueVar.e.a();
        ewdVar.b = adfVar;
        ewdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        f0cVar.e = new zif(ewdVar);
        return new qx(f0cVar, 0);
    }

    public m20() {
        this.a = 0L;
        this.b = qub.a;
        this.c = null;
    }

    public /* synthetic */ m20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
