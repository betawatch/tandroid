// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m20 implements vnf {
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
        if (!((xvb) this.b).p() && (obj = this.c) != null) {
            u0f.f(((xvb) this.b).b(obj) != -1);
        }
        return new n20(this);
    }

    @Override // vnf
    public final qx zza() {
        cwe cweVar = (cwe) this.b;
        sef sefVar = (sef) this.c;
        long j = this.a;
        ie4 ie4Var = new ie4();
        ie4Var.c = bef.b;
        jwd jwdVar = new jwd((byte) 11);
        jwdVar.d = cweVar.e.a();
        jwdVar.b = sefVar;
        jwdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        ie4Var.e = new rkf(jwdVar);
        return new qx(ie4Var, 0);
    }

    public m20() {
        this.a = 0L;
        this.b = xvb.a;
        this.c = null;
    }

    public /* synthetic */ m20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
