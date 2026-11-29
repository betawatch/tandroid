// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m30 implements pmf {
    public long a;
    public Object b;
    public Object c;

    public m30(File file, long j, byte[] bArr) {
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

    public static m30 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new m30(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new m30(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final n30 a() {
        Object obj;
        if (!((cvb) this.b).p() && (obj = this.c) != null) {
            kze.f(((cvb) this.b).b(obj) != -1);
        }
        return new n30(this);
    }

    @Override // pmf
    public final ry zza() {
        vue vueVar = (vue) this.b;
        mdf mdfVar = (mdf) this.c;
        long j = this.a;
        q0c q0cVar = new q0c();
        q0cVar.c = vcf.b;
        dvd dvdVar = new dvd((byte) 11);
        dvdVar.d = vueVar.e.a();
        dvdVar.b = mdfVar;
        dvdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        q0cVar.e = new ljf(dvdVar);
        return new ry(q0cVar, 0);
    }

    public m30() {
        this.a = 0L;
        this.b = cvb.a;
        this.c = null;
    }

    public /* synthetic */ m30(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
